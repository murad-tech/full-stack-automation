package com.murat.tp.base;

import com.murat.tp.api.spec.ApiSpecFactory;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;

public abstract class BaseApiTest {
    protected RequestSpecification requestSpec;

    @BeforeClass
    public void setUpApiSpec() {
        requestSpec = ApiSpecFactory.create();
    }
}
