package tests;

import base.BaseTest;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import utils.ConfigReader;

/**
 * Test class covering Dashboard scenarios on OrangeHRM demo site.
 *
 * Scenarios:
 *  TC-03 : Dashboard displays the Quick Launch panel and side navigation
 */
@Epic("OrangeHRM Web Application")
@Feature("Dashboard")
public class DashboardTest extends BaseTest {

    @Test(priority = 1, description = "Dashboard should show Quick Launch panel and side-nav after login", groups = {"dashboard", "smoke", "regression"})
    @Story("Dashboard Widgets")
    @Severity(SeverityLevel.NORMAL)
    @Description("Login with valid credentials and assert the Quick Launch panel and side navigation " +
                 "are visible on the Dashboard.")
    public void dashboardWidgetsTest() {
        // Step 1 – Login
        LoginPage loginPage = new LoginPage(getPage());
        step_login(loginPage);

        // Step 2 – Verify Dashboard elements
        DashboardPage dashboardPage = new DashboardPage(getPage());
        step_verifyQuickLaunch(dashboardPage);
        step_verifySideNav(dashboardPage);
        step_verifyUserDropdown(dashboardPage);
    }

    @Step("Login with valid credentials")
    private void step_login(LoginPage loginPage) {
        loginPage.login(ConfigReader.getProperty("username"), ConfigReader.getProperty("password"));
        // waitForLoadState is called inside clickLoginButton(); URL check here
        if (!getPage().url().contains("dashboard")) {
            getPage().waitForLoadState();
        }
    }

    @Step("Verify the Quick Launch panel is visible")
    private void step_verifyQuickLaunch(DashboardPage dashboardPage) {
        Assert.assertTrue(dashboardPage.isQuickLaunchPanelVisible(),
                "Quick Launch panel was not visible on the Dashboard.");
    }

    @Step("Verify the side navigation is visible")
    private void step_verifySideNav(DashboardPage dashboardPage) {
        Assert.assertTrue(dashboardPage.isSideNavVisible(),
                "Side navigation was not visible on the Dashboard.");
    }

    @Step("Verify the user dropdown is visible")
    private void step_verifyUserDropdown(DashboardPage dashboardPage) {
        Assert.assertTrue(dashboardPage.isUserDropdownVisible(),
                "User dropdown was not visible on the Dashboard.");
    }
}
