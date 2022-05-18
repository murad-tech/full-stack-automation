package com.murat.tp.base;

import com.murat.tp.api.clients.AccountClient;
import com.murat.tp.api.clients.BrandsClient;
import com.murat.tp.api.clients.ProductsClient;
import com.murat.tp.api.spec.ApiSpecFactory;
import io.restassured.specification.RequestSpecification;
import org.hamcrest.MatcherAssert;
import org.testng.annotations.BeforeClass;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public abstract class BaseApiTest {
    protected RequestSpecification requestSpec;
    protected ProductsClient productsClient;
    protected BrandsClient brandsClient;
    protected AccountClient accountClient;

    @BeforeClass
    public void setUpApiSpec() {
        requestSpec = ApiSpecFactory.create();
        productsClient = new ProductsClient(requestSpec);
        brandsClient = new BrandsClient(requestSpec);
        accountClient = new AccountClient(requestSpec);
    }

    protected void verifySchema(String responseBody, String schemaPath) {
        MatcherAssert.assertThat(responseBody, matchesJsonSchemaInClasspath(schemaPath));
    }
}
