package Task.Project;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Assignment1 {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://opensource-demo.orangehrmlive.com ");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@placeholder=\"Username\"]")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name=\"password\"]")).sendKeys("admin123");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();

		//recruitment
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//a[@class=\"oxd-main-menu-item\"])[5]")).click();
		//candidate
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[@class=\"oxd-topbar-body-nav-tab --visited\"])")).click();
		//job title
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//div[@class=\"oxd-select-text--after\"])[1]")).click();
		WebElement select1=		driver.findElement(By.xpath("(//div[@class=\"oxd-select-text--after\"])[1]"));
		Select drop1= new Select(select1);
		drop1.selectByVisibleText("Sales Manager Job");		
				
				
				
				
				
				
				
				
				
		
		
		
	}
	public void setup() {
		
	}

}
