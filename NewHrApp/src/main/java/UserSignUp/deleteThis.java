package UserSignUp;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class deleteThis {
	public static void main(String[] args) throws InterruptedException {
	
//	WebDriver driver =new EdgeDriver();
//	System.setProperty("webdriver.chrome.driver","C:\\Users\\Wenodo\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
//	WebDriver driver= new ChromeDriver();
		String browserName="edge";
		WebDriver driver =null;		
		if(browserName.equalsIgnoreCase("chrome")) {
		System.setProperty("webdriver.chrome.driver","C:\\\\Users\\\\Wenodo\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");
			driver=new ChromeDriver();
		}
		else if(browserName.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
			}
		
	driver.get("https://testing.wenodo.com/Hr/HRIndex#!/UserJR");	
	driver.manage().window().maximize();
	 
	
	
	//	for(int i=4;i<=246;i++) {
//		driver.findElement(By.className("iti__selected-flag")).click();
//		driver.findElement(By.xpath("/html/body/div[1]/div[2]/div[2]/ng-view/div/div/div[1]/form/div/div[4]/span/div/div/ul/li["+i+"]")).click();
//	
//	}		
	}	
}

//246 from 4.

//JavascriptExecutor js= (JavascriptExecutor)driver;  using selector hub abs path
//WebElement ele =driver.findElement(By.xpath("/html[1]/body[1]/div[1]/div[2]/div[2]/ng-view[1]/div[1]/div[1]/div[2]/div[1]/button[1]"));
//js.executeScript("arguments[0].click()", ele);


//JavascriptExecutor js= (JavascriptExecutor)driver;  using selector hub js path
//js.executeScript("document.querySelector(\".btn.btn-primary\").click()");

