# Swag Labs Automation

This project automates the Swag Labs web application using Selenium WebDriver, TestNG, and ExtentReports.  
It follows the Page Object Model for maintainable and scalable test automation.

## Java Version

- 11 (Ensure your environment uses Java 11 or compatible)

## Project Structure

- `src/main/java/pages/` \- Page Object classes for each app page
- `src/main/java/base/` \- Base test setup and teardown
- `src/main/java/utilities/` \- Utilities (driver, config, screenshots, reporting)
- `src/main/java/listeners/` \- TestNG listeners
- `src/test/java/tests/` \- Test classes
- `src/test/java/testdata/` \- Data providers
- `src/test/resources/` \- Config files and test data
- `testng.xml` \- TestNG suite configuration

## How to Run

1. Install Java 11 and Maven.
2. Update `src/test/resources/config.properties` with your settings.
3. Run tests using Maven:
4. View the report at `test-output/AutomationReport.html`.

## Key Features

- Page Object Model
- Data-driven testing
- Screenshot capture on steps
- ExtentReports integration
- TestNG listeners

## Dependencies

- Selenium WebDriver
- TestNG
- ExtentReports

## Author

Mathonsi Phanuel
