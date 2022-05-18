package com.murat.tp.api;

import com.murat.tp.api.clients.AccountClient;
import com.murat.tp.api.models.ApiResponse;
import com.murat.tp.api.models.User;
import com.murat.tp.base.BaseApiTest;
import com.murat.tp.data.UserFactory;
import io.qameta.allure.Feature;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

@Feature("Account API")
public class AccountApiTest extends BaseApiTest {
    private AccountClient accountClient;
    private User user;
    private boolean needsCleanup;

    @BeforeMethod
    public void setUpUser() {
        accountClient = new AccountClient(requestSpec);
        user = UserFactory.randomUser();
        needsCleanup = false;
    }

    @AfterMethod(alwaysRun = true)
    public void cleanUpUser() {
        if (needsCleanup) {
            accountClient.deleteAccount(user.getEmail(), user.getPassword());
        }
    }

    @Test
    public void accountCrudAndLoginLifecycle() {
        ApiResponse<User> created = accountClient.createAccount(user);
        needsCleanup = true;
        assertThat(created.getResponseCode()).isEqualTo(201);
        assertThat(created.getMessage()).isEqualTo("User created!");

        ApiResponse<User> login = accountClient.verifyLogin(user.getEmail(), user.getPassword());
        assertThat(login.getResponseCode()).isEqualTo(200);
        assertThat(login.getMessage()).isEqualTo("User exists!");

        ApiResponse<User> fetched = accountClient.getUserByEmail(user.getEmail());
        assertThat(fetched.getResponseCode()).isEqualTo(200);
        assertThat(fetched.getUser().getEmail()).isEqualTo(user.getEmail());
        assertThat(fetched.getUser().getFirstName()).isEqualTo(user.getFirstName());
        assertThat(fetched.getUser().getLastName()).isEqualTo(user.getLastName());

        user.setFirstName("UpdatedFirst");
        user.setCity("UpdatedCity");
        ApiResponse<User> updated = accountClient.updateAccount(user);
        assertThat(updated.getResponseCode()).isEqualTo(200);
        assertThat(updated.getMessage()).isEqualTo("User updated!");

        ApiResponse<User> fetchedAfterUpdate = accountClient.getUserByEmail(user.getEmail());
        assertThat(fetchedAfterUpdate.getResponseCode()).isEqualTo(200);
        assertThat(fetchedAfterUpdate.getUser().getFirstName()).isEqualTo("UpdatedFirst");
        assertThat(fetchedAfterUpdate.getUser().getCity()).isEqualTo("UpdatedCity");

        ApiResponse<User> deleted = accountClient.deleteAccount(user.getEmail(), user.getPassword());
        needsCleanup = false;
        assertThat(deleted.getResponseCode()).isEqualTo(200);
        assertThat(deleted.getMessage()).isEqualTo("Account deleted!");
    }
}
