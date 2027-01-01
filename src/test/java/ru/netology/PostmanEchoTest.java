package ru.netology;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class PostmanEchoTest {

    @Test
    void shouldReturnSentData() {
        given()
                .body("some data")
                .when()
                .post("https://postman-echo.com/post")
                .then()
                .statusCode(200)
                .body("wrongField", equalTo("some data"));
    }
}