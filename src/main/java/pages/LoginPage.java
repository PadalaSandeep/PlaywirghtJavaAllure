package pages;

import com.microsoft.playwright.Page;

/**
 * Page Object for the OrangeHRM login page.
 * URL: https://opensource-demo.orangehrmlive.com/web/index.php/auth/login
 */
public class LoginPage {

    private final Page page;

    // ── Locators ──────────────────────────────────────────────────────────────
    private static final String USERNAME_INPUT  = "input[name='username']";
    private static final String PASSWORD_INPUT  = "input[name='password']";
    private static final String LOGIN_BUTTON    = "button[type='submit']";
    private static final String ERROR_MESSAGE   = ".oxd-alert-content-text";
    private static final String DASHBOARD_HEADER = "h6.oxd-text--h6";

    // ── Constructor ───────────────────────────────────────────────────────────
    public LoginPage(Page page) {
        this.page = page;
    }

    // ── Actions ───────────────────────────────────────────────────────────────

    public void navigateTo(String url) {
        page.navigate(url);
        page.waitForLoadState();
    }

    public void enterUsername(String username) {
        page.waitForSelector(USERNAME_INPUT);
        page.fill(USERNAME_INPUT, username);
    }

    public void enterPassword(String password) {
        page.fill(PASSWORD_INPUT, password);
    }

    public void clickLoginButton() {
        page.click(LOGIN_BUTTON);
        // Wait for navigation to settle after login click
        page.waitForLoadState();
    }

    /** One-stop login helper. */
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    // ── Assertions / Getters ─────────────────────────────────────────────────

    public String getErrorMessage() {
        page.waitForSelector(ERROR_MESSAGE);
        return page.textContent(ERROR_MESSAGE).trim();
    }

    public String getDashboardTitle() {
        page.waitForSelector(DASHBOARD_HEADER);
        return page.textContent(DASHBOARD_HEADER).trim();
    }

    public boolean isDashboardDisplayed() {
        // OrangeHRM redirects to /dashboard/index after login
        page.waitForLoadState();
        return page.url().contains("dashboard");
    }
}