package com.murat.tp.api.clients;

import com.murat.tp.api.models.ApiResponse;
import com.murat.tp.api.models.User;
import io.qameta.allure.Step;
import io.restassured.common.mapper.TypeRef;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

public class AccountClient extends RestClient {
    private static final TypeRef<ApiResponse<User>> USER_RESPONSE = new TypeRef<>() {};

    public AccountClient() {
        super();
    }

    public AccountClient(RequestSpecification requestSpec) {
        super(requestSpec);
    }

    @Step("Create account for {user.email}")
    public ApiResponse<User> createAccount(User user) {
        return post("/createAccount", user.toFormParams()).as(USER_RESPONSE);
    }

    @Step("Verify login for {email}")
    public ApiResponse<User> verifyLogin(String email, String password) {
        return post("/verifyLogin", Map.of("email", email, "password", password)).as(USER_RESPONSE);
    }

    @Step("Get user details for {email}")
    public ApiResponse<User> getUserByEmail(String email) {
        return get("/getUserDetailByEmail", Map.of("email", email)).as(USER_RESPONSE);
    }

    @Step("Update account for {user.email}")
    public ApiResponse<User> updateAccount(User user) {
        return put("/updateAccount", user.toFormParams()).as(USER_RESPONSE);
    }

    @Step("Delete account for {email}")
    public ApiResponse<User> deleteAccount(String email, String password) {
        return delete("/deleteAccount", Map.of("email", email, "password", password)).as(USER_RESPONSE);
    }
}
