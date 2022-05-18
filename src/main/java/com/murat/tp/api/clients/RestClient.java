package com.murat.tp.api.clients;

import com.murat.tp.api.spec.ApiSpecFactory;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;

import static io.restassured.RestAssured.given;

@Slf4j
public abstract class RestClient {
    protected final RequestSpecification requestSpec;

    protected RestClient() {
        this(ApiSpecFactory.create());
    }

    protected RestClient(RequestSpecification requestSpec) {
        this.requestSpec = requestSpec;
    }

    protected Response get(String path) {
        log.info("GET {}", path);
        Response response = given()
                .spec(requestSpec)
                .when()
                .get(path)
                .then()
                .statusCode(200)
                .extract()
                .response();
        logResponse("GET", path, response);
        return response;
    }

    protected Response get(String path, Map<String, ?> queryParams) {
        log.info("GET {} with query params {}", path, queryParams.keySet());
        log.debug("GET {} queryParams={}", path, queryParams);
        Response response = given()
                .spec(requestSpec)
                .queryParams(queryParams)
                .when()
                .get(path)
                .then()
                .statusCode(200)
                .extract()
                .response();
        logResponse("GET", path, response);
        return response;
    }

    protected Response post(String path) {
        log.info("POST {}", path);
        Response response = given()
                .spec(requestSpec)
                .when()
                .post(path)
                .then()
                .statusCode(200)
                .extract()
                .response();
        logResponse("POST", path, response);
        return response;
    }

    protected Response post(String path, Map<String, ?> formParams) {
        log.info("POST {} with form params {}", path, formParams.keySet());
        log.debug("POST {} formParams={}", path, formParams);
        Response response = given()
                .spec(requestSpec)
                .formParams(formParams)
                .when()
                .post(path)
                .then()
                .statusCode(200)
                .extract()
                .response();
        logResponse("POST", path, response);
        return response;
    }

    protected Response put(String path) {
        log.info("PUT {}", path);
        Response response = given()
                .spec(requestSpec)
                .when()
                .put(path)
                .then()
                .statusCode(200)
                .extract()
                .response();
        logResponse("PUT", path, response);
        return response;
    }

    protected Response put(String path, Map<String, ?> formParams) {
        log.info("PUT {} with form params {}", path, formParams.keySet());
        log.debug("PUT {} formParams={}", path, formParams);
        Response response = given()
                .spec(requestSpec)
                .formParams(formParams)
                .when()
                .put(path)
                .then()
                .statusCode(200)
                .extract()
                .response();
        logResponse("PUT", path, response);
        return response;
    }

    protected Response delete(String path, Map<String, ?> formParams) {
        log.info("DELETE {} with form params {}", path, formParams.keySet());
        log.debug("DELETE {} formParams={}", path, formParams);
        Response response = given()
                .spec(requestSpec)
                .formParams(formParams)
                .when()
                .delete(path)
                .then()
                .statusCode(200)
                .extract()
                .response();
        logResponse("DELETE", path, response);
        return response;
    }

    private void logResponse(String method, String path, Response response) {
        log.info("{} {} -> HTTP {} ({} ms)", method, path, response.statusCode(), response.time());
        log.debug("{} {} response body: {}", method, path, response.asString());
    }
}
