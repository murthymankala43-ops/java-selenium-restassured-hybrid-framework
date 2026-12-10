# Java Selenium + RestAssured Hybrid Automation Framework

A portfolio learning project demonstrating UI and API automation using Java, Selenium WebDriver, RestAssured, TestNG and Maven.

## Applications under test
- UI: https://www.saucedemo.com/
- API: https://restful-booker.herokuapp.com/

## Tech stack
- Java 17
- Selenium WebDriver
- RestAssured
- TestNG
- Maven
- ExtentReports
- Log4j2

## Prerequisites
1. JDK 17 or newer
2. Maven 3.8+
3. IntelliJ IDEA (or another Java IDE)
4. Chrome browser

## Import and run
1. Download or clone this repository.
2. Open the project in IntelliJ as a Maven project.
3. Allow Maven to download dependencies.
4. Run all tests:
   ```bash
   mvn clean test
   ```
5. Run only API tests:
   ```bash
   mvn clean test -Dtest=BookingApiTests
   ```
6. Run only UI tests:
   ```bash
   mvn clean test -Dtest=LoginUiTests
   ```

Selenium 4.6+ uses Selenium Manager to resolve the browser driver automatically in common setups.

## Framework design
- `DriverFactory`: creates and manages browser drivers using ThreadLocal.
- `BaseTest`: common UI test setup and teardown.
- `pages`: Page Object Model classes.
- `api`: shared API specification and service helpers.
- `ui` / `api` tests: test scenarios.
- `ExtentReportManager` and `TestListener`: HTML reporting and TestNG lifecycle integration.
- `config.properties`: environment and browser configuration.

## Included scenarios
### UI
- Successful login with a standard SauceDemo user.
- Verify the products page is displayed after login.

### API
- Retrieve booking IDs.
- Create a booking, retrieve it, update it, and delete it using the public Restful Booker demo API.

## Reports
- TestNG output: `target/surefire-reports/`
- Extent report: `reports/ExtentReport.html`

## Notes
- This is a public demo application portfolio project, not production test coverage.
- Public demo services can be rate-limited or temporarily unavailable.
- Never commit passwords, API tokens, company code, customer data, or other secrets.
- Update `config.properties` only with non-secret environment settings.

## Suggested next enhancements
- Add JSON schema validation for API responses.
- Add data-driven UI tests using TestNG DataProvider.
- Add retry handling for transient failures.
- Add GitHub Actions CI workflow.
- Add environment-specific configuration and parallel execution.
