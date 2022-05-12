package com.murat.tp.api.spec;

import com.murat.tp.config.AutomationConfig;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.parsing.Parser;
import io.restassured.specification.RequestSpecification;

public final class ApiSpecFactory {
    private ApiSpecFactory() {
    }

    public static RequestSpecification create() {
        RestAssured.registerParser("text/html", Parser.JSON);
        return new RequestSpecBuilder()
                .setBaseUri(AutomationConfig.create().apiUrl())
                .build();
    }
}
