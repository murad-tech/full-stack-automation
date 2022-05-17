package com.murat.tp.api.clients;

import com.murat.tp.api.spec.ApiSpecFactory;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

import static io.restassured.RestAssured.given;

public abstract class RestClient {
    protected final RequestSpecification requestSpec;

    protected RestClient() {
        this(ApiSpecFactory.create());
    }

    protected RestClient(RequestSpecification requestSpec) {
        this.requestSpec = requestSpec;
    }

    protected Response get(String path) {
        return given()
                .spec(requestSpec)
                .when()
                .get(path)
                .then()
                .statusCode(200)
                .extract()
                .response();
    }

    protected Response get(String path, Map<String, ?> queryParams) {
        return given()
                .spec(requestSpec)
                .queryParams(queryParams)
                .when()
                .get(path)
                .then()
                .statusCode(200)
                .extract()
                .response();
    }

    protected Response post(String path) {
        return given()
                .spec(requestSpec)
                .when()
                .post(path)
                .then()
                .statusCode(200)
                .extract()
                .response();
    }

    protected Response post(String path, Map<String, ?> formParams) {
        return given()
                .spec(requestSpec)
                .formParams(formParams)
                .when()
                .post(path)
                .then()
                .statusCode(200)
                .extract()
                .response();
    }

    protected Response put(String path) {
        return given()
                .spec(requestSpec)
                .when()
                .put(path)
                .then()
                .statusCode(200)
                .extract()
                .response();
    }

    protected Response put(String path, Map<String, ?> formParams) {
        return given()
                .spec(requestSpec)
                .formParams(formParams)
                .when()
                .put(path)
                .then()
                .statusCode(200)
                .extract()
                .response();
    }

    protected Response delete(String path, Map<String, ?> formParams) {
        return given()
                .spec(requestSpec)
                .formParams(formParams)
                .when()
                .delete(path)
                .then()
                .statusCode(200)
                .extract()
                .response();
    }
}
