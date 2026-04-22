package factory;

import com.microsoft.playwright.*;

public class PlaywrightFactory {

    private static ThreadLocal<Playwright> tlPlaywright = new ThreadLocal<>();
    private static ThreadLocal<Browser> tlBrowser = new ThreadLocal<>();
    private static ThreadLocal<BrowserContext> tlBrowserContext = new ThreadLocal<>();
    private static ThreadLocal<Page> tlPage = new ThreadLocal<>();

    public static Playwright getPlaywright() {
        return tlPlaywright.get();
    }

    public static Browser getBrowser() {
        return tlBrowser.get();
    }

    public static BrowserContext getBrowserContext() {
        return tlBrowserContext.get();
    }

    public static Page getPage() {
        return tlPage.get();
    }

    /**
     * Initialises the browser and returns a fresh Page.
     *
     * @param browserName chromium | firefox | webkit
     * @param headless    true to run headless
     */
    public Page initBrowser(String browserName, boolean headless) {
        tlPlaywright.set(Playwright.create());

        BrowserType.LaunchOptions opts = new BrowserType.LaunchOptions()
                .setHeadless(headless)
                .setSlowMo(50); // slight slow-mo helps visibility

        switch (browserName.toLowerCase()) {
            case "chromium":
                tlBrowser.set(getPlaywright().chromium().launch(opts));
                break;
            case "firefox":
                tlBrowser.set(getPlaywright().firefox().launch(opts));
                break;
            case "webkit":
                tlBrowser.set(getPlaywright().webkit().launch(opts));
                break;
            default:
                throw new IllegalArgumentException("Unsupported browser: " + browserName);
        }

        tlBrowserContext.set(getBrowser().newContext(new Browser.NewContextOptions()
                .setViewportSize(1440, 900)));
        tlPage.set(getBrowserContext().newPage());
        return getPage();
    }

    /** Convenience overload – defaults to chromium non-headless. */
    public Page initBrowser(String browserName) {
        return initBrowser(browserName, false);
    }

    /**
     * Captures a screenshot of the current page as PNG bytes.
     * Useful for attaching to Allure reports on failure.
     */
    public byte[] takeScreenshot() {
        if (getPage() != null) {
            return getPage().screenshot(new Page.ScreenshotOptions().setFullPage(true));
        }
        return new byte[0];
    }

    public void tearDown() {
        if (getPage() != null) {
            getPage().close();
            tlPage.remove();
        }
        if (getBrowserContext() != null) {
            getBrowserContext().close();
            tlBrowserContext.remove();
        }
        if (getBrowser() != null) {
            getBrowser().close();
            tlBrowser.remove();
        }
        if (getPlaywright() != null) {
            getPlaywright().close();
            tlPlaywright.remove();
        }
    }
}