package base;

import com.microsoft.playwright.Page;
import factory.PlaywrightFactory;
import io.qameta.allure.Step;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.AllureUtils;
import utils.ConfigReader;
import utils.Constants;

/**
 * Base test class inherited by all test classes.
 * Handles browser lifecycle and automatic screenshot on failure.
 */
public class BaseTest {

    protected PlaywrightFactory factory;

    // Use a getter so concurrent method executions grab the correct ThreadLocal page
    public Page getPage() {
        return PlaywrightFactory.getPage();
    }

    // ── Lifecycle ─────────────────────────────────────────────────────────────

    @BeforeMethod(alwaysRun = true)
    @Step("Launch browser and open OrangeHRM login page")
    public void setup() {
        factory = new PlaywrightFactory();
        
        String browserName = ConfigReader.getProperty("browser");
        boolean headless = Boolean.parseBoolean(ConfigReader.getProperty("headless"));
        String url = ConfigReader.getProperty("url");

        Page page = factory.initBrowser(browserName, headless);
        
        page.setDefaultNavigationTimeout(Constants.DEFAULT_TIMEOUT);
        page.setDefaultTimeout(Constants.DEFAULT_TIMEOUT);
        page.navigate(url);
        // Wait until login page is fully loaded
        page.waitForLoadState();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        // Attach screenshot on test failure
        if (result.getStatus() == ITestResult.FAILURE) {
            AllureUtils.attachScreenshot(getPage(), "Failure Screenshot – " + result.getName());
        }
        if (factory != null) {
            factory.tearDown();
        }
    }
}