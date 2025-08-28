package UserSignUpFeature;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;

import EmployeeAddManuallyFeature.PrimaryDetails;
import EmployeeAddManuallyFeature.UtilityComponent;
import io.github.bonigarcia.wdm.WebDriverManager;

public class SignUp extends UtilityComponent  {
	public SignUp(WebDriver driver) {
		super(driver);
	}

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = null;
		UtilityComponent u=new UtilityComponent(driver);		
		//		WebDriver driver =new EdgeDriver();
		WebDriverManager.chromedriver().setup();
		driver= new ChromeDriver();
		driver.get("https://testing.wenodo.com/Hr/HRIndex#!/UserJR");			
		driver.manage().window().maximize();
		driver.findElement(By.name("FIRST_NAME")).sendKeys("Aditya");
		driver.findElement(By.name("LAST_NAME")).sendKeys("Yaduwanshi");
		driver.findElement(By.name("USER_EMAIL")).sendKeys("aditya.yaduwanshiAAAAA@wenodo.com");
		driver.findElement(By.name("PHONE_TEXT")).sendKeys("7415533061");
		driver.findElement(By.name("COMPANY_NAME")).sendKeys("NewCompany");	
		driver.findElement(By.className("select2-chosen")).click();
		driver.findElement(By.xpath("//*[@id=\"select2-results-2\"]/li[3]")).click();	
		driver.findElement(By.name("NO_OF_SITES")).sendKeys("2");
		driver.findElement(By.name("NO_OF_USERS")).sendKeys("3");
		Actions act = new Actions(driver);	        
		act.sendKeys(Keys.TAB).build().perform();	      	
		act.sendKeys(Keys.ENTER).build().perform();
	}
}
