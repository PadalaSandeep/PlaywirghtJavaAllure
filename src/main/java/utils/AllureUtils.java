package utils;

import com.microsoft.playwright.Page;
import io.qameta.allure.Allure;
import io.qameta.allure.Attachment;

import java.io.ByteArrayInputStream;

/**
 * Utility class for attaching artefacts (screenshots, text) to Allure reports.
 */
public class AllureUtils {

    private AllureUtils() {
        // utility class – no instantiation
    }

    /**
     * Captures a full-page screenshot from the given Playwright {@link Page}
     * and attaches it to the currently running Allure test as a PNG image.
     *
     * @param page the active Playwright page
     * @param name attachment label shown in the Allure report
     */
    public static void attachScreenshot(Page page, String name) {
        if (page == null) return;
        try {
            byte[] screenshot = page.screenshot(
                    new Page.ScreenshotOptions().setFullPage(true));
            Allure.addAttachment(name, "image/png", new ByteArrayInputStream(screenshot), "png");
        } catch (Exception e) {
            System.err.println("[AllureUtils] Could not capture screenshot: " + e.getMessage());
        }
    }

    /**
     * Attaches a plain-text note to the Allure report.
     *
     * @param title   attachment label
     * @param content text content
     */
    @Attachment(value = "{title}", type = "text/plain")
    public static String attachText(String title, String content) {
        return content;
    }
}
