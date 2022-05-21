package com.murat.tp.ui;

import com.murat.tp.api.clients.AccountClient;
import com.murat.tp.api.models.ApiResponse;
import com.murat.tp.api.models.User;
import com.murat.tp.base.BaseUiTest;
import com.murat.tp.data.UserFactory;
import com.murat.tp.ui.pages.HomePage;
import com.murat.tp.ui.pages.LoginPage;
import io.qameta.allure.Feature;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

@Feature("Login UI")
public class LoginUiTest extends BaseUiTest {
    private AccountClient accountClient;
    private User user;
    private boolean userCreated;

    @BeforeMethod
    public void setUpAccountClient() {
        accountClient = new AccountClient();
        userCreated = false;
    }

    @AfterMethod(alwaysRun = true)
    public void cleanUpUser() {
        if (userCreated && user != null) {
            accountClient.deleteAccount(user.getEmail(), user.getPassword());
        }
    }

    @Test
    public void validUserCanLoginAndLogout() {
        user = UserFactory.randomUser();
        ApiResponse<User> created = accountClient.createAccount(user);
        assertThat(created.getResponseCode()).isEqualTo(201);
        userCreated = true;

        LoginPage loginPage = homePage.header().clickSignupLogin();
        assertThat(loginPage.isLoaded()).isTrue();

        HomePage loggedInHome = loginPage.loginAs(user.getEmail(), user.getPassword());
        assertThat(loggedInHome.header().isLoggedIn()).isTrue();
        assertThat(loggedInHome.header().getLoggedInUsername()).isEqualTo(user.getName());

        LoginPage afterLogout = loggedInHome.header().clickLogout();
        assertThat(afterLogout.isLoaded()).isTrue();
        assertThat(afterLogout.header().isLoginLinkVisible()).isTrue();
    }

    @Test
    public void invalidCredentialsShowErrorMessage() {
        LoginPage loginPage = homePage.header().clickSignupLogin();
        assertThat(loginPage.isLoaded()).isTrue();

        loginPage.loginExpectingError("nonexistent.tp.user@example.com", "WrongPass123!");
        assertThat(loginPage.getErrorMessage()).isEqualTo("Your email or password is incorrect!");
    }
}
