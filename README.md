# Project information

This is a highly scalable and easily maintainable end-to-end automated testing framework built using **Java**, **Playwright**, and **TestNG**. It is integrated with **Allure Reports** for comprehensive test execution reporting and supports concurrent parallel execution.

## Project Structure

```text
playwright-framework/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── factory/          # Core setup (PlaywrightFactory) implementing ThreadLocal for thread safety
│   │   │   ├── pages/            # Page Object Model (POM) classes (e.g., LoginPage, AdminPage)
│   │   │   └── utils/            # Reusable helper utilities (ConfigReader, Constants, ElementActions, AllureUtils)
│   │   └── resources/
│   │       └── config.properties # Centralized environment configuration (URL, credentials, browser type)
│   └── test/
│       ├── java/
│       │   ├── base/             # Base test configuration classes (BaseTest)
│       │   ├── listeners/        # Custom TestNG listeners for Allure attachments
│       │   └── tests/            # Test implementation classes grouped by features
├── pom.xml                       # Maven configuration containing dependencies and parallel execution settings
└── README.md
```

## How to Run the Project

### Prerequisites
- **Java 21** or higher
- **Maven** installed

### Execution Commands

The framework uses Maven Surefire plugin. You can execute tests from the command line using standard Maven commands.

**Run all tests (in parallel):**
```bash
mvn clean test
```

**Run specific test groups (Tags):**
Tests are categorized using TestNG groups (e.g., `smoke`, `regression`, `login`, `admin`, `dashboard`).
```bash
mvn clean test -Dgroups="smoke"
mvn clean test -Dgroups="login,admin"
```

**Generate and Serve Allure Report:**
After running the tests, an Allure report is automatically generated in `target/allure-results`. To view the interactive HTML report, run:
```bash
mvn allure:serve
```

## How to Add New Tests

1. **Create/Update Page Objects (`src/main/java/pages`)**:
   - If you are interacting with a new page, create a new class (e.g., `ProfilePage.java`).
   - Define Locators using Playwright's specific strategies (e.g., `page.locator("...")`).
   - Create methods to interact with elements. Utilize the `ElementActions` wrapper if desired to automatically capture Allure steps.

2. **Create the Test Class (`src/test/java/tests`)**:
   - Create a new test class (e.g., `ProfileTest.java`) that extends `BaseTest`.
   - The `BaseTest` automatically handles browser initialization and cleanup.

3. **Write the Test Method**:
   - Annotate your test with `@Test` and assign appropriate `groups` (e.g., `groups = {"profile", "regression"}`).
   - Use `getPage()` provided by `BaseTest` to initialize your Page Objects in a thread-safe manner.
   - Use `@Step`, `@Description`, `@Severity`, and `@Story` annotations to enrich the Allure report.

**Example Test:**
```java
package tests;

import base.BaseTest;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProfilePage;

@Epic("OrangeHRM Web Application")
@Feature("Profile Module")
public class ProfileTest extends BaseTest {

    @Test(priority = 1, description = "User should be able to view profile", groups = {"profile", "smoke"})
    @Story("View Profile")
    @Severity(SeverityLevel.CRITICAL)
    public void viewProfileTest() {
        // Initialize Page Object
        ProfilePage profilePage = new ProfilePage(getPage());
        
        // Interact and Verify
        profilePage.navigateToProfile();
        Assert.assertTrue(profilePage.isProfileVisible(), "Profile was not visible");
    }
}
```

## Configuration Management
All environment-specific variables such as URLs, credentials, and browser type are managed centrally.
You can modify execution behavior by changing the values in:
`src/main/resources/config.properties`

```properties
url=https://opensource-demo.orangehrmlive.com/web/index.php/auth/login
username=Admin
password=admin123
browser=chromium
headless=true
```
