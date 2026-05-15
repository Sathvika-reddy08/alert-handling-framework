package utils2;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

import browsers.BrowserImplementation;
import configReader.ObjectReader;

public class BaseTest {

	// WebDriver instance used by test classes
	protected WebDriver driver;

	// This method runs before the test class
	// It launches the browser and opens the application URL
	@Parameters("browser")
	@BeforeClass
	public void setup(@Optional("chrome") String browser) {
		driver = BrowserImplementation.getDriver(browser);
		driver.get(ObjectReader.getUrl());
	}

	// This method runs after the test class
	// It closes the browser and quits the driver
	@AfterClass
	public void tearDown() {
		BrowserImplementation.quitDriver();
	}
}
