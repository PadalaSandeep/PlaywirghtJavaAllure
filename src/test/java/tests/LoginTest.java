package tests;

import base.BaseTest;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.ConfigReader;

/**
 * Test class covering Login scenarios on OrangeHRM demo site.
 *
 * Scenarios:
 *  TC-01 : Valid login redirects to the Dashboard
 *  TC-02 : Invalid credentials display an error message
 */
@Epic("OrangeHRM Web Application")
@Feature("Authentication – Login")
public class LoginTest extends BaseTest {

    // ── TC-01 ─────────────────────────────────────────────────────────────────

    @Test(priority = 1, description = "Valid credentials should redirect to the Dashboard", groups = {"login", "smoke", "regression"})
    @Story("Valid Login")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Enter valid username and password, click Login, and verify the Dashboard page loads.")
    public void validLoginTest() {
        LoginPage loginPage = new LoginPage(getPage());

        step_enterCredentials(loginPage, ConfigReader.getProperty("username"), ConfigReader.getProperty("password"));
        step_clickLogin(loginPage);
        step_verifyDashboard(loginPage);
    }

    @Step("Enter credentials – username: {username}")
    private void step_enterCredentials(LoginPage loginPage, String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }

    @Step("Click the Login button")
    private void step_clickLogin(LoginPage loginPage) {
        loginPage.clickLoginButton();
    }

    @Step("Verify the Dashboard is displayed")
    private void step_verifyDashboard(LoginPage loginPage) {
        // isDashboardDisplayed calls waitForLoadState internally then checks URL
        boolean onDashboard = loginPage.isDashboardDisplayed();
        Assert.assertTrue(onDashboard,
                "Expected to land on the Dashboard after valid login. Actual URL: " + getPage().url());
    }

    // ── TC-02 ─────────────────────────────────────────────────────────────────

    @Test(priority = 2, description = "Invalid credentials should display an error message", groups = {"login", "regression"})
    @Story("Invalid Login")
    @Severity(SeverityLevel.NORMAL)
    @Description("Enter an invalid password and verify that the appropriate error alert is shown.")
    public void invalidLoginTest() {
        LoginPage loginPage = new LoginPage(getPage());

        loginPage.login("Admin", "WrongPassword!");

        String errorMsg = loginPage.getErrorMessage();
        Assert.assertFalse(errorMsg.isEmpty(),
                "Expected an error message to be displayed for invalid credentials.");
        Assert.assertTrue(errorMsg.toLowerCase().contains("invalid"),
                "Error message did not contain 'invalid'. Actual: " + errorMsg);
    }
}