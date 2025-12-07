package com.sk.microservices.inventory;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Import;
import org.testcontainers.containers.MySQLContainer;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Import(TestcontainersConfiguration.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class InventoryServiceApplicationTests
{

//    @ServiceConnection
//    static MySQLContainer mySQLContainer = new MySQLContainer("mysql:8.3.0");

    @LocalServerPort
    private Integer port;

    @BeforeEach
    void setup()
    {
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = port;
    }

//    static {
//        mySQLContainer.start();
//    }


    @Test
    void shouldReadInventory()
    {
        var positiveResponse = RestAssured.given()
                .when()
                .get("/api/inventories?skuCode=iphone_15&quantity=1")
                .then()
                .log().all()
                .statusCode(200)
                .extract().response().as(Boolean.class);

        assertTrue(positiveResponse);

        var negativeResponse = RestAssured.given()
                .when()
                .get("/api/inventories?skuCode=iphone_15&quantity=108")
                .then()
                .log().all()
                .statusCode(200)
                .extract().response().as(Boolean.class);

        assertFalse(negativeResponse);

        /*String findInventoryJson1 = """
                {
                     "skuCode": "iphone_15",
                     "quantity": 100
                }
                """;

        String findInventoryJson2 = """
                {
                     "skuCode": "iphone_15",
                     "quantity": 102
                }
                """;

        var response = RestAssured.given()
                .contentType("application/json")
                .body(findInventoryJson1)
                .when()
                .get("/api/inventories")
                .then()
                .log().all()
                .statusCode(200)
                .extract().response().as(Boolean.class);
        assertTrue(response);

        var negativeResponse = RestAssured.given()
                .contentType("application/json")
                .body(findInventoryJson2)
                .when()
                .get("/api/inventories")
                .then()
                .log().all()
                .statusCode(200)
                .extract().response().as(Boolean.class);
        assertFalse(negativeResponse);*/
    }

}
