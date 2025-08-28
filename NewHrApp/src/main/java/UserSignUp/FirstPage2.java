package UserSignUp;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;


public class FirstPage2 {
	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver","C:\\\\Users\\\\Wenodo\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://testing.wenodo.com/Hr/HRIndex#!/UserJR");
		
		driver.manage().window().maximize();
		driver.findElement(By.name("FIRST_NAME")).sendKeys("Aditya");
		driver.findElement(By.name("LAST_NAME")).sendKeys("Yaduwanshi");
		driver.findElement(By.name("USER_EMAIL")).sendKeys("aditya.yaduwanshi@wenodo.com");
		
		//driver.findElement(By.className("iti__selected-flag")).click();
		//driver.findElement(By.xpath("/html/body/div[1]/div[2]/div[2]/ng-view/div/div/div[1]/form/div/div[4]/span/div/div/ul/li[102]")).click();
	/*	for(int i=4;i<=246;i++) {
			driver.findElement(By.className("iti__selected-flag")).click();
			driver.findElement(By.xpath("/html/body/div[1]/div[2]/div[2]/ng-view/div/div/div[1]/form/div/div[4]/span/div/div/ul/li["+i+"]")).click();
		
		}
	*/	
		driver.findElement(By.name("PHONE")).sendKeys("7415533061");
		driver.findElement(By.name("COMPANY_NAME")).sendKeys("NewCompany");
		
		driver.findElement(By.className("select2-chosen")).click();
		driver.findElement(By.xpath("//*[@id=\"select2-results-2\"]/li[2]")).click();	
	/*  for(int i=2;i<=4;i++) {
			driver.findElement(By.className("select2-chosen")).click();
			driver.findElement(By.xpath("//*[@id=\"select2-results-2\"]/li"+"["+i+"]"+"")).click();

			Thread.sleep(1500);
	  }	
	  */
		driver.findElement(By.name("NO_OF_SITES")).sendKeys("2");
		driver.findElement(By.name("NO_OF_USERS")).sendKeys("3");

//		Actions act = new Actions(driver);	        
//	    act.sendKeys(Keys.TAB).build().perform();	      	
//	    act.sendKeys(Keys.ENTER).build().perform();
		JavascriptExecutor js= (JavascriptExecutor)driver;
		WebElement ele = driver.findElement(By.xpath("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div/div/div[2]/div/button"));
		js.executeScript("arguments[0].click()", ele);
	      		      
	    Thread.sleep(2000);
	    driver.findElement(By.name("FIRST_NAME")).sendKeys("Aditya");
	    driver.findElement(By.name("LAST_NAME")).sendKeys("Yaduwanshi");
	  	driver.findElement(By.name("EMAIL")).sendKeys("aditya.yaduwanshi@wenodo.com");
		driver.findElement(By.name("PHONE")).sendKeys("7415533061");
		driver.findElement(By.id("PASSWORD")).sendKeys("12345@Abc");
		driver.findElement(By.id("ConfirmPassword")).sendKeys("12345@Abc");
//		act.sendKeys(Keys.TAB).build().perform();
//		act.sendKeys(Keys.ENTER).build().perform();		
		//driver.findElement(By.xpath("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div/div[2]/div[2]/div/button")).click();	
		/////WebElement ele2 = driver.findElement(By.xpath("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div/div[2]/div[2]/div/button"));
		WebElement ele2 = driver.findElement(By.xpath("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div/div[2]/div/div[2]/button"));
		//*[@id="pageWrapper"]/div[2]/div[2]/ng-view/div/div[2]/div/div[2]/button
		js.executeScript("arguments[0].click()", ele2);
	
		
			
		Thread.sleep(2000);	
		WebElement ele3=driver.findElement(By.xpath("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div[1]/div[2]/div/div[1]/div/div[1]/div[2]/a"));	
		js.executeScript("arguments[0].click()", ele3);

		Thread.sleep(2000);		  	
		driver.findElement(By.name("COMPANY_REGISTRATION_NO")).sendKeys("Aditya100");
		driver.findElement(By.name("ENTITY_NAME")).sendKeys("AdityaCompany");
		driver.findElement(By.name("ADDRESS_1")).sendKeys("11 phase 5 bhopal");
		driver.findElement(By.name("ADDRESS_2")).sendKeys("1111 phase 5 bhopal");

		driver.findElement(By.xpath("//*[@id=\"AddEntity\"]/div/div/div[2]/form/div/div[7]/ul/li/a")).click();
		driver.findElement(By.xpath("//*[@id=\"divNewNotifications\"]/li[101]")).click();
		driver.findElement(By.xpath("//*[@id=\"AddEntity\"]/div/div/div[2]/form/div/div[8]/ul")).click();
		Thread.sleep(1500);
		driver.findElement(By.xpath("//*[@id=\"divNewNotifications\"]/li[@ng-click=\"SELECTED_ENTITY_STATE_Fn(_state,EntitySiteSearch)\"][20]")).click();
		driver.findElement(By.name("CITY_NAME")).sendKeys("Bhopal");
		driver.findElement(By.name("ZIPCODE")).sendKeys("462010");
//		act.sendKeys(Keys.TAB).build().perform();
//		act.sendKeys(Keys.ENTER).build().perform();
		WebElement ele4=driver.findElement(By.xpath("//*[@id=\"AddEntity\"]/div/div/div[3]/button[2]"));
		js.executeScript("arguments[0].click()", ele4);

		
		System.out.println("testng runs..its not testng project");
		
	}
}
