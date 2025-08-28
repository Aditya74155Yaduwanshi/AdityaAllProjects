package browser;

import java.awt.HeadlessException;
import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;
import locators.Locators;

public class Browser {
	public static WebDriver driver;
	public static WebDriverWait wait;

		public static WebDriver setDriver()
		{

			WebDriverManager.chromedriver().setup();
			 driver = new ChromeDriver();
			return driver;
		}
		
		public static void getUrl(String url)
		{
			driver.get(url);
			driver.manage().window().maximize();
			driver.manage().deleteAllCookies();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		}
		
		public static String copyTextInClipbaord(String xpath) throws InterruptedException, HeadlessException, UnsupportedFlavorException, IOException {
			 
			 WebElement element = driver.findElement(By.xpath(xpath));	    
			 Actions actions = new Actions(driver);
			 JavascriptExecutor js = (JavascriptExecutor) driver;
			 js.executeScript("window.scrollBy(0,250);");
	         Thread.sleep(1000);
			 js.executeScript("arguments[0].click();", element);
	         Thread.sleep(1000);
	         actions.moveToElement(element).doubleClick().build().perform();
	         Thread.sleep(1000);
	         actions.keyDown(Keys.CONTROL).sendKeys("a").sendKeys("c").keyUp(Keys.CONTROL).build().perform();
	         String copiedText = (String) Toolkit.getDefaultToolkit()
	                .getSystemClipboard().getData(DataFlavor.stringFlavor);
	        // System.out.println("Copied Text: " + copiedText);
	         return copiedText;
		}
		public static String copyTextInClipbaordElement(WebElement element) throws InterruptedException, HeadlessException, UnsupportedFlavorException, IOException {
			 
			 //WebElement element = driver.findElement(By.xpath(xpath));	    
			 Actions actions = new Actions(driver);
			 JavascriptExecutor js = (JavascriptExecutor) driver;
//			 js.executeScript("window.scrollBy(0,250);");
//	         Thread.sleep(1000);
			 js.executeScript("arguments[0].click();", element);
	         Thread.sleep(1000);
	         actions.moveToElement(element).doubleClick().build().perform();
	         Thread.sleep(1000);
	         actions.keyDown(Keys.CONTROL).sendKeys("a").sendKeys("c").keyUp(Keys.CONTROL).build().perform();
	         String copiedText = (String) Toolkit.getDefaultToolkit()
	                .getSystemClipboard().getData(DataFlavor.stringFlavor);
	        // System.out.println("Copied Text: " + copiedText);
	         return copiedText;
		}
		public static void performClickOnElement(String xpath) throws InterruptedException {
			WebElement element=driver.findElement(By.xpath(xpath));
		    JavascriptExecutor js =(JavascriptExecutor)driver;
			js.executeScript("arguments[0].click();", element);
			Thread.sleep(1500);
			
		}
		
		public static void closeBrowser()
		{
			driver.close();
		}

}
