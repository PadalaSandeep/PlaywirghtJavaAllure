package utils;

import com.microsoft.playwright.Page;
import io.qameta.allure.Step;

/**
 * Common Element Actions wrapper for Playwright.
 * Adds logging, Allure steps, and standardizes waits or interactions.
 */
public class ElementActions {

    private Page page;

    public ElementActions(Page page) {
        this.page = page;
    }

    @Step("Click element: {selector}")
    public void clickElement(String selector) {
        page.locator(selector).click();
    }

    @Step("Enter text into {selector}: {text}")
    public void enterText(String selector, String text) {
        page.locator(selector).fill(text);
    }

    @Step("Get text from element: {selector}")
    public String getText(String selector) {
        return page.locator(selector).innerText();
    }

    @Step("Check if element is visible: {selector}")
    public boolean isElementVisible(String selector) {
        return page.locator(selector).isVisible();
    }

    @Step("Wait for element to be visible: {selector}")
    public void waitForVisible(String selector) {
        page.locator(selector).waitFor();
    }
}
