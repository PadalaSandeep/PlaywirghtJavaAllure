package listeners;

import io.qameta.allure.Allure;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * TestNG listener that bridges test lifecycle events to Allure.
 * Allure-TestNG already ships its own listener (AllureTestNg),
 * but this custom one lets us emit extra step/label information.
 */
public class AllureListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("[Allure] ▶ Starting: " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("[Allure] ✅ PASSED:  " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("[Allure] ❌ FAILED:  " + result.getName()
                + " | " + result.getThrowable().getMessage());
        // Add failure details as an Allure step
        Allure.step("Test failed: " + result.getThrowable().getMessage());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("[Allure] ⏭ SKIPPED: " + result.getName());
    }

    @Override
    public void onStart(ITestContext context) {
        System.out.println("[Allure] 🚀 Suite starting: " + context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("[Allure] 🏁 Suite finished: " + context.getName()
                + " | Passed=" + context.getPassedTests().size()
                + " | Failed=" + context.getFailedTests().size()
                + " | Skipped=" + context.getSkippedTests().size());
    }
}
