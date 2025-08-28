package Scenario1;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class ReusableMethodsStaflexx {
	static WebDriver driver;

	public ReusableMethodsStaflexx(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}
	
	JavascriptExecutor js = (JavascriptExecutor) driver;

	public void performClickOnWebelement(String xpathlocator) {
		// System.out.println("inside");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement ele451 = driver.findElement(By.xpath(xpathlocator));
		js.executeScript("arguments[0].click()", ele451);
		// System.out.println("outside");
	}
	
	public static void waitForElementToAppear(int ms) throws InterruptedException {
		Thread.sleep(ms);
	}
	
	
}
