package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import utils.WaitUtils;

public class LoginTest1 extends BaseClass {

    @BeforeMethod
    public void setup() {
        openURL(); // Reuse already-initialized loginPage
    }

    @Test
    public void TC_001_validLogin() {
        loginPage.selectUsername("demouser");
        loginPage.selectPassword("testingisfun99");
        loginPage.clickLogin();
        test.info("Attempted login with valid credentials");

        WebElement userIcon = WaitUtils.waitForElementToBeClickable(driver, By.className("username"));
        Assert.assertTrue(userIcon.isDisplayed(), "Login failed – user icon not found.");
        test.pass("Login successful – user icon visible");
    }

    @Test
    public void TC_002_InvalidLogin() {
        loginPage.selectUsername("locked_user");
        loginPage.selectPassword("testingisfun99");
        loginPage.clickLogin();
        test.info("Attempted login with locked_user");

        String errorText = loginPage.lockedmsg();
        Assert.assertEquals(errorText, "Your account has been locked.", "Expected lock message not displayed.");
        test.pass("Lock message validated successfully");
    }

    @Test
    public void TC_003_Empty_user_password() {
        loginPage.clickLogin();
        test.info("Clicked login without entering credentials");

        String Invalidtest = loginPage.Invaliduser();
        Assert.assertEquals(Invalidtest, "Invalid Username", "Expected error message for empty login not displayed.");
        test.pass("Empty login validation successful");
    }
}
