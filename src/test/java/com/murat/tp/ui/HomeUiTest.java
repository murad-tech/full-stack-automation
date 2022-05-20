package com.murat.tp.ui;

import com.murat.tp.base.BaseUiTest;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

@Feature("Home UI")
public class HomeUiTest extends BaseUiTest {
    @Test
    public void homePageOpens() {
        assertThat(driver.getTitle()).contains("Automation Exercise");
        assertThat(driver.getCurrentUrl()).startsWith("https://automationexercise.com");
    }
}
