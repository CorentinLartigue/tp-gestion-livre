import http from 'k6/http';
import { Rate } from 'k6/metrics';
import { check } from 'k6';

const failureRate = new Rate('failed_requests');

export function test_api_endpoints_config() {
  // On utilise host.docker.internal pour que le container k6 accède au localhost de la machine
  const url = 'http://host.docker.internal:8080/books';

  // On simule un choix aléatoire : 30% de créations, 70% de lectures
  if (Math.random() < 0.3) {
    const payload = JSON.stringify({
      title: 'Livre de test K6',
      author: 'Robot Performant'
    });
    
    const params = {
      headers: {
        'Content-Type': 'application/json',
      },
    };

    let res = http.post(url, payload, params);
    
    check(res, {
      'create status is 201': (r) => r.status === 201,
    });
    
    failureRate.add(res.status !== 201);
  } else {
    let res = http.get(url);
    
    check(res, {
      'get status is 200': (r) => r.status === 200,
    });
    
    failureRate.add(res.status !== 200);
  }
}
