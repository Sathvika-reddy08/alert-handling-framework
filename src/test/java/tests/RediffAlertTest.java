package tests;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pages.LandingPage;
import utils2.BaseTest;

public class RediffAlertTest extends BaseTest {

	// LandingPage object for page actions
	private LandingPage landingPage;

	// This method runs before test execution
	// It initializes the LandingPage using the driver from BaseTest
	@BeforeClass
	public void setUp() {
		// driver is already initialized in BaseTest
		landingPage = new LandingPage(driver);
	}

	// This test verifies alert shown when Sign In is clicked without username
	@Test(priority = 1)
	public void testSignInAlert() {
		String alertText = landingPage.clickSignInAndGetAlertText();
		Reporter.log("Alert text fetched: " + alertText + "<br/>");

		Assert.assertEquals(alertText, "Please enter a valid user name", "Alert text mismatch for Sign In");

		Reporter.log("Correct Sign In alert verified and alert closed<br/><br/>");
	}

	// This test verifies alert shown when Forgot Password is clicked without email
	@Test(priority = 2)
	public void testForgotPasswordAlert() {
		String alertText = landingPage.clickForgotPasswordAndGetAlertText();
		Reporter.log("Alert text fetched: " + alertText + "<br/>");

		Assert.assertEquals(alertText, "Please enter your email ID", "Alert text mismatch for Forgot Password");

		Reporter.log("Correct Forgot Password alert verified and alert closed<br/>");
		landingPage.clickBackToLogin();
	}

	// This test verifies Privacy Policy opens in a new tab
	@Test(priority = 3)
	public void testPrivacyPolicyNewTab() {
		boolean isOpened = landingPage.isPrivacyPolicyOpenedInNewTab();

		Assert.assertTrue(isOpened, "Privacy Policy did not open in new tab");

		Reporter.log("Privacy Policy page opened in new tab and verified<br/>");
	}

	// This method runs after each test method
	// It logs test result in TestNG report
	@AfterMethod
	public void addReportLog(ITestResult result) {
		if (result.getStatus() == ITestResult.SUCCESS) {
			Reporter.log("TEST PASSED : " + result.getMethod().getMethodName() + "<br/><br/>");
		} else if (result.getStatus() == ITestResult.FAILURE) {
			Reporter.log("TEST FAILED : " + result.getMethod().getMethodName() + "<br/>");
		}
	}
}










































//entent report

//package tests;
//
//import com.aventstack.extentreports.ExtentReports;
//import com.aventstack.extentreports.ExtentTest;
//import com.aventstack.extentreports.reporter.ExtentSparkReporter;
//
//import org.testng.Assert;
//import org.testng.annotations.*;
//
//import pages.LandingPage;
//import utils.BaseTest;
//import utils.ReusableMethods;
//
///**
//* Case Study: Alert Handling – Rediff
//*/
//public class RediffAlertTest extends BaseTest {
//
//	LandingPage landingPage;
//	ExtentReports extent;
//	ExtentTest test;
//
//	// Setup Extent Report
//	@BeforeSuite
//	public void setupReport() {
//		ExtentSparkReporter spark = new ExtentSparkReporter("reports/ExtentReport.html");
//		extent = new ExtentReports();
//		extent.attachReporter(spark);
//	}
//
//	// Initialize page objects
//	@BeforeClass
//	public void setUp() {
//		landingPage = new LandingPage(driver);
//	}
//
//	// Test Case 1: Sign In alert validation
//	@Test(priority = 1)
//	public void testSignInAlert() {
//
//		test = extent.createTest("Sign In Alert Validation");
//
//		try {
//			String alertText = landingPage.clickSignInAndGetAlertText();
//			Assert.assertEquals(alertText, "Please enter a valid user name");
//
//			String path = ReusableMethods.captureScreenshot(driver, "SignInAlert");
//			test.pass("Sign In alert verified").addScreenCaptureFromPath(path);
//
//		} catch (Exception e) {
//			String path = ReusableMethods.captureScreenshot(driver, "SignInAlert_Fail");
//			test.fail("Sign In alert validation failed").addScreenCaptureFromPath(path);
//			throw e;
//		}
//	}
//
//	// Test Case 2: Forgot Password alert validation
//	@Test(priority = 2)
//	public void testForgotPasswordAlert() {
//
//		test = extent.createTest("Forgot Password Alert Validation");
//
//		try {
//			String alertText = landingPage.clickForgotPasswordAndGetAlertText();
//			Assert.assertEquals(alertText, "Please enter your email ID");
//
//			landingPage.clickBackToLogin();
//
//			String path = ReusableMethods.captureScreenshot(driver, "ForgotPassword");
//			test.pass("Forgot Password alert verified").addScreenCaptureFromPath(path);
//
//		} catch (Exception e) {
//			String path = ReusableMethods.captureScreenshot(driver, "ForgotPassword_Fail");
//			test.fail("Forgot Password alert validation failed").addScreenCaptureFromPath(path);
//			throw e;
//		}
//	}
//
//	 //Test Case 3: Privacy Policy new tab validation
//	@Test(priority = 3)
//	public void testPrivacyPolicyNewTab() {
//
//		test = extent.createTest("Privacy Policy New Tab Verification");
//
//		try {
//			boolean opened = landingPage.isPrivacyPolicyOpenedInNewTab();
//			Assert.assertTrue(opened);
//
//			String path = ReusableMethods.captureScreenshot(driver, "PrivacyPolicy");
//			test.pass("Privacy Policy opened in new tab").addScreenCaptureFromPath(path);
//
//		} catch (Exception e) {
//			String path = ReusableMethods.captureScreenshot(driver, "PrivacyPolicy_Fail");
//			test.fail("Privacy Policy verification failed").addScreenCaptureFromPath(path);
//			throw e;
//		}
//	}
//	
//	
//
//	// Flush Extent Report
//	@AfterSuite
//	public void flushReport() {
//		extent.flush();
//	}
//}
