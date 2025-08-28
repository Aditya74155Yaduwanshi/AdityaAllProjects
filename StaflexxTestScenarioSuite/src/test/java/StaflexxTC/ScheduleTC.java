package StaflexxTC;

import java.awt.HeadlessException;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
@Listeners(GroupedHtmlReportListener.class)


public class ScheduleTC extends ReusableMethods {
	
	
	//@Test
	public void TC001() throws InterruptedException {
	setup();
	login();
	staflexx();
	//Assert.assertTrue(false);
	performClickOnWebelement("//nav[@id=\"cssmenu\"]//a[text()='Manage Employees']");
	waitForElementToAppear(3000);
	performClickOnWebelement("//li[@ng-click=\"REDIRECTION_PAGE_Fn('Employee_List',24)\"]");
	waitForElementToAppear(2000);
	String Employee="Aaron Cooper";
	driver.findElement(By.xpath("//input[@placeholder=\"Search by Name, Known As, Email ID or Emp ID\"]")).sendKeys(Employee);
	Thread.sleep(1000);
	action.sendKeys(Keys.ENTER).build().perform();
	waitForElementToAppear(3000);
	performClickOnWebelement("(//tr[@ng-repeat=\"_employee in EMPLOYEE_LIST\"])[1]//td[@ng-class=\"{'bg-light-primary':_employee.IS_SELECTED}\"]//div[@class=\"dropstart\"]");
	performClickOnWebelement("(//li[@ng-hide=\"_employee.EMPLOYEE_STATUS_ID==1 && _employee.TIME_SHEETS\"])[1]//a");
	performClickOnWebelement("//a[@class=\"nav-link nav-border tab-info\"][normalize-space()=\"Employment Info\"]");
	performClickOnWebelement("(//button[@ng-click=\"HRM_EDIT_DETAILS()\"])[1]");
	String includeInSchedule=driver.findElement(By.xpath("(//button[@id=\"searchableEmployeeTypeButton\"])[2]")).getText();
	System.out.println(includeInSchedule);
	Thread.sleep(2000);
	performClickOnWebelement("//li[@ng-click=\"REDIRECTION_PAGE_Fn('HRM_Schedule',24)\"]");
	driver.findElement(By.xpath("//input[@ng-model=\"SEARCH_EMPLOYEE\"]")).sendKeys(Employee);
	action.sendKeys(Keys.ENTER).build().perform();
	Thread.sleep(3000);
	if(includeInSchedule.trim().equalsIgnoreCase("Yes")) {
	String EmpNameFromSchedule=driver.findElement(By.xpath("(((//div[@class=\"row w-100 flex-nowrap d-flex g-0 SECONDARYGROUPBY_0\"])[1]//div)[1]//label//span)[1]")).getText();
	Assert.assertEquals(EmpNameFromSchedule, Employee);
	System.out.println("the employee named "+Employee+" is displaying in schedule AS EXPECTED");
	}
	else {
		System.out.println("the employee Include in Schedule is NO ,so we cannot test this scenario");
		Assert.assertTrue(false);
	   }
      }
	
	
	//@Test
	public void TC002() throws InterruptedException {
	setup();
	login();
	staflexx();
	//Assert.assertTrue(false);
	performClickOnWebelement("//nav[@id=\"cssmenu\"]//a[text()='Manage Employees']");
	waitForElementToAppear(3000);
	performClickOnWebelement("//li[@ng-click=\"REDIRECTION_PAGE_Fn('Employee_List',24)\"]");
	waitForElementToAppear(2000);
	String Employee="Abhishek M Thakur"; 
	driver.findElement(By.xpath("//input[@placeholder=\"Search by Name, Known As, Email ID or Emp ID\"]")).sendKeys(Employee);
	Thread.sleep(1000);
	action.sendKeys(Keys.ENTER).build().perform();
	waitForElementToAppear(3000);
	performClickOnWebelement("(//tr[@ng-repeat=\"_employee in EMPLOYEE_LIST\"])[1]//td[@ng-class=\"{'bg-light-primary':_employee.IS_SELECTED}\"]//div[@class=\"dropstart\"]");
	performClickOnWebelement("(//li[@ng-hide=\"_employee.EMPLOYEE_STATUS_ID==1 && _employee.TIME_SHEETS\"])[1]//a");
	performClickOnWebelement("//a[@class=\"nav-link nav-border tab-info\"][normalize-space()=\"Employment Info\"]");
	performClickOnWebelement("(//button[@ng-click=\"HRM_EDIT_DETAILS()\"])[1]");
	String includeInSchedule=driver.findElement(By.xpath("(//button[@id=\"searchableEmployeeTypeButton\"])[2]")).getText();
	System.out.println(includeInSchedule);
	Thread.sleep(2000);
	performClickOnWebelement("//li[@ng-click=\"REDIRECTION_PAGE_Fn('HRM_Schedule',24)\"]");
	driver.findElement(By.xpath("//input[@ng-model=\"SEARCH_EMPLOYEE\"]")).sendKeys(Employee);
	action.sendKeys(Keys.ENTER).build().perform();
	Thread.sleep(3000);
	if(includeInSchedule.trim().equalsIgnoreCase("No")) {
		
		try {
			String EmpNameFromSchedule=driver.findElement(By.xpath("(((//div[@class=\"row w-100 flex-nowrap d-flex g-0 SECONDARYGROUPBY_0\"])[1]//div)[1]//label//span)[1]")).getText();			
			}
			catch (Exception e) {
			System.out.println("the employee named "+Employee+" is NOT displaying in schedule AS EXPECTED");

			}	
	}
	else {
		System.out.println("the employee Include in Schedule is Yes ,so we cannot test this scenario");
		Assert.assertTrue(false);
			   }
      }
	

