# SpiceJet Automation Framework with ExtentReports

## Project Structure
```
spicejet-automation/
├── src/
│   ├── main/java/
│   │   ├── pages/           # Page Object Model classes
│   │   ├── utils/           # Utility classes
│   │   └── constants/       # Application constants
│   └── test/
│       ├── java/tests/      # Test classes
│       └── resources/       # Test data and configuration
├── test-output/             # ExtentReports and screenshots
├── pom.xml                  # Maven configuration
└── testng.xml              # TestNG suite configuration
```

## Running Tests with ExtentReports

### Prerequisites
- Java 11+
- Maven installed and in PATH

### Commands

1. **Run tests in headed mode (default):**
   ```bash
   mvn clean test
   ```

2. **Run tests in headless mode:**
   ```bash
   mvn clean test -Dheadless=true
   ```

3. **View ExtentReport:**
   Open `test-output/extent-reports/report_[timestamp].html` in browser

## ExtentReports Features Included

- **Test execution details** with pass/fail status
- **Screenshots** on test failures
- **Step-by-step** test execution logs
- **System information** and environment details
- **Test descriptions** and documentation
- **Timeline** view of test execution

## Report Details

The ExtentReport includes:
- Test execution timeline
- Test results with pass/fail status
- Detailed step-by-step execution logs
- Screenshots for failed tests
- Browser and environment information
- Test execution statistics