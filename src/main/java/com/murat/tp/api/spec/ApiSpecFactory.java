package com.murat.tp.api.spec;

import com.murat.tp.config.AutomationConfig;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.parsing.Parser;
import io.restassured.specification.RequestSpecification;

public final class ApiSpecFactory {
    static {
        RestAssured.registerParser("text/html", Parser.JSON);
    }

    private ApiSpecFactory() {
    }

    public static RequestSpecification create() {
        return new RequestSpecBuilder()
                .setBaseUri(AutomationConfig.create().apiUrl())
                .addFilter(new AllureRestAssured())
                .build();
    }
}
