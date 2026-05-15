package browsers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserImplementation {

	private static WebDriver driver;

	// Create and return WebDriver based on browser name
	public static WebDriver getDriver(String browser) {

		if (driver == null) {

			if (browser == null || browser.equalsIgnoreCase("chrome")) {
				driver = new ChromeDriver();

			} else if (browser.equalsIgnoreCase("edge")) {
				driver = new EdgeDriver();

			} else if (browser.equalsIgnoreCase("firefox")) {
				driver = new FirefoxDriver();

			} else {
				throw new RuntimeException("Invalid browser name: " + browser);
			}

			driver.manage().window().maximize();
		}

		return driver;
	}

	// Quit and clean up driver
	public static void quitDriver() {
		if (driver != null) {
			driver.quit();
			driver = null;
		}
	}
}