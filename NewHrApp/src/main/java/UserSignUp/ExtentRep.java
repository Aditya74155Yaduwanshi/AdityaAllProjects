package UserSignUp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;

public class ExtentRep {
//	WebDriver driver= new ChromeDriver();

public static void main(String[] args) {

	ExtentHtmlReporter htmlReporter=new ExtentHtmlReporter("AdiExtentReport.html");
	ExtentReports extent=new ExtentReports();
	extent.attachReporter(htmlReporter);
	
	
	ExtentTest aditest1 = extent.createTest("starting test case");
	System.setProperty("webdriver.chrome.driver","C:\\\\Users\\\\Wenodo\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");
	WebDriver driver= new ChromeDriver();
	
	aditest1.log(Status.INFO, "launch url");
	driver.get("https://testing.wenodo.com/Hr/HRIndex#!/UserJR");
	aditest1.pass("navigated to website");
	extent.flush();							//	if not work then, use log(Status.PASS, instead of pass("na. {{same output}}.
//	EmployeeAddManually.log(Status.PASS, "redirectingToEmployeeAddManually successfully done" );
//	extent.flush();
	
	driver.findElement(By.name("FIRST_NAME")).sendKeys("Aditya");
	aditest1.pass("enter first name");

	driver.findElement(By.name("LAST_NAME")).sendKeys("Yaduwanshi");
	aditest1.pass("enter last name");

	driver.findElement(By.name("USER_EMAIL")).sendKeys("aditya.yaduwanshi@wenodo.com");
	aditest1.pass("enter user email");
	extent.flush();

	driver.findElement(By.name("PHONE")).sendKeys("7415533061");
	aditest1.pass("enter phone no.");
	
	driver.close();
	aditest1.pass("close the browser");

	aditest1.info("test case completed");

	//*********************
	//calling flush write everything to the log file.
	extent.flush();
	
	
	//everything is passed here but we have to see the 
	//how to use Extent Reports in Selenium
	//ma
	
	
	
	
	}

}