	//@Test
	public void TC003() throws InterruptedException {
		setup();
		login();
		staflexx();
		waitForElementToAppear(3000); // app slow
		driver.findElement(By.xpath("//li[@ng-click=\"REDIRECTION_PAGE_Fn('HRM_Schedule',24)\"]")).click();
		waitForElementToAppear(3000);
		String Employee="Aaron Cooper";
	 	driver.findElement(By.xpath("//input[@ng-model=\"SEARCH_EMPLOYEE\"]")).sendKeys(Employee);
		Thread.sleep(1000);
		action.sendKeys(Keys.ENTER).build().perform();
		Thread.sleep(2500);	
		WebElement clickEmployeeSchedulePlusIcon = driver.findElement(By.xpath("(//div[@class=\"row w-100 flex-nowrap d-flex g-0 SECONDARYGROUPBY_0\"])[1]//div[@class=\"col-xxl-auto col-xl-auto col-md-auto heading-rota text-nowrap\"]//a"));
	    js.executeScript("arguments[0].click();", clickEmployeeSchedulePlusIcon);
		Thread.sleep(2000);			
		waitForElementToAppear(1000);
		WebElement element9 = driver.findElement(By.xpath("//input[@name='SCHEDULED_START']"));
		Thread.sleep(1600);
		action.moveToElement(element9).click().build().perform();	
		performClickOnWebelement("//input[@name='SCHEDULED_START']");
		String startTimeforMethod = "14:45";// 12:45
		int startTimeInMinute=convertStringToMinute(startTimeforMethod);
		startTimeCompleteFlow(startTimeforMethod, driver);
		waitForElementToAppear(1000);
		WebElement element10 = driver.findElement(By.xpath("//input[@name='SCHEDULED_END']"));
		Thread.sleep(1600);
		action.moveToElement(element10).click().build().perform(); 
		performClickOnWebelement("//input[@name='SCHEDULED_END']");
		String endTimeforMethod = "18:45";
		int endTimeInMinute=convertStringToMinute(endTimeforMethod);
		startTimeCompleteFlow(endTimeforMethod, driver);
		waitForElementToAppear(1000);	
		long Paidbreak=20;
		driver.findElement(By.xpath("//input[@ng-model=\"AddShiftSearch.SCHEDULED_PAID_BREAK\"]")).sendKeys(Paidbreak+"");
		waitForElementToAppear(1000);
		long UnPaidbreak=45;
		driver.findElement(By.xpath("//input[@ng-model=\"AddShiftSearch.SCHEDULED_UNPAID_BREAK\"]")).sendKeys(UnPaidbreak+"");	
		String TotalShiftLength=driver.findElement(By.xpath("(//div[@class=\"col-xxl-10 col-md-10 col-xl-10 ipad_column_auto\"]//span)[2]")).getText();
		String TotalDuration=driver.findElement(By.xpath("(//div[@class=\"col-xxl-10 col-md-10 col-xl-10 ipad_column_auto\"]//span)[5]")).getText();			
		int TotalShiftLengthFromFormula = endTimeInMinute - startTimeInMinute;
		int TotalDurationFromFormula = TotalShiftLengthFromFormula - (int) UnPaidbreak;
		String TotalShiftLengthFromFormulaInString=convertminIntoHoursAndMin(TotalShiftLengthFromFormula);
		String TotalDurationFromFormulaInString=convertminIntoHoursAndMin(TotalDurationFromFormula);
		Assert.assertEquals(TotalShiftLength.trim(), TotalShiftLengthFromFormulaInString.trim());
		System.out.println("total Shift Length value is working as expected");
		Assert.assertEquals(TotalDuration.trim(), TotalDurationFromFormulaInString.trim());
		System.out.println("total Duration value is working as expected");
	  }
	
	

