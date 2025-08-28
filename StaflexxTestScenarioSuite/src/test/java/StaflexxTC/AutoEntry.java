package StaflexxTC;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AutoEntry {
	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://data.autoentry.com/");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//input[@id=\"inputEmail\"]")).sendKeys("naved@wenodo.com");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@data-name=\"Password\"]")).sendKeys("19_July2022");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
//		Thread.sleep(1000);
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("//a[@id=\"company-selection-a\"]")).click();
//		Thread.sleep(1000);
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//div[normalize-space()=\"ADDMIND S A RESTAURANT MANAGEMENT L.L.C\"])[1]")).click();
//		Thread.sleep(1000);
//		Thread.sleep(1000);
//		Thread.sleep(1000);
//		Thread.sleep(1000);
//
//		driver.findElement(By.xpath("((//div[@class=\"card ng-star-inserted\"])[1]//div[@class=\"col-7\"])[4]")).click();
//		Thread.sleep(1000);
//		Thread.sleep(1000);
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("(//a[@class=\"btn btn-outline-primary btn-view my-2\"])[1]")).click();
		Thread.sleep(15000); 
		for(int i =1;i<=450;i++) {
			
			if(i==1) {
				Thread.sleep(1000);
				driver.findElement(By.xpath("//span[@class=\"pdf-icon\"]")).click();	
			}
			Thread.sleep(1000);

		driver.findElement(By.xpath("//span[@class=\"fa fa-chevron-right\"]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@class=\"pdf-icon\"]")).click();
		}
	}

}
