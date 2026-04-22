package tests;

import base.BaseTest;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AdminPage;
import pages.LoginPage;
import utils.ConfigReader;

/**
 * Test class covering Admin section scenarios on OrangeHRM demo site.
 *
 * Scenarios:
 *  TC-04 : Admin → User Management → Users table is visible
 *  TC-05 : Admin → Job → Job Titles page heading is correct
 */
@Epic("OrangeHRM Web Application")
@Feature("Admin Module")
public class AdminTest extends BaseTest {

    // ── TC-04 ─────────────────────────────────────────────────────────────────

    @Test(priority = 1, description = "Admin > User Management > Users table should be displayed", groups = {"admin", "regression"})
    @Story("User Management")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Login, navigate to Admin → User Management → Users, and verify the users table is rendered.")
    public void adminUserManagementTest() {
        // Step 1 – Login
        loginAsAdmin();

        // Step 2 – Navigate to User Management
        AdminPage adminPage = new AdminPage(getPage());
        step_openAdmin(adminPage);
        step_goToUserManagement(adminPage);

        // Step 3 – Verify table
        step_verifyUserTable(adminPage);
    }

    @Step("Login as Admin")
    private void loginAsAdmin() {
        LoginPage loginPage = new LoginPage(getPage());
        loginPage.login(ConfigReader.getProperty("username"), ConfigReader.getProperty("password"));
        // waitForLoadState already called inside login(); verify we landed on dashboard
        if (!getPage().url().contains("dashboard")) {
            getPage().waitForLoadState();
        }
    }

    @Step("Click the Admin menu item")
    private void step_openAdmin(AdminPage adminPage) {
        adminPage.clickAdminMenu();
    }

    @Step("Navigate to User Management → Users")
    private void step_goToUserManagement(AdminPage adminPage) {
        adminPage.navigateToUserManagement();
    }

    @Step("Verify the system users table is visible")
    private void step_verifyUserTable(AdminPage adminPage) {
        Assert.assertTrue(adminPage.isUserTableVisible(),
                "System users table was not displayed in User Management.");
    }

    // ── TC-05 ─────────────────────────────────────────────────────────────────

    @Test(priority = 2, description = "Admin > Job > Job Titles page heading should be 'Job Titles'", groups = {"admin", "regression"})
    @Story("Job Titles")
    @Severity(SeverityLevel.NORMAL)
    @Description("Login, navigate to Admin → Job → Job Titles, and verify the page heading reads 'Job Titles'.")
    public void adminJobTitlesTest() {
        // Step 1 – Login
        loginAsAdmin();

        // Step 2 – Navigate to Job Titles
        AdminPage adminPage = new AdminPage(getPage());
        step_openAdmin(adminPage);
        step_goToJobTitles(adminPage);

        // Step 3 – Verify page heading
        step_verifyJobTitlesHeading(adminPage);
    }

    @Step("Navigate to Job → Job Titles")
    private void step_goToJobTitles(AdminPage adminPage) {
        adminPage.navigateToJobTitles();
    }

    @Step("Verify page heading is 'Job Titles'")
    private void step_verifyJobTitlesHeading(AdminPage adminPage) {
        String heading = adminPage.getPageHeading();
        Assert.assertEquals(heading, "Job Titles",
                "Page heading mismatch. Actual: " + heading);
    }
}