	//@Test
	public void TC004() throws InterruptedException, HeadlessException, UnsupportedFlavorException, IOException {
		setup();
		login();
		staflexx();
		waitForElementToAppear(3000); // app slow
		driver.findElement(By.xpath("//li[@ng-click=\"REDIRECTION_PAGE_Fn('HRM_Schedule',24)\"]")).click();
		waitForElementToAppear(3000);
		driver.findElement(By.xpath("//input[@class=\"form-control week-picker week_range text-center\"]")).click();

		performClickOnWebelement("//input[@class=\"form-control week-picker week_range text-center\"]");
		performClickOnWebelement("(//th[@class=\"datepicker-switch\"])[1]");
		performClickOnWebelement("(//th[@class=\"datepicker-switch\"])[2]");
		String completDate="07/Jul/2025";
		String[] parts = completDate.split("/");
		String date1 = String.valueOf(Integer.parseInt(parts[0]));
		String month1 = parts[1];
		String year1 = parts[2];
		
		String year=year1;//"2025";
		performClickOnWebelement("(//td[@colspan=\"7\"])[2]//span[normalize-space()='"+year+"']");
		String month=month1;//"Jul";
		performClickOnWebelement("(//td[@colspan=\"7\"])[1]//span[normalize-space()='"+month+"']");
		String date=date1;//"8";!=08
		performClickOnWebelement("(//tbody)[1]//td[@class=\"day\"][normalize-space()='"+date+"'] | (//tbody)[1]//td[@class=\"today day\"] [normalize-space()='"+date+"']");
		String Employee="Abraham Lacoudray";
	 	driver.findElement(By.xpath("//input[@ng-model=\"SEARCH_EMPLOYEE\"]")).sendKeys(Employee);
		Thread.sleep(1000);
		action.sendKeys(Keys.ENTER).build().perform();
		Thread.sleep(2500);	
				
		
		
		String inputDate = completDate;//"25/Jul/2025";//
        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("dd/MMM/yyyy");//25/Jul/2025
        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("MMM d, yyyy");//Jul 25, 2025
        LocalDate date11 = LocalDate.parse(inputDate, inputFormatter);
        String formattedDate = date11.format(outputFormatter);
        System.out.println(formattedDate);
        
        DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("MMM d, yyyy");
        LocalDate date12 = LocalDate.parse(formattedDate, formatter1);
        DayOfWeek dayOfWeek = date12.getDayOfWeek();
        String dayAbbrev = dayOfWeek.toString().substring(0, 1).toUpperCase() +
                           dayOfWeek.toString().substring(1, 3).toLowerCase();

        System.out.println(dayAbbrev); 
		
		
		
		String day=dayAbbrev;//"Mon";
		Map<String,String> map =new HashMap();
		map.put("Mon", "0");
		map.put("Tue", "1");
		map.put("Wed", "2");
		map.put("Thu", "3");
		map.put("Fri", "4");
		map.put("Sat", "5");
		map.put("Sun", "6");
		System.out.println(map.get(day));
		String dayIn=map.get(day);
		
		driver.findElement(By.xpath("(((//div[@ng-on-drop=\"ADD_SHIFT_POPUP_Fn(3, "+dayIn+",_employeeShift, DRAGGED_SHIFT)\"])[2]//div[2])//i)[1]")).click();
		Thread.sleep(500);	
		performClickOnWebelement("//a[@ng-click=\"VIEW_ADD_SHIFT(_day"+dayIn+"_shift_item.SCHDL_SHIFT_ID,_day"+dayIn+"_shift_item)\"]");
		Thread.sleep(1000);	
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		waitForElementToAppear(1500);
		
		String ClockIn=copyTextInClipbaord("(//div[@class=\"date-column ng-scope\"])[1]");
		String ClockOut=copyTextInClipbaord("(//div[@class=\"date-column ng-scope\"])[2]");
		int ClockInTimeInMinute=convertStringToMinute(ClockIn);
		int ClockOutTimeInMinute=convertStringToMinute(ClockOut);
		int totalBreak=Integer.parseInt(driver.findElement(By.xpath("//tr[@ng-repeat=\"_break in BREAK_IN_LIST | filter:{'IS_DISCARDED':false}\"]//td[@class=\"ng-binding\"]")).getText());
		// like paid break, total break is also come in minute by default.
		
		js.executeScript("window.scrollTo(0, 0)");
		waitForElementToAppear(1000);
		int TotalApprovedShiftLengthFromFormula = ClockOutTimeInMinute - ClockInTimeInMinute;
		String TotalApprovedShiftLengthFromFormulaInString=convertminIntoHoursAndMin(TotalApprovedShiftLengthFromFormula);
		System.out.println("By our formula Approved length in string is "+TotalApprovedShiftLengthFromFormulaInString);
		String TotalApprovedShiftLength=driver.findElement(By.xpath("(//div[@class=\"col-xxl-10 col-md-10 col-xl-10 ipad_column_auto\"]//span)[3]")).getText();
		System.out.println("Total Approved Length in Schedule page is "+TotalApprovedShiftLength);
		
		waitForElementToAppear(1000);
		int paidBreak=Integer.parseInt(copyTextInClipbaord("//input[@ng-model=\"AddShiftSearch.SCHEDULED_PAID_BREAK\"]"));
		//int totalBreak=Integer.parseInt(driver.findElement(By.xpath("//tr[@ng-repeat=\"_break in BREAK_IN_LIST | filter:{'IS_DISCARDED':false}\"]//td[@class=\"ng-binding\"]")).getText());
		int TotalApprovedShiftDurationFromFormula = TotalApprovedShiftLengthFromFormula -(totalBreak -paidBreak);
		String TotalApprovedShiftDurationFromFormulaInString=convertminIntoHoursAndMin(TotalApprovedShiftDurationFromFormula);
		System.out.println("By our formula Approved Duration in string is "+TotalApprovedShiftDurationFromFormulaInString);
		String TotalApprovedDuration=driver.findElement(By.xpath("(//div[@class=\"col-xxl-10 col-md-10 col-xl-10 ipad_column_auto\"]//span)[6]")).getText();
		System.out.println("Total Approved Duration in Schedule page is "+TotalApprovedDuration); 
	
		Assert.assertEquals(TotalApprovedShiftLength.trim(), TotalApprovedShiftLengthFromFormulaInString.trim());
		System.out.println("total Approved Shift Length value is working as expected");
		Assert.assertEquals(TotalApprovedDuration.trim(), TotalApprovedShiftDurationFromFormulaInString.trim());
		System.out.println("total Approved Duration value is working as expected");
		
	}
	
	
	
