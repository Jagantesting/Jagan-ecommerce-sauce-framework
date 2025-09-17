# SauceDemoAutomationFramework

Hybrid Selenium automation framework for the SauceDemo demo site.

## Tech Stack
- Java 21
- Maven
- Selenium 4.x
- TestNG
- WebDriverManager
- ExtentReports
- Apache POI (Excel)
- Log4j2
- Jenkins (pipeline + job XML)

## How to run
1. Import in Eclipse: File → Import → Existing Maven Projects → Choose this folder.
2. Or run from command line:
   ```bash
   mvn clean test
   ```
3. Reports will be generated in `/reports/ExtentReport.html` and screenshots in `/reports/screenshots/`.
4. Logs will be in `/logs/` (daily rolling logs).

## Notes
- Default browser is Chrome. Change via `src/test/resources/config.properties` or override in `testng.xml`.
- Sample test data is in `src/test/resources/testdata.xlsx`.
