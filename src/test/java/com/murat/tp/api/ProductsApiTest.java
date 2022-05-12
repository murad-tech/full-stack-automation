package com.murat.tp.api;

import com.murat.tp.base.BaseApiTest;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.empty;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.not;

public class ProductsApiTest extends BaseApiTest {
    @Test
    public void productsListReturnsProducts() {
        given()
                .spec(requestSpec)
                .when()
                .get("/productsList")
                .then()
                .statusCode(200)
                .body("responseCode", equalTo(200))
                .body("products", not(empty()));
    }
}
