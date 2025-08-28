package CustomerOnboardingFeature;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

import EmployeeAddManuallyFeature.UtilityComponent;

public class Onboarding {

	public static void main(String[] args) throws IOException, InterruptedException {

		WebDriver driver = new EdgeDriver();
//		System.setProperty("webdriver.chrome.driver","C:\\\\Users\\\\Wenodo\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");
//		WebDriver driver= new ChromeDriver();
		driver.get(
				"https://testing.wenodo.com/Hr/HRIndex#!/Basic_Details?ID=3161&PASSKEY=1B537B0A7F89FDF108E4C94E555A985EBBB61A3C1E38C5F8F2C4B57FF43706EC");
		driver.manage().window().maximize();

//		    driver.findElement(By.name("FIRST_NAME")).sendKeys("Aditya");
//		    driver.findElement(By.name("LAST_NAME")).sendKeys("Yaduwanshi");
//		  	driver.findElement(By.name("EMAIL")).sendKeys("aditya.yaduwanshi@wenodo.com");
//			driver.findElement(By.name("PHONE")).sendKeys("7415533061");

		Thread.sleep(1000);
		driver.findElement(By.id("PASSWORD")).clear();
		driver.findElement(By.id("ConfirmPassword")).clear();

		driver.findElement(By.id("PASSWORD")).sendKeys("12345@Abc");
		driver.findElement(By.id("ConfirmPassword")).sendKeys("12345@Abc");
		Thread.sleep(500);
		// driver.findElement(By.xpath("//button[normalize-space()='Next']")).click();
		Actions act = new Actions(driver);
		act.sendKeys(Keys.TAB).build().perform();
		act.sendKeys(Keys.ENTER).build().perform();

		Thread.sleep(1500);
		driver.findElement(By.xpath("//a[normalize-space()='Add New Legal Entity']")).click();
		Thread.sleep(1000);
		driver.findElement(By.name("COMPANY_REGISTRATION_NO")).sendKeys("Aditya100");
		driver.findElement(By.name("ENTITY_NAME")).sendKeys("AdityaCompany");
		// driver.findElement(By.xpath("ADDRESS_1")).sendKeys("11 phase 5 bhopal");
		// driver.findElement(By.name("ADDRESS_2")).sendKeys("1111 phase 5 bhopal");
		driver.findElement(By.xpath("//*[@id=\"AddEntity\"]/div/div/div[2]/form/div/div[5]/input"))
				.sendKeys("11 phase 5 bhopal");
		// driver.findElement(By.name("")).sendKeys("1111 phase 5 bhopal");
		act.sendKeys(Keys.TAB).build().perform();
		act.sendKeys("1111 phase 5 bhopal").build().perform();

		driver.findElement(By.xpath(
				"//ul[@ng-class=\"{'error':entityform.submitted && entityform.COUNTRY.$error.required}\"]//span[@id='select_label']"))
				.click();

		String Country = "India";
		Thread.sleep(750);
		driver.findElement(By.xpath("(//*[@id=\"divNewNotifications\"]/li[1]/input)[3]")).sendKeys(Country);

		Thread.sleep(750);
		for (int i = 3; i <= 6; i++) {
			Thread.sleep(500);
			String CountryVerifyied = driver.findElement(By.xpath("(//*[@id='divNewNotifications']/li[" + i + "])[2]"))
					.getText();
			if (Country.equalsIgnoreCase(CountryVerifyied)) {
				Thread.sleep(500);
				driver.findElement(By.xpath("(//*[@id='divNewNotifications']/li[" + i + "])[2]")).click();
			}
		}

		Thread.sleep(500);
		driver.findElement(By.xpath("(//*[@id=\"select_label\"])[4]")).click();
		Thread.sleep(500);
		driver.findElement(By.xpath("(//*[@id=\"divNewNotifications\"]/li[22])[2]")).click();
		Thread.sleep(500);
		driver.findElement(By.xpath("//*[@id=\"AddEntity\"]/div/div/div[2]/form/div/div[9]/input")).sendKeys("Bhopal");
		driver.findElement(By.xpath("//*[@id=\"AddEntity\"]/div/div/div[2]/form/div/div[10]/input")).sendKeys("462010");
		driver.findElement(By.xpath("(//button[normalize-space()='Save'])[3]")).click();

		Thread.sleep(1000);

	}
}
