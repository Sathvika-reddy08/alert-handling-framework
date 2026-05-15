package configReader;

import java.io.FileInputStream;
import java.util.Properties;

public class ObjectReader {

	private static Properties prop = new Properties();

	// Load Object.properties file
	static {
		try {
			FileInputStream fis = new FileInputStream("ObjectRepository/Object.properties");
			prop.load(fis);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// ---------- Application URL ----------

	// Get application URL
	public static String getUrl() {
		return prop.getProperty("url");
	}

	// ---------- Locators ----------

	// Get Sign In button locator
	public static String getSignInButton() {
		return prop.getProperty("signin_btn");
	}

	// Get Forgot Password link locator
	public static String getForgotPasswordLink() {
		return prop.getProperty("forgot_pwd");
	}

	// Get Next button locator
	public static String getNextButton() {
		return prop.getProperty("next_btn");
	}

	// Get Back to Login link locator
	public static String getBackToLoginLink() {
		return prop.getProperty("back_login");
	}

	// Get Privacy Policy link locator
	public static String getPrivacyPolicyLink() {
		return prop.getProperty("privacy_policy");
	}
}
