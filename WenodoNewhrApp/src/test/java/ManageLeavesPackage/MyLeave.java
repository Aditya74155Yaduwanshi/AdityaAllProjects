package ManageLeavesPackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import EmployeeAddManuallyFeature.UtilityComponent;
import io.github.bonigarcia.wdm.WebDriverManager;

public class MyLeave extends UtilityComponent {

	public MyLeave(WebDriver driver) {
		super(driver);
	}

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://testing.wenodo.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		MyLeave mn = new MyLeave(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		driver.findElement(By.xpath("(//input[@placeholder='E-mail Address'])[1]"))
				.sendKeys("sophie@wiltonsholdings.com");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("Test123");
		Thread.sleep(500);
		driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
		mn.waitForElementToAppear(3500);
		driver.findElement(By.xpath("//*[@id=\"24\"]/div[2]/a/span")).click();
		mn.waitForElementToAppear(3000);
		mn.waitForElementToAppear(3000);// app slow
		mn.performClickOnWebelement("(//li[@ng-click=\"REDIRECTION_PAGE_Fn('HRM_My_Leaves',24)\"])");
		mn.waitForElementToAppear(2000);
		driver.findElement(By.xpath(
				"//ul[@ng-class=\"{'error':MyLeaveForm.submitted && MyLeaveForm.ABSENCE_TYPE_ID.$error.required}\"]//li/a//span"))
				.click();
		mn.waitForElementToAppear(1000);
		String AbsenceType = "Annual Leave";
		driver.findElement(By.xpath(
				"//ul[@ng-class=\"{'error':MyLeaveForm.submitted && MyLeaveForm.ABSENCE_TYPE_ID.$error.required}\"]//ul[@id='divNewNotifications']"
						+ "//li//span[@class='ng-binding'][normalize-space()='" + AbsenceType + "']"))
				.click();
		mn.waitForElementToAppear(1000);
		driver.findElement(By.xpath("//input[@name=\"MY_START_DATE\"]")).click();
		mn.waitForElementToAppear(1000);
		driver.findElement(By.xpath("(//th[@colspan='5'])[1]")).click();
		mn.waitForElementToAppear(1000);
		driver.findElement(By.xpath("(//th[@colspan='5'])[2]")).click();
		mn.waitForElementToAppear(1000);
		String startyear = "2025";
		String startmonth = "Sep";
		String startdate = "14";
		driver.findElement(By.xpath(
				"//div[@class='datepicker datepicker-dropdown dropdown-menu datepicker-orient-left datepicker-orient-bottom']"
						+ "//td[@colspan=\"7\"]//span[normalize-space()='" + startyear + "']")).click();
		mn.waitForElementToAppear(1000);
		driver.findElement(By.xpath(
				"//div[@class='datepicker datepicker-dropdown dropdown-menu datepicker-orient-left datepicker-orient-bottom']"
						+ "//td[@colspan=\"7\"]//span[normalize-space()='" + startmonth + "']")).click();
		System.out.println("before part gya");
		mn.waitForElementToAppear(1000);
		int date = Integer.parseInt(startdate);
		if (date >= 21) {
			int size = driver.findElements(By.xpath(
					"(//div[@class='datepicker datepicker-dropdown dropdown-menu datepicker-orient-left datepicker-orient-bottom']//div[@class='datepicker-days']"
							+ "//td[normalize-space()='" + startdate + "'])")).size();
			System.out.println(size);
			if (size > 1) {
				System.out.println("inside if part gya");
				driver.findElement(By.xpath(
						"(//div[@class='datepicker datepicker-dropdown dropdown-menu datepicker-orient-left datepicker-orient-bottom']//div[@class='datepicker-days']"
								+ "//td[normalize-space()='" + startdate + "'])[2]"))
						.click();
			}
			else {
				System.out.println("inside else part gya");

				driver.findElement(By.xpath(
						"(//div[@class='datepicker datepicker-dropdown dropdown-menu datepicker-orient-left datepicker-orient-bottom']//div[@class='datepicker-days']"
								+ "//td[normalize-space()='" + startdate + "'])")).click();
			}
		} else {
			System.out.println("inside else part gya");
			driver.findElement(By.xpath(
					"(//div[@class='datepicker datepicker-dropdown dropdown-menu datepicker-orient-left datepicker-orient-bottom']//div[@class='datepicker-days']"
							+ "//td[normalize-space()='" + startdate + "'])")).click();
		}
		String completeStartDate = startdate + startmonth + startyear;
		System.out.println(completeStartDate);		
		String endyear = "2025";
		String endmonth = "Sep";
		String enddate = "15";
		String completeEndDate = enddate + endmonth + endyear;
		System.out.println(completeEndDate);
		if (completeStartDate.equalsIgnoreCase(completeEndDate)) {
		}
		else {
			driver.findElement(By.xpath("//input[@name=\"MY_END_DATE\"]")).click();
			mn.waitForElementToAppear(1000);
			driver.findElement(By.xpath("(//th[@colspan='5'])[1]")).click();
			mn.waitForElementToAppear(1000);
			driver.findElement(By.xpath("(//th[@colspan='5'])[2]")).click();
			mn.waitForElementToAppear(1000);
			driver.findElement(By.xpath(
					"//div[@class='datepicker datepicker-dropdown dropdown-menu datepicker-orient-left datepicker-orient-bottom']"
							+ "//td[@colspan=\"7\"]//span[normalize-space()='"+endyear+"']")).click();
			mn.waitForElementToAppear(1000);
			driver.findElement(By.xpath(
					"//div[@class='datepicker datepicker-dropdown dropdown-menu datepicker-orient-left datepicker-orient-bottom']"
							+ "//td[@colspan=\"7\"]//span[normalize-space()='"+endmonth+"']"))
					.click();
			mn.waitForElementToAppear(1000);
			int intEndDate=Integer.parseInt(enddate);
			System.out.println(intEndDate);
			if(intEndDate>=21) {
			int size	=	driver.findElements(By.xpath("(//div[@class='datepicker datepicker-dropdown dropdown-menu datepicker-orient-left datepicker-orient-bottom']//div[@class='datepicker-days']"
							+ "//td[normalize-space()='"+intEndDate+"'])")).size();
				if(size>1) {
					driver.findElement(By.xpath("(//div[@class='datepicker datepicker-dropdown dropdown-menu datepicker-orient-left datepicker-orient-bottom']//div[@class='datepicker-days']"
							+ "//td[normalize-space()='"+intEndDate+"'])[2]")).click();
				}
			}
			else{
				driver.findElement(By.xpath("(//div[@class='datepicker datepicker-dropdown dropdown-menu datepicker-orient-left datepicker-orient-bottom']//div[@class='datepicker-days']"
					+ "//td[normalize-space()='"+intEndDate+"'])")).click();
			}
		driver.findElement(By.xpath("//input[@moment-picker='MyLeaveFormSearch.START_TIME']")).sendKeys("04:00");
		mn.waitForElementToAppear(500);
		driver.findElement(By.xpath("//input[@moment-picker=\"MyLeaveFormSearch.END_TIME\"]")).sendKeys("18:15");
		mn.waitForElementToAppear(500);
		driver.findElement(By.xpath("//input[@id='MY_LEAVE']")).sendKeys(
				"C:\\Users\\Wenodo\\eclipse-AdiWenodoWorkspace\\WenodoNewhrApp\\src\\test\\java\\ProfilePicFolder\\user image.jpg");
		mn.waitForElementToAppear(500);
		driver.findElement(By.xpath("(//textarea[@ng-model=\"MyLeaveFormSearch.REASON\"])[1]"))
				.sendKeys("mY Leave section");
		mn.waitForElementToAppear(500);

		// Ignore work pattern
		String IgnoreWorkPattern = "No"; // Yes
		if (IgnoreWorkPattern.equalsIgnoreCase("Yes")) {
			driver.findElement(By.xpath("//input[@id='Invited_My_Leave']")).click();
		}
		mn.waitForElementToAppear(500);
		js.executeScript("window.scrollBy(0,500)");
		mn.waitForElementToAppear(500);
		mn.performClickOnWebelement(
				"//button[@ng-click='HRM_INS_UPD_LEAVE_REQUESTS(2)'][normalize-space()='Submit Now']");

		mn.waitForElementToAppear(500);
		mn.waitForElementToAppear(500);

		String PromptMessage=driver.findElement(By.xpath("//div[@class='toast-message']")).getText();
		System.out.println(PromptMessage);  
		Assert.assertEquals(PromptMessage, "leave request submitted for managers approval");

	}
  }
}
