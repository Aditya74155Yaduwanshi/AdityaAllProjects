package Scenario1;

import java.time.Duration;
import java.time.LocalDate;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CheckingWage extends ReusableMethodsStaflexx {

	public CheckingWage(WebDriver driver) {
		super(driver);
	}

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://testing.wenodo.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();		
		CheckingWage mn=new CheckingWage(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions action=new Actions(driver);
		driver.findElement(By.xpath("(//input[@placeholder='E-mail Address'])[1]"))
		.sendKeys("sophie@wiltonsholdings.com");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("Test123");
		Thread.sleep(500);
		driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
		mn.waitForElementToAppear(3500);
		driver.findElement(By.xpath("//*[@id=\"24\"]/div[2]/a/span")).click();
		Thread.sleep(700);
		mn.performClickOnWebelement("//nav[@id=\"cssmenu\"]//a[text()='Manage Employees']");
		mn.waitForElementToAppear(3000);
		mn.performClickOnWebelement("//li[@ng-click=\"REDIRECTION_PAGE_Fn('Employee_List',24)\"]");
		waitForElementToAppear(2000);
		//waitForElementToAppear(2000); if issues occurs then only.
		String Employee="Alexander Annan";
		driver.findElement(By.xpath("//input[@placeholder=\"Search by Name, Known As, Email ID or Emp ID\"]")).sendKeys(Employee);
		Thread.sleep(1000);
		action.sendKeys(Keys.ENTER).build().perform();
		mn.waitForElementToAppear(3000);
		mn.performClickOnWebelement("(//tr[@ng-repeat=\"_employee in EMPLOYEE_LIST\"])[1]//td[@ng-class=\"{'bg-light-primary':_employee.IS_SELECTED}\"]//div[@class=\"dropstart\"]");
		mn.waitForElementToAppear(1000);
		mn.performClickOnWebelement("(//li[@ng-hide=\"_employee.EMPLOYEE_STATUS_ID==1 && _employee.TIME_SHEETS\"])[1]//a");
		Thread.sleep(1800);
		driver.findElement(By.xpath("//a[@class=\"nav-link nav-border tab-info\"][normalize-space()=\"Wages\"]")).click();
		mn.waitForElementToAppear(2000);
		mn.performClickOnWebelement("(//button[@ng-click=\"HRM_EDIT_DETAILS()\"])[1]");
		mn.waitForElementToAppear(1000);
		String RateValue="15";
		driver.findElement(By.xpath("//input[@name=\"HOURLY_RATE0\"]")).clear();Thread.sleep(350);
		driver.findElement(By.xpath("//input[@name=\"HOURLY_RATE0\"]")).sendKeys(RateValue);
		Thread.sleep(500);
		String Pension="3";
		driver.findElement(By.xpath("//input[@ng-model=\"WagesSearch.PENSIONS\"]")).clear();Thread.sleep(350);
		driver.findElement(By.xpath("//input[@ng-model=\"WagesSearch.PENSIONS\"]")).sendKeys(Pension);
		Thread.sleep(500);
		String EmployersNI="20";
		driver.findElement(By.xpath("//input[@ng-model=\"WagesSearch.EMPLOYER_NI_PRCNT\"]")).clear();Thread.sleep(350);
		driver.findElement(By.xpath("//input[@ng-model=\"WagesSearch.EMPLOYER_NI_PRCNT\"]")).sendKeys(EmployersNI);
		Thread.sleep(500);
		String HolidayAccural="12.07";
		driver.findElement(By.xpath("//input[@ng-model=\"WagesSearch.HOLIDAY_ACCRUEL_PRCNT\"]")).clear();Thread.sleep(350);
		driver.findElement(By.xpath("//input[@ng-model=\"WagesSearch.HOLIDAY_ACCRUEL_PRCNT\"]")).sendKeys(HolidayAccural);
//		String pension=driver.findElement(By.xpath("//input[@ng-model=\"WagesSearch.PENSIONS\"]")).getText();
//		System.out.println("Adi--->> "+pension);"Adi--->> "
		Thread.sleep(800);
		mn.performClickOnWebelement("//button[@ng-click=\"HRM_INS_UPD_EMPLOYEE_WAGES()\"]");
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("//input[@name=\"EFFECTIVE_DATE\"]")).clear();
		Thread.sleep(100);
//		WebElement date=driver.findElement(By.xpath("//input[@name=\"EFFECTIVE_DATE\"]"));
//		driver.findElement(By.xpath("//input[@name=\"EFFECTIVE_DATE\"]")).sendKeys("07/06/2025");
//		action.click(date);
//		Thread.sleep(1000);
//		action.doubleClick(date);
//		Thread.sleep(1000);
//		action.sendKeys(date, "08/06/2025").click().build().perform();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("//input[@name=\"EFFECTIVE_DATE\"]")).sendKeys("09/06/2025");
//		Thread.sleep(1000);
//        js.executeScript("arguments[0].value='10/06/2025';", date);
		
		//action.sendKeys(Keys.ENTER).build().perform();

//        LocalDate currentDate = LocalDate.now();
//        System.out.println("Current Date: " + currentDate);
// 
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@name=\"EFFECTIVE_DATE\"]")).click();
		mn.performClickOnWebelement("//th[@class='datepicker-switch' and @colspan='5']");
		waitForElementToAppear(1000);
		mn.performClickOnWebelement("(//th[@class='datepicker-switch' and @colspan='5'])[2]");
		waitForElementToAppear(1000);
		String year="2025";
		mn.waitForElementToAppear(1000);
		mn.performClickOnWebelement("//td[@colspan=\"7\"]//span[normalize-space()='"+year+"']");
		String month="Jul";
		mn.waitForElementToAppear(1000);
		mn.performClickOnWebelement("//td[@colspan=\"7\"]//span[normalize-space()='"+month+"']");
		waitForElementToAppear(1000);
		String datee ="4";// ==1	!=01.		
		mn.performClickOnWebelement("//td[@class='day'][normalize-space()='"+datee+"'] | //td[@class='highlighted day'][normalize-space()='"+datee+"'] | //td[@class='today active day'][normalize-space()='"+datee+"']");		
		waitForElementToAppear(1000);
		action.sendKeys(Keys.ENTER).build().perform();
		driver.findElement(By.xpath("//textarea[@name=\"EFFECTIVE_COMMENTS\"]")).sendKeys("checking the flow of wages");
        Thread.sleep(1000);
		mn.performClickOnWebelement("//button[@ng-click=\"HRM_CLICK_EFFICTIVE_DATE(EmploymentInfo)\"]");
		
		mn.waitForElementToAppear(2000);
		driver.findElement(By.xpath("//li[@ng-click=\"REDIRECTION_PAGE_Fn('HRM_Schedule',24)\"]")).click();
		mn.waitForElementToAppear(2500);
		driver.findElement(By.xpath("//input[@ng-model=\"SEARCH_EMPLOYEE\"]")).sendKeys(Employee);
		mn.waitForElementToAppear(1000);
		action.sendKeys(Keys.ENTER).build().perform();
		mn.waitForElementToAppear(3000);
		driver.findElement(By.xpath("(//div[@class=\"row w-100 flex-nowrap d-flex g-0 SECONDARYGROUPBY_0\"])[1]//div[@class=\"col-xxl-auto col-xl-auto col-md-auto heading-rota text-nowrap\"]//a")).click();
		mn.waitForElementToAppear(1000);

		
		mn.waitForElementToAppear(1000);
		driver.findElement(By.xpath("//input[@placeholder='Select Date']")).clear();
		mn.waitForElementToAppear(1000);
		driver.findElement(By.xpath("//input[@placeholder='Select Date']")).sendKeys("Jul 23, 2025");//("Jun 23, 2025");
		action.sendKeys(Keys.ENTER).build().perform();
		mn.waitForElementToAppear(1000);
		
			String Template = "AdiTestingTem";//"Office 2";
			mn.waitForElementToAppear(1000);
			mn.performClickOnWebelement(
					"(//a[contains(@ng-class,\"{'disabled':VIEW_MODE}\")])[4]//span[@class=\"select-label\"][@id=\"select_label\"]");
			mn.waitForElementToAppear(1000);
			mn.performClickOnWebelement("//li[contains(@class,'dropdown w-100 show')]//ul[@id='divNewNotifications']//li//span[normalize-space()='"+ Template + "']");

		Thread.sleep(500);
		driver.findElement(By.xpath(
				"//textarea[contains(@class,'mb-0 scrollbar-wrapper ng-pristine ng-untouched ng-valid ng-empty ng-valid-maxlength')]"))
				.sendKeys("testing purpose");
		Thread.sleep(1000);
		mn.performClickOnWebelement("//div[@class=\"col-xxl-auto col-md-auto col-xl-auto\"]//div[@ng-show=\"SHOW_REFRESH_WAGE\"]");
		Thread.sleep(2000);
		String totalCosts=driver.findElement(By.xpath("//div[@class=\"col-xxl col-md col-xl ipad_column_auto\"]")).getText();
		System.out.println(totalCosts);
		Thread.sleep(1000);
		WebElement adi = driver.findElement(By.xpath("//button[contains(@class,'btn btn-primary my-2 ng-binding')][normalize-space()='Save']"));
		action.click(adi).build().perform();
		
		
		
		//waitForElementToAppear(3000);

		
	}

}
