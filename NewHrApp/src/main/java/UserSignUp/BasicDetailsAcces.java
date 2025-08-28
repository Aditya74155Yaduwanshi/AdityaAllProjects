package UserSignUp;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class BasicDetailsAcces {
	public static void main(String[] args) throws InterruptedException {
		
	//	WebDriver driver =new EdgeDriver();
		System.setProperty("webdriver.chrome.driver","C:\\\\Users\\\\Wenodo\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://testing.wenodo.com/Hr/HRIndex#!/Basic_Details?ID=2056");
		
		driver.manage().window().maximize();
		driver.findElement(By.id("PASSWORD")).sendKeys("Demo@123");
		driver.findElement(By.id("ConfirmPassword")).sendKeys("Demo@123");
		Thread.sleep(2000);
		 Actions act = new Actions(driver);	        
	      act.sendKeys(Keys.TAB).build().perform();	      	
	      act.sendKeys(Keys.ENTER).build().perform();
	    
//	      Thread.sleep(3000);
//		driver.findElement(By.xpath("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div[1]/div[2]/div[2]/div/a[2]")).click();
}
}