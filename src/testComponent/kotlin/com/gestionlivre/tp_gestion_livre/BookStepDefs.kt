package com.gestionlivre.tp_gestion_livre

import io.cucumber.java.Before
import io.cucumber.java.Scenario
import io.cucumber.java.en.Given
import io.cucumber.java.en.Then
import io.cucumber.java.en.When
import io.kotest.matchers.shouldBe
import io.restassured.RestAssured
import io.restassured.RestAssured.given
import io.restassured.http.ContentType
import io.restassured.path.json.JsonPath
import io.restassured.response.Response
import org.springframework.boot.test.web.server.LocalServerPort
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.jdbc.core.JdbcTemplate

class BookStepDefs {

    @LocalServerPort
    private var port: Int = 0

    @Autowired
    private lateinit var jdbcTemplate: JdbcTemplate

    private var lastDataResult: Response? = null

    @Before
    fun setup(scenario: Scenario) {
        RestAssured.baseURI = "http://localhost:$port"
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails()
        jdbcTemplate.execute("TRUNCATE TABLE book RESTART IDENTITY")
    }

    @Given("the user creates the book {string} by {string}")
    fun createData(title: String, author: String) {
        given()
            .contentType(ContentType.JSON)
            .and()
            .body(
                """
                {
                  "title": "$title",
                  "author": "$author"
                }
                """.trimIndent()
            )
            .`when`()
            .post("/books")
            .then()
            .statusCode(201)
    }

    @When("the user reserves the book {string}")
    fun reserveBook(title: String) {
        val response = given().`when`().get("/books").then().extract().response()
        val books = response.jsonPath().getList<Map<String, Any>>("")
        val bookId = books.first { it["title"] == title }["id"] as Int
        
        given()
            .`when`()
            .post("/books/$bookId/reserve")
            .then()
            .statusCode(200)
    }

    @When("the user get all books")
    fun getAllData() {
        lastDataResult = given()
            .`when`()
            .get("/books")
            .then()
            .statusCode(200)
            .extract()
            .response()
    }

    @Then("the list should contains the following books")
    fun shouldHaveListOfData(payload: List<Map<String, String>>) {
        val expectedResponse = payload.joinToString(separator = ",", prefix = "[", postfix = "]") { line ->
            """
            {
              "id": ${line["id"]},
              "title": "${line["title"]}",
              "author": "${line["author"]}",
              "reserved": ${line["reserved"]}
            }
            """.trimIndent()
        }
        
        lastDataResult!!.body().jsonPath().prettify() shouldBe JsonPath(expectedResponse).prettify()
    }
}
