package pages;

import org.openqa.selenium.JavascriptExecutor;

import browser.Browser;
import locators.Locators;

public class LoginPage extends Browser {
	static JavascriptExecutor js = (JavascriptExecutor) driver;
	public static void sendEmail(String Email)
	{
		Locators.loginEmailTextbox().sendKeys(Email);;
	}
	
	public static void sendPasswod(String password) throws InterruptedException
	{
		Locators.loginPasswordTextbox().sendKeys(password);
		Thread.sleep(500);
	}
	public static void clickLoginButton() throws InterruptedException
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].click();", Locators.loginLoginButton());
		//Locators.loginLoginButton().click();
		Thread.sleep(3500);

	}

	
}
