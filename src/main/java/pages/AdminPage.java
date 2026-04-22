package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;


/**
 * Page Object for the OrangeHRM Admin section.
 */
public class AdminPage {

    private final Page page;

    // ── Locators ──────────────────────────────────────────────────────────────
    private static final String PAGE_HEADER = "h6.oxd-text--h6";
    private static final String USER_TABLE  = ".oxd-table";

    // ── Constructor ───────────────────────────────────────────────────────────
    public AdminPage(Page page) {
        this.page = page;
    }

    // ── Actions ───────────────────────────────────────────────────────────────

    /** Clicks the "Admin" menu item in the left sidebar. */
    public void clickAdminMenu() {
        // Sidebar "Admin" link
        page.locator(".oxd-main-menu-item").filter(new Locator.FilterOptions().setHasText("Admin")).click();
        page.waitForLoadState();
    }

    /** Admin > User Management > Users */
    public void navigateToUserManagement() {
        // Top-nav "User Management" tab
        page.locator(".oxd-topbar-body-nav-tab").filter(new Locator.FilterOptions().setHasText("User Management")).click();
        // "Users" sub-menu item
        page.locator(".oxd-topbar-body-nav-tab-link").filter(new Locator.FilterOptions().setHasText("Users")).click();
        page.waitForLoadState();
    }

    /** Admin > Job > Job Titles */
    public void navigateToJobTitles() {
        // Top-nav "Job" tab
        page.locator(".oxd-topbar-body-nav-tab").filter(new Locator.FilterOptions().setHasText("Job")).click();
        // "Job Titles" sub-menu item – wait for it to appear before clicking
        page.waitForSelector(".oxd-topbar-body-nav-tab-link");
        page.locator(".oxd-topbar-body-nav-tab-link").filter(new Locator.FilterOptions().setHasText("Job Titles")).click();
        page.waitForLoadState();
        // Wait for the page heading to update away from "Admin"
        page.waitForFunction("() => document.querySelector('h6') && document.querySelector('h6').textContent.trim() !== 'Admin'");
    }

    // ── Assertions / Getters ─────────────────────────────────────────────────

    public boolean isUserTableVisible() {
        page.waitForSelector(USER_TABLE);
        return page.isVisible(USER_TABLE);
    }

    public String getPageHeading() {
        page.waitForSelector(PAGE_HEADER);
        return page.textContent(PAGE_HEADER).trim();
    }
}
