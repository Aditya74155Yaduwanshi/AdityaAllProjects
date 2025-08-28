package EmployeeAddManuallyFeature;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class LandingPage extends UtilityComponent {
	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	JavascriptExecutor js = (JavascriptExecutor) driver;
	public void launchTheApplication(WebDriver driver) {
		driver.get("https://testing.wenodo.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		String pageTitle = driver.getTitle();
		System.out.println(" The Title of the page is " + pageTitle);
		// WebElement logo=driver.findElement(By.xpath(""));
		// System.out.println("Display status of logo "+logo.isDisplayed());
		// or boolean logoStatus=driver.findElement(By.xpath("")).isDisplayed();
		// sysou("Display status: "+logoStatus);
	}

	public void loginApplication(WebDriver driver) throws InterruptedException {
//		driver.findElement(By.xpath("/html/body/div/div/div/div[2]/div[3]/div/login/div[2]/input"))
//		.sendKeys("aditya@momo.com");//robert@anderson.com  //aditya@momo.com
		driver.findElement(By.xpath("(//input[@placeholder='E-mail Address'])[1]"))
				.sendKeys("sophie@wiltonsholdings.com");// robert@anderson.com //sophie@wiltonsholdings.com
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("Test123"); // Demo@123//demo123
		waitForElementToAppear(500);
		driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
		waitForElementToAppear(3500);
	}

	public void selectEntity(WebDriver driver) throws InterruptedException {
		driver.findElement(By.xpath("//*[@id=\"24\"]/div[2]/a/span")).click();
		String Entity = "Franco's"; // Momo Indore
		driver.findElement(By.xpath("(//i[@class='fa-light fa-chevron-down float-end mt-1 ms-3 ng-scope'])[1]"))
				.click();
		waitForElementToAppear(800);
		driver.findElement(By.xpath("(//input[@placeholder='Search for entity'])[1]")).sendKeys(Entity);
		waitForElementToAppear(1800);

		///// driver.findElement(By.xpath("//div[@class=\"row\"]//span[normalize-space()='"
		///// +Entity+ "']")).click();
		driver.findElement(By.xpath("//i[@class=\"me-3 fa-light fa-circle text-grey\"]")).click();

		waitForElementToAppear(800);
		driver.findElement(By.xpath("(//i[@class='fas fa-times'])[1]")).click();
		waitForElementToAppear(1800);

		// div[@class="row"]//span[normalize-space()='Momo Indore']
		// if i want to switch to a different entity that is fetch from an excel.
		// then either i have to use this or else we have to create a reusable method.
	}

	public void redirectingToEmployeeAddManually(WebDriver driver) throws InterruptedException {
		// when use select entity then comment next 2 lines because we already in human
		// resource
		driver.findElement(By.xpath("//*[@id=\"24\"]/div[2]/a/span")).click();
		waitForElementToAppear(3000);
		waitForElementToAppear(2000);// performance issue 26March2025

		// driver.findElement(By.xpath("//*[@id=\"cssmenu\"]/ul/li[2]/a")).click();
		// nav[@id="cssmenu"]//a[text()='Manage Employees']
		driver.findElement(By.xpath("//nav[@id=\"cssmenu\"]//a[text()='Manage Employees']")).click();
		WebElement adi = driver.findElement(By.xpath("//nav[@id=\"cssmenu\"]//a[text()='Manage Employees']"));
		performClickOnWebelement("//nav[@id=\"cssmenu\"]//a[text()='Manage Employees']");
		waitForElementToAppear(500);
		performClickOnWebelement("//li[@ng-click=\"REDIRECTION_PAGE_Fn('Employee_List',24)\"]");
		waitForElementToAppear(2500);// performance issue 26March2025
		waitForElementToAppear(500);
		driver.findElement(By.xpath("//button[@class=\"btn btn-light ipad_add_button\"]")).click();
		waitForElementToAppear(500);
		// waitForElementToAppear(2500);//performance issue 26March2025
		driver.findElement(By.xpath("(//a[normalize-space()='Add Manually'])[1]")).click();
	}

}
