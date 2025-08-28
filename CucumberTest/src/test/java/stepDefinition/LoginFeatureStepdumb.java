package stepDefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class LoginFeatureStepdumb {
	

@Given("user navigates to the website javatpoint.com")
public void user_navigates_to_the_website_javatpoint_com() {
	System.setProperty("webdriver.chrome.driver","C:\\\\Users\\\\Wenodo\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://developer.chrome.com/docs");	
	driver.manage().window().maximize();
	driver.close();
    // Write code here that turns the phrase above into concrete actions
   // throw new io.cucumber.java.PendingException();
}
@Given("there user logs in through Login Window by using Username as {string} and Password as {string}")
public void there_user_logs_in_through_login_window_by_using_username_as_and_password_as(String string, String string2) {
/*	ChromeDriver driver=new ChromeDriver();

	driver.findElement(By.name("FIRST_NAME")).sendKeys("Aditya");
	driver.findElement(By.name("LAST_NAME")).sendKeys("Yaduwanshi");
	driver.findElement(By.name("USER_EMAIL")).sendKeys("aditya.yaduwanshi@wenodo.com");
*/
	// Write code here that turns the phrase above into concrete actions
   // throw new io.cucumber.java.PendingException();
}
@Then("login must be successful.")
public void login_must_be_successful() {
	System.setProperty("webdriver.chrome.driver","C:\\\\Users\\\\Wenodo\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://developer.chrome.com/docs");	
	driver.manage().window().maximize();
	driver.close();
    // Write code here that turns the phrase above into concrete actions
   // throw new io.cucumber.java.PendingException();
}










@Given("user navigates to the website javatpoint.comnnn")
public void user_navigates_to_the_website_javatpoint_comnnn() {
	System.setProperty("webdriver.chrome.driver","C:\\\\Users\\\\Wenodo\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://developer.chrome.com/docs/chromedriver/downloads");	
	driver.manage().window().maximize();
	driver.close();

    // Write code here that turns the phrase above into concrete actions
   // throw new io.cucumber.java.PendingException();
}

@Given("there user logs in through Login Window by using Username as {string} and Password as \"PASSWORD\"nnn")
public void there_user_logs_in_through_login_window_by_using_username_as_and_password_as_password_nnn(String string) {
	System.setProperty("webdriver.chrome.driver","C:\\\\Users\\\\Wenodo\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://www.dream.com/");	
	driver.manage().window().maximize();
	driver.close();

	// Write code here that turns the phrase above into concrete actions
   // throw new io.cucumber.java.PendingException();
}

@Then("login must be successfulnnn")
public void login_must_be_successfulnnn() {
 /*	WebDriver driver= new ChromeDriver();
	driver.get("https://testing.wo.com/Hr/HRIndex#!/UserJR");
	
	driver.manage().window().maximize();
	driver.findElement(By.name("FIRST_NAME")).sendKeys("Aditya");
	driver.findElement(By.name("LAST_NAME")).sendKeys("Yaduwanshi");
	*/
    // Write code here that turns the phrase above into concrete actions
   // throw new io.cucumber.java.PendingException();
}








@Given("user navigates to the website javatpoint.comnnn333")
public void user_navigates_to_the_website_javatpoint_comnnn333() {
	System.setProperty("webdriver.chrome.driver","C:\\\\Users\\\\Wenodo\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://developer.chrome.com");	
	driver.manage().window().maximize();
	driver.close();

    // Write code here that turns the phrase above into concrete actions
   // throw new io.cucumber.java.PendingException();
}

@Given("there user logs in through Login Window by using Username as {string} and Password as \"PASSWORD\"nnn333")
public void there_user_logs_in_through_login_window_by_using_username_as_and_password_as_password_nnn333(String string) {
    // Write code here that turns the phrase above into concrete actions
    //throw new io.cucumber.java.PendingException();
}

@Then("login must be successfulnn333")
public void login_must_be_successfulnn333() {
    // Write code here that turns the phrase above into concrete actions
   // throw new io.cucumber.java.PendingException();
}

}
