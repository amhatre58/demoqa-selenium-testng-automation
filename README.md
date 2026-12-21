# DemoQA Practice Form - Selenium Automation Testing

Automated testing of the **Student Registration Form** on [demoqa.com](https://demoqa.com/automation-practice-form) using Java, Selenium WebDriver, TestNG and Maven.

## About the Project
A Java program opens Chrome, fills the practice form, clicks buttons and checks the results automatically. This README also contains the test case report and the bug report for the project.

## Tools Used
- Java (JDK 17 or above)
- Selenium WebDriver 4.55.0
- TestNG 7.12.0
- Maven
- Eclipse IDE
- Google Chrome

## Project Files
```
DemoQA-Selenium-Testing
├── BaseTest.java               Opens and closes Chrome, helper methods
├── FormHomeTest.java           Page URL check
├── StudentDetailsTest.java     Typing and selecting form values
├── EmailValidationTest.java    Invalid email check
├── FormEndToEndTest.java       Full registration flow
```
All test classes are in the package `com.demo.DemoQA` and extend `BaseTest`.

## Test Case Report
| ID | Module | Test Scenario | Expected Result | Status |
|---|---|---|---|---|
| TC_01 | Form Home | Check the page URL | URL contains `demoqa.com/text-box` (see BUG002) | Fail |
| TC_02 | Student Details | Enter first name, last name and email | Each field shows the text typed | Pass |
| TC_03 | Student Details | Select gender and enter mobile number | Mobile field shows 9876543210 | Pass |
| TC_04 | Student Details | Select hobby and enter address | Address field shows the typed address | Pass |
| TC_05 | Email Validation | Submit form with an invalid email (`rahulgmail.com`) | Form is not submitted and the confirmation modal does not open | Fail |
| TC_06 | End to End | Complete student registration | Modal title is "Thanks for submitting the form" and shows name, email and mobile | Pass |

**Summary:** 6 test cases executed, 4 passed, 2 failed (66.7% pass).

## Bug Report
| Bug ID | Title | Priority | Status |
|---|---|---|---|
| BUG001 | Invalid-email test fails (TC_05). Earlier runs showed the Submit button being blocked by another element on the page | High | Open |
| BUG002 | Wrong expected URL in the `verifyURL` test script (TC_01). This is a test script defect, not a website defect | Medium | Open |
| BUG003 | JUnit and TestNG are both in `pom.xml`, so Maven may skip the TestNG tests | Medium | Open |
| BUG004 | Many form parts are not tested (date of birth, subjects, picture, state and city) | Medium | Open |
| BUG005 | The confirmation modal is checked right after the click, with no explicit wait | Medium | Open |
| BUG006 | No screenshot or HTML report is created when a test fails | Low | Open |
| BUG007 | Unused import in `BaseTest.java` | Low | Open |

## How to Run
1. Install JDK 17 or above, Eclipse and Google Chrome.
2. In Eclipse, create a new **Maven Project** and add the package `com.demo.DemoQA` under `src/test/java`.
3. Copy all the `.java` files from this repository into that package.
4. Add the **selenium-java 4.55.0** and **testng 7.12.0** dependencies to `pom.xml` and let Maven download them.
5. Right-click a test class (or a `testng.xml` listing all the classes) and choose **Run As > TestNG Test**.
6. Chrome opens and the tests run. Results appear in the Eclipse **Console** and the **Results of running suite** tab.

## Key Concepts Used
- **Java:** classes, objects, methods, inheritance, interface, exception handling, arrays
- **Selenium:** locators (`By.id`, `By.xpath`, `By.cssSelector`), `sendKeys`, `click`, `getText`, `isDisplayed`
- **Waits:** implicit wait, explicit wait (`WebDriverWait`) and a `slow()` pause method for demos
- **TestNG:** `@Test`, `@BeforeMethod`, `@AfterMethod`, `@DataProvider`, `Assert`
