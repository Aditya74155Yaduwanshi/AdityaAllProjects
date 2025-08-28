package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;

import browser.Browser;
import locators.Locators;

public class Landing extends Browser {
	static JavascriptExecutor js = (JavascriptExecutor) driver;
	static Actions action=new Actions(driver);
	
	public static void clickManageEmployee() throws InterruptedException
	{		JavascriptExecutor js = (JavascriptExecutor) driver;

	    js.executeScript("arguments[0].click();", Locators.clickManageEmployee());
		Thread.sleep(2500);

	}
	
	public static void redirectEmployeeList() throws InterruptedException
	{		JavascriptExecutor js = (JavascriptExecutor) driver;

	    js.executeScript("arguments[0].click();", Locators.redirectEmployeeList());
		Thread.sleep(2000);

	}
	public static void clickEmployeePlaceholder(String Employee) throws InterruptedException
	{ Actions action=new Actions(driver);
	    Locators.clickEmployeePlaceholder().sendKeys(Employee);
		Thread.sleep(1000);
		action.sendKeys(Keys.ENTER).build().perform();
		Thread.sleep(2500);

	}
	public static void clickEmployeeThreeDots() throws InterruptedException
	{JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].click();", Locators.clickEmployeeThreeDots());
		Thread.sleep(1000);

	}
	public static void clickEmployeeView() throws InterruptedException
	{JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].click();", Locators.clickEmployeeView());
		Thread.sleep(1800);

	}
	
	
	
	

}
