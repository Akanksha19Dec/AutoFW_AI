package com.salesforce.tests;

import com.salesforce.pages.LoginPage;
import com.salesforce.utils.ConfigReader;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest extends BaseTest {

    @Test(priority = 1)
    public void testValidLogin() {
        try {
            LoginPage loginPage = new LoginPage(driver);
            String username = ConfigReader.getProperty("valid.username");
            String password = ConfigReader.getProperty("valid.password");

            loginPage.performLogin(username, password, true);
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            wait.until(ExpectedConditions.urlContains("lightning"));
            Assert.assertTrue(driver.getCurrentUrl().contains("lightning"));
        } catch (Exception e) {
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }

    @Test(priority = 2)
    public void testInvalidLogin() {
        try {
            LoginPage loginPage = new LoginPage(driver);
            String username = ConfigReader.getProperty("invalid.username");
            String password = ConfigReader.getProperty("invalid.password");

            loginPage.performLogin(username, password, false);
            String errorMsg = loginPage.getErrorMessage();
            Assert.assertTrue(errorMsg.contains("check your username and password"));
        } catch (Exception e) {
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }
}
