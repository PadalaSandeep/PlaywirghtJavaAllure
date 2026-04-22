package pages;

import com.microsoft.playwright.Page;

/**
 * Page Object for the OrangeHRM Dashboard page.
 */
public class DashboardPage {

    private final Page page;

    // ── Locators ──────────────────────────────────────────────────────────────
    // OrangeHRM uses .oxd-sidepanel (div, not nav)
    private static final String QUICK_LAUNCH_PANEL  = ".oxd-grid-item--gutters";
    private static final String SIDE_PANEL          = ".oxd-sidepanel";
    private static final String USER_DROPDOWN       = ".oxd-userdropdown";
    private static final String DASHBOARD_HEADER    = "h6.oxd-text--h6";

    // ── Constructor ───────────────────────────────────────────────────────────
    public DashboardPage(Page page) {
        this.page = page;
    }

    // ── Actions ───────────────────────────────────────────────────────────────

    public boolean isQuickLaunchPanelVisible() {
        page.waitForSelector(QUICK_LAUNCH_PANEL);
        return page.isVisible(QUICK_LAUNCH_PANEL);
    }

    public boolean isSideNavVisible() {
        page.waitForSelector(SIDE_PANEL);
        return page.isVisible(SIDE_PANEL);
    }

    public String getDashboardHeading() {
        page.waitForSelector(DASHBOARD_HEADER);
        return page.textContent(DASHBOARD_HEADER).trim();
    }

    public boolean isUserDropdownVisible() {
        page.waitForSelector(USER_DROPDOWN);
        return page.isVisible(USER_DROPDOWN);
    }
}