	//@Test
	public void TC005() throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		js = (JavascriptExecutor) driver;
		action =new Actions(driver);
		driver.get("https://app.wenodo.com");//https://testing.wenodo.com
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();		
		driver.findElement(By.xpath("(//input[@placeholder='E-mail Address'])[1]"))
		.sendKeys("ayesha@support.com");//adam@staflexx.com not valid  Ayesha@support.com
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("Demo@321");//Test123 //Demo@321
		Thread.sleep(500);
		driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
		Thread.sleep(3500);
		staflexx();
		waitForElementToAppear(3000); // app slow
		driver.findElement(By.xpath("//li[@ng-click=\"REDIRECTION_PAGE_Fn('HRM_Schedule',24)\"]")).click();
		waitForElementToAppear(3000);
		performClickOnWebelement("(//button[@class=\"btn-vertical-ellipsis\"])[1]");
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[@class=\"btn btn-outline text-nowrap me-2\"])[1]")).click();
		Thread.sleep(5000);
		 String path = "C:\\Users\\Wenodo\\Downloads\\Schedule.pdf";
	        File file = new File(path);

	        if (file.exists()) {
	            System.out.println("PDF file exists.");
	        } else {
	            System.out.println("PDF file does NOT exist.");
	            Assert.assertTrue(false);
	        }
		
	
	}
	
	//@Test
	public void TC006() throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		js = (JavascriptExecutor) driver;
		action =new Actions(driver);
		driver.get("https://app.wenodo.com");//https://testing.wenodo.com
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();		
		driver.findElement(By.xpath("(//input[@placeholder='E-mail Address'])[1]"))
		.sendKeys("ayesha@support.com");//adam@staflexx.com not valid  Ayesha@support.com
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("Demo@321");//Test123 //Demo@321
		Thread.sleep(500);
		driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
		Thread.sleep(3500);
		staflexx();
		waitForElementToAppear(3000); // app slow
		driver.findElement(By.xpath("//li[@ng-click=\"REDIRECTION_PAGE_Fn('HRM_Schedule',24)\"]")).click();
		waitForElementToAppear(3000);
		performClickOnWebelement("(//button[@class=\"btn-vertical-ellipsis\"])[1]");
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[@class=\"btn btn-outline text-nowrap DontHideOnClick\"])[1]")).click();
		Thread.sleep(5000);
		String path = "C:\\Users\\Wenodo\\Downloads\\Schedule.xlsx";
        File file = new File(path);

        if (file.exists()) {
            System.out.println("PDF file exists.");
        } else {
            System.out.println("PDF file does NOT exist.");
            Assert.assertTrue(false);
        }
			
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	
}
