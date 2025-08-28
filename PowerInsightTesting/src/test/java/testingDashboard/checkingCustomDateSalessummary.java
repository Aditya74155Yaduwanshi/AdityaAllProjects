package testingDashboard;

import java.io.FileNotFoundException;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class checkingCustomDateSalessummary {
public static void main(String[] args) throws InterruptedException, FileNotFoundException {
		 
		
//		PrintStream fileOut = new PrintStream(new FileOutputStream("test-output/report1.txt"));
//	    System.setOut(fileOut);
		
        System.setProperty("webdriver.chrome.driver",
				"C:\\\\Users\\\\Wenodo\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");	WebDriver driver=new ChromeDriver();
	driver.get("https://testing.wenodo.com");//https://testing.wenodo.com  //https://testing.wenodo.com
	//driver.manage().window().maximize();
	
//	Thread.sleep(1000);
//
//	Dimension originalSize = driver.manage().window().getSize();
	driver.manage().window().maximize();
//	System.out.println(originalSize);

	

	
	driver.findElement(By.xpath("(//input[@placeholder='E-mail Address'])[1]"))
	.sendKeys("dashboard@stvibes.com");//dashboard@BVCGroup.com  //dashboard@farmgirl.com //dashboard@stvibes.com
	driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("demo123"); //Demo@123//demo123
	Thread.sleep(45000);
	
	
	driver.findElement(By.xpath("//div[@id='reportrange']")).click(); //Demo@123//demo123
	Thread.sleep(20000);

	 WebElement inputBox = driver.findElement(By.xpath("//div[@id='reportrange']"));

     JavascriptExecutor js = (JavascriptExecutor) driver;
     js.executeScript("arguments[0].value='31/03/2025 - 06/04/2025';", inputBox);
 
	
     
     
//	for(int i=1;i<60;i++) {
//		
//		
//		
//		if(i !=3 && i != 5 && i!=10) {
//		System.out.println(i);
//		}
//		
		
		
	}
     
     
}

}