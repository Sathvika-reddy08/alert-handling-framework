Alert Handling Framework (Selenium + TestNG)This project is a Selenium automation framework built using Java, TestNG, and Extent Reports.
It automates alert handling and link validation scenarios on the Rediff login page.

📌 Project Features

Selenium WebDriver with Java
TestNG for test execution
Page Object Model (POM) design
Alert handling validation
New tab verification (Privacy Policy)
Extent Reports (HTML reporting)
Config‑driven locators and URLs
Clean separation of test, page, and utility layers


📂 Project Structure
alert-handling-framework
│
├─ src/main/java
│   ├─ base
│   │   ├─ BasePage.java
│   │   └─ BaseTest.java
│   │
│   ├─ BrowserImplementation
│   │   └─ DriverFactory.java
│   │
│   ├─ configReader
│   │   └─ ObjectReader.java
│   │
│   ├─ pages
│   │   └─ LandingPage.java
│   │
│   └─ utils
│       └─ ExtentManager.java
│
├─ src/test/java
│   ├─ listeners
│   │   └─ ExtentListener.java
│   │
│   └─ tests
│       └─ RediffAlertTest.java
│
├─ testng.xml
├─ pom.xml
└─ README.md


🚀 Technologies Used

Java
Selenium WebDriver
TestNG
Maven
Extent Reports
ChromeDriver


✅ Test Scenarios Covered


Sign In Alert Validation

Click Sign In without entering credentials
Validate alert message



Forgot Password Alert Validation

Click Forgot Password → Next
Validate alert message



Privacy Policy Link Validation

Click Privacy Policy link
Verify it opens in a new browser tab




🧪 How to Run the Tests
Option 1: Using TestNG XML

Right‑click testng.xml
Select Run As → TestNG Suite

Option 2: From Test Class

Open RediffAlertTest.java
Right‑click → Run As → TestNG Test


📊 Extent Report (Test Results)

Reports are generated automatically after test execution
Location:
test-output/ExtentReport.html


Open this file in any browser to view:

Passed / Failed tests
Failure reasons
Execution timeline




🧩 Alert & Reporting Handling

Alert handling is managed in BasePage
Reporting is handled using:

ExtentManager (report setup)
ExtentListener (TestNG listener)


Listener is attached using @Listeners annotation in test class


⚙️ Prerequisites

Java JDK 8 or above
Maven
Chrome browser
ChromeDriver compatible with Chrome version


📌 Notes

This framework is extendable and easy to maintain
New tests can be added by creating new Page classes and Test classes
Reporting works automatically without modifying test logic


✅ Author
Sathvika
Automation Testing – Selenium | TestNG | Java
