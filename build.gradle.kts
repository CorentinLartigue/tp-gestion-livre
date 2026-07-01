plugins {
	kotlin("jvm") version "2.3.21"
	kotlin("plugin.spring") version "2.3.21"
	id("org.springframework.boot") version "4.1.0"
	id("io.spring.dependency-management") version "1.1.7"
	id("jacoco")
	id("info.solidsoft.pitest") version "1.19.0"
}

group = "com.gestionlivre"
version = "0.0.1-SNAPSHOT"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(21)
	}
}

repositories {
	mavenCentral()
}

dependencies {
	implementation("org.springframework.boot:spring-boot-starter")
	implementation("org.jetbrains.kotlin:kotlin-reflect")
	testImplementation("org.springframework.boot:spring-boot-starter-test")
	testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")
	testImplementation("io.kotest:kotest-runner-junit5:5.9.1") {
		exclude(group = "org.junit.platform")
		exclude(group = "org.junit.jupiter")
	}
	testImplementation("io.kotest:kotest-assertions-core:5.9.1")
	testImplementation("io.kotest:kotest-property:5.9.1")
	testImplementation("io.mockk:mockk:1.13.8")
}

kotlin {
	compilerOptions {
		freeCompilerArgs.addAll("-Xjsr305=strict", "-Xannotation-default-target=param-property")
	}
}

configurations.all {
	resolutionStrategy.eachDependency {
		if (requested.group == "org.junit.platform") {
			useVersion("6.0.3")
		}
		if (requested.group == "org.junit.jupiter") {
			useVersion("6.0.3")
		}
	}
}

tasks.withType<Test> {
	useJUnitPlatform()
	finalizedBy(tasks.jacocoTestReport)
}

tasks.jacocoTestReport {
	dependsOn(tasks.withType<Test>())
	reports {
		xml.required.set(true)
		html.required.set(true)
	}
}

pitest {
	targetClasses.set(listOf("com.gestionlivre.tp_gestion_livre.domain.*"))
	junit5PluginVersion.set("1.2.3")
	pitestVersion.set("1.19.4")
	jvmArgs.set(listOf("-XX:+EnableDynamicAgentLoading"))
	verbose.set(true)
}
