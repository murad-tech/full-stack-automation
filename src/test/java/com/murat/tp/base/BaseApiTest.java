package com.murat.tp.base;

import com.murat.tp.api.spec.ApiSpecFactory;
import io.restassured.specification.RequestSpecification;
import org.hamcrest.MatcherAssert;
import org.testng.annotations.BeforeClass;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public abstract class BaseApiTest {
    protected RequestSpecification requestSpec;

    @BeforeClass
    public void setUpApiSpec() {
        requestSpec = ApiSpecFactory.create();
    }

    protected void verifySchema(String responseBody, String schemaPath) {
        MatcherAssert.assertThat(responseBody, matchesJsonSchemaInClasspath(schemaPath));
    }
}
