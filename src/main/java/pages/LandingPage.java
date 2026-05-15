package pages;

import configReader.ObjectReader;
import utils.ReusableMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.Set;

public class LandingPage extends ReusableMethods {

	// ---------- Locators ----------
	private By signInBtn = By.xpath(ObjectReader.getSignInButton());
	private By nextBtn = By.xpath(ObjectReader.getNextButton());
	private By forgotPwdLink = By.linkText(ObjectReader.getForgotPasswordLink());
	private By backToLoginLink = By.linkText(ObjectReader.getBackToLoginLink());
	private By privacyPolicyLink = By.linkText(ObjectReader.getPrivacyPolicyLink());

	// ---------- Constructor ----------
	public LandingPage(WebDriver driver) {
		super(driver);
		driver.get(ObjectReader.getUrl());
	}

	// ---------- Actions ----------

	// Click Sign In without entering data and return alert text
	public String clickSignInAndGetAlertText() {
		click(signInBtn);
		return getTextAndAcceptAlert();
	}

	// Click Forgot Password → Next and return alert text
	public String clickForgotPasswordAndGetAlertText() {
		click(forgotPwdLink);
		click(nextBtn);
		return getTextAndAcceptAlert();
	}

	// Navigate back to login page
	public void clickBackToLogin() {
		click(backToLoginLink);
	}

	// Verify Privacy Policy opens in a new tab
	public boolean isPrivacyPolicyOpenedInNewTab() {

		// Store parent window
		String parentWindow = driver.getWindowHandle();

		// Find privacy policy link using BasePage find()
		WebElement privacyLink = find(privacyPolicyLink);

		// Scroll to element using BasePage method
		scrollToElement(privacyLink);

		// Click using JS to avoid interception issues
		jsClick(privacyLink);

		// Wait until new tab opens
		wait.until(driver -> driver.getWindowHandles().size() > 1);

		// Identify new tab
		Set<String> windows = driver.getWindowHandles();
		String newTab = null;

		for (String win : windows) {
			if (!win.equals(parentWindow)) {
				newTab = win;
				break;
			}
		}

		// If no new tab found, return false
		if (newTab == null) {
			return false;
		}

		// Switch to new tab
		driver.switchTo().window(newTab);

		// Validate privacy policy page
		String url = driver.getCurrentUrl().toLowerCase();
		String title = driver.getTitle().toLowerCase();

		boolean isPrivacyPage = url.contains("policy") || title.contains("policy") || url.contains("terms")
				|| title.contains("terms");

		// Close new tab and switch back
		driver.close();
		driver.switchTo().window(parentWindow);

		return isPrivacyPage;
	}

}
