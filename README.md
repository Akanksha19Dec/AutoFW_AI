# Salesforce Enterprise Automation Framework

This is a robust, enterprise-level test automation framework built to automate the Salesforce login page. It demonstrates best practices in test automation, including the Page Object Model (POM), data externalization, and comprehensive reporting.

## Technology Stack
- **Language**: Java 11+
- **Automation Tool**: Selenium WebDriver 4.18.1
- **Testing Framework**: TestNG 7.9.0
- **Build Tool**: Maven
- **Driver Management**: WebDriverManager 5.7.0
- **Reporting**: ExtentReports 5.1.1

## Framework Features
- **Page Object Model (POM)**: Implemented using PageFactory for clean separation of UI elements and test logic (`LoginPage.java`).
- **Data Externalization**: Test data and environment configurations (URL, browser, timeouts, credentials) are stored securely in `src/test/resources/config.properties` and accessed via `ConfigReader.java`.
- **Centralized Setup/Teardown**: A `BaseTest.java` class manages the WebDriver lifecycle, driver initialization (Chrome, Firefox, Edge), and window/timeout configurations for all tests.
- **Robust Synchronization**: Strictly uses explicit waits (`WebDriverWait`) to handle dynamic elements and network latency, completely avoiding `Thread.sleep()`.
- **Advanced Reporting**: Integrated with ExtentReports via a custom TestNG `TestListener`. Generates rich HTML reports at `test-output/ExtentReport.html`.
- **Automatic Failure Screenshots**: Automatically captures and embeds Base64 screenshots directly into the Extent report whenever a test fails.
- **Unified Test Execution**: Valid and invalid login scenarios are combined into a single `LoginTest.java` executed sequentially, managed by `testng.xml`.

## Prerequisites
1.  **Java Development Kit (JDK)**: Version 11 or higher installed and configured in your system path.
2.  **Apache Maven**: Installed and configured in your system path.
3.  **Local Browsers**: Ensure the browser you intend to test on (default is Chrome) is installed.

## Getting Started

1.  **Clone/Download the repository** to your local machine.
2.  **Update Configuration**: 
    Navigate to `src/test/resources/config.properties` and update the test credentials. The framework uses the `valid.username` and `valid.password` values to attempt a successful login.
    ```properties
    browser=chrome
    url=https://login.salesforce.com/?locale=in
    valid.username=YOUR_SALESFORCE_USERNAME
    valid.password=YOUR_SALESFORCE_PASSWORD
    ```

## Executing Tests

You can execute the automated test suite using Maven from the command line:

```bash
# Run the entire suite using the surefire plugin
mvn clean test
```

Alternatively, you can run the suite directly via your IDE by right-clicking on the `testng.xml` file located in the root directory and selecting **Run '...'\testng.xml**.

## Viewing the Report

After test execution, the framework automatically generates a detailed HTML report. You can view the results by opening the following file in any web browser:

```
test-output/ExtentReport.html
```

If a test fails, the report will include the exact exception trace along with a screenshot of the browser at the exact moment of failure.
