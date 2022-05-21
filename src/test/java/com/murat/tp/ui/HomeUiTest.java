package com.murat.tp.ui;

import com.murat.tp.base.BaseUiTest;
import com.murat.tp.ui.pages.HomePage;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

@Feature("Home UI")
public class HomeUiTest extends BaseUiTest {
    @Test
    public void homePageLoadsWithHeaderAndSections() {
        HomePage homePage = new HomePage(driver);

        assertThat(homePage.isLoaded()).isTrue();
        assertThat(homePage.isCategorySidebarVisible()).isTrue();
        assertThat(homePage.header().isLogoDisplayed()).isTrue();
        assertThat(homePage.header().isNavMenuDisplayed()).isTrue();
        assertThat(homePage.header().isLoginLinkVisible()).isTrue();
    }
}
