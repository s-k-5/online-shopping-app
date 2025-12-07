package com.sk.product_service;

import io.restassured.RestAssured;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Import;
import org.testcontainers.containers.MongoDBContainer;

@Import(TestcontainersConfiguration.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT) // to run test on random port
class ProductServiceApplicationTests {

//    @ServiceConnection
//    static MongoDBContainer mongoDBContainer = new MongoDBContainer("mongo:7.0.5"); // creating new mongo container

    @LocalServerPort
    private Integer port; // test is running on the random port so this annotation will fetch that random value and assign to the port

    @BeforeEach
    void setup()
    {
        RestAssured.baseURI = "http://localhost"; // random port so not giving the complete uri
        RestAssured.port = port; // fetched random port
    }

//    static {
//        mongoDBContainer.start(); // starting the mongo container
//    }

    @Test
    void shouldCreateProduct()
    {
        // passing the request body in double quotations
        String requestBody = """
                {
                    "name": "iphone",
                    "skuCode": "iphone",
                    "description": "new iphone description",
                    "price": 100
                }
                """;

        // providing the api details with data and comparing the response for success/fail of this test
        RestAssured.given()
                .contentType("application/json")
                .body(requestBody)
                .when()
                .post("/api/products")
                .then()
                .statusCode(201)
                .body("id", Matchers.notNullValue())
                .body("name", Matchers.equalTo("iphone"))
                .body("skuCode", Matchers.equalTo("iphone"))
                .body("description", Matchers.equalTo("new iphone description"))
                .body("price", Matchers.equalTo(100));
    }


}
