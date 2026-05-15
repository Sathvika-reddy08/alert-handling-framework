package utils;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ReusableMethods {

	// WebDriver instance
	protected WebDriver driver;

	// WebDriverWait for explicit waits
	protected WebDriverWait wait;

	// Constructor to initialize driver and wait
	public ReusableMethods(WebDriver driver) {
		try {
			this.driver = driver;
			this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		} catch (Exception e) {
			throw new RuntimeException("Failed to initialize BasePage", e);
		}
	}

	// Finds an element and waits until it is visible
	protected WebElement find(By locator) {
		try {
			return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		} catch (TimeoutException e) {
			throw new RuntimeException("Element not visible: " + locator, e);
		}
	}

	// Clicks an element using its locator
	protected void click(By locator) {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
		} catch (Exception e) {
			throw new RuntimeException("Unable to click element: " + locator, e);
		}
	}

	// Clicks an element using WebElement reference
	protected void click(WebElement element) {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(element)).click();
		} catch (Exception e) {
			throw new RuntimeException("Unable to click WebElement", e);
		}
	}

	// Scrolls the page until the element is visible
	protected void scrollToElement(WebElement element) {
		try {
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
		} catch (Exception e) {
			throw new RuntimeException("Failed to scroll to element", e);
		}
	}

	// Clicks an element using JavaScript
	protected void jsClick(WebElement element) {
		try {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
		} catch (Exception e) {
			throw new RuntimeException("JavaScript click failed", e);
		}
	}

	// Gets alert text and accepts the alert
	protected String getTextAndAcceptAlert() {
		try {
			Alert alert = wait.until(ExpectedConditions.alertIsPresent());
			String text = alert.getText();
			alert.accept();
			return text;
		} catch (TimeoutException e) {
			throw new RuntimeException("Alert was not present", e);
		}
	}
}

















































//for screenshot add this method to the above file

//Capture screenshot and return relative path for ExtentReport
//public static String captureScreenshot(WebDriver driver, String name) {
//  try {
//      TakesScreenshot ts = (TakesScreenshot) driver;
//      File src = ts.getScreenshotAs(OutputType.FILE);
//
//      File dest = new File("reports/screenshots/" + name + ".png");
//      dest.getParentFile().mkdirs(); // ensure folder exists
//
//      FileUtils.copyFile(src, dest);
//
//      return "screenshots/" + name + ".png";
//
//  } catch (IOException e) {
//      throw new RuntimeException("Screenshot capture failed", e);
//  }
//}

//public class BasePage {
//
//  protected WebDriver driver;
//  protected WebDriverWait wait;
//
//  public BasePage(WebDriver driver) {
//      this.driver = driver;
//      this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//  }
//
//  protected WebElement find(By locator) {
//      return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
//  }
//
//  protected void click(By locator) {
//      wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
//  }
//
//  protected void click(WebElement element) {
//      wait.until(ExpectedConditions.elementToBeClickable(element)).click();
//  }
//
//  protected void scrollToElement(WebElement element) {
//      ((JavascriptExecutor) driver)
//              .executeScript("arguments[0].scrollIntoView(true);", element);
//  }
//
//  protected void jsClick(WebElement element) {
//      ((JavascriptExecutor) driver)
//              .executeScript("arguments[0].click();", element);
//  }
//
//  protected String getTextAndAcceptAlert() {
//      Alert alert = wait.until(ExpectedConditions.alertIsPresent());
//      String text = alert.getText();
//      alert.accept();
//      return text;
//  }
//}