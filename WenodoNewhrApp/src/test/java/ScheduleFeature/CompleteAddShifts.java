package ScheduleFeature;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import EmployeeAddManuallyFeature.UtilityComponent;
import io.github.bonigarcia.wdm.WebDriverManager;

public class CompleteAddShifts extends UtilityComponent {

	public CompleteAddShifts(WebDriver driver) {
		super(driver);
	}

	public static void main(String[] args) throws InterruptedException, IOException {
		String excelfilename = "ExcelCompleteShift";
		String excelFilePath = "C:\\Users\\Wenodo\\Downloads\\" + excelfilename + ".xlsx";
		FileInputStream inputstream = new FileInputStream(excelFilePath);
		XSSFWorkbook workbook = new XSSFWorkbook(inputstream);
		XSSFSheet sheet = workbook.getSheet("Sheet1");
		int rows = sheet.getLastRowNum();
		System.out.println(rows);
		XSSFRow row = sheet.getRow(0);// this will help you to do the execution.
		XSSFCell cell = null;
		int colNum = -1;
		for (int r = 5; r < 6; r++) {
		WebDriverManager.chromedriver().setup();
//	    ChromeOptions options = new ChromeOptions();
//      options.addArguments("--headless"); // Run in headless mode
//      // options.addArguments("--disable-gpu"); // Recommended for Windows
//		WebDriver driver = new ChromeDriver(options);
		WebDriver driver = new ChromeDriver();
		driver.get("https://testing.wenodo.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		CompleteAddShifts mn = new CompleteAddShifts(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		driver.findElement(By.xpath("(//input[@placeholder='E-mail Address'])[1]"))
				.sendKeys("sophie@wiltonsholdings.com");// robert@anderson.com //aditya@momo.com //akash@jiji9.com
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("Test123");
		Thread.sleep(500);
		driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
		mn.waitForElementToAppear(3500);
		driver.findElement(By.xpath("//*[@id=\"24\"]/div[2]/a/span")).click();
		mn.waitForElementToAppear(3000);
		mn.waitForElementToAppear(3000); // app slow
		driver.findElement(By.xpath("//li[@ng-click=\"REDIRECTION_PAGE_Fn('HRM_Schedule',24)\"]")).click();
		mn.waitForElementToAppear(3000);
		Actions actions = new Actions(driver);
		mn.performClickOnWebelement("//button[@data-toggle='dropdown']//i[@class='fa-solid fa-ellipsis-vertical']");
		mn.waitForElementToAppear(1200);
		WebElement adi2 = driver
				.findElement(By.xpath("//li[@ng-click=\"ADD_SHIFT_POPUP_Fn(1)\"]//a[normalize-space()='Add Shifts']"));
		actions.click(adi2).build().perform();
		mn.waitForElementToAppear(1000);
		driver.findElement(By.xpath("//input[@placeholder='Select Date']")).clear();
		mn.waitForElementToAppear(1000);
		colNum = getColumnName(row, "StartDateExcel");
		String StartDateExcel=iterationAAstring(row, sheet, cell, colNum, rows, r);
		System.out.println(StartDateExcel);
		driver.findElement(By.xpath("//input[@placeholder='Select Date']")).sendKeys(StartDateExcel);//("Jun 23, 2025");
		actions.sendKeys(Keys.ENTER).build().perform();
		mn.waitForElementToAppear(1000);
		mn.performClickOnWebelement(
				"(//ul[@ng-class=\"{'error':AddShiftForm.submitted && ANY_SELECTED_EMPLOYEE}\"]//a)[1]");
		colNum = getColumnName(row, "Employee");
		String Employee=iterationAAstring(row, sheet, cell, colNum, rows, r);
		System.out.println(Employee);
		String EmployeeName = Employee;//"Alexander Annan";
		mn.waitForElementToAppear(1000);
		driver.findElement(By.xpath("(//*[@id=\"divNewNotifications\"]/li[1]/input)[1]")).sendKeys(EmployeeName);
		mn.waitForElementToAppear(1000);
		mn.performClickOnWebelement("//li[contains(@class,'dropdown w-100 show')]//ul[@id='divNewNotifications']"
				+ "//li//div//span[normalize-space()='" + EmployeeName + "']");
		colNum = getColumnName(row, "Department");
		String Department1=iterationAAstring(row, sheet, cell, colNum, rows, r);
		System.out.println(Department1);
		String Department =Department1 ;//"Management";
		mn.waitForElementToAppear(1000);
		mn.performClickOnWebelement(
				"//ul[@ng-class=\"{'error':AddShiftForm.submitted && AddShiftForm.DEPARTMENT_ID.$error.required}\"]//span[@id='select_label']");
		mn.waitForElementToAppear(1000);
		mn.performClickOnWebelement(
				"//li[@class='dropdown w-100 show']//ul[@id='divNewNotifications']//li//span[normalize-space()='"+ Department + "']");
		colNum = getColumnName(row, "Position");
		String Position1=iterationAAstring(row, sheet, cell, colNum, rows, r);
		System.out.println(Position1);
		String Position = Position1;
		mn.waitForElementToAppear(1000);
		mn.performClickOnWebelement(
				"//ul[contains(@ng-class,\"{'error':AddShiftForm.submitted && AddShiftForm.POSITION_ID.$error.required}\")]//span[@id='select_label']");
		mn.waitForElementToAppear(1000);
		mn.performClickOnWebelement(
				"//li[@class='dropdown w-100 show']//ul[@id='divNewNotifications']//li//span[normalize-space()='"
						+ Position + "']");
		colNum = getColumnName(row, "Section");
		String Section1=iterationAAstring(row, sheet, cell, colNum, rows, r);
		System.out.println(Section1);
		String Section = Section1;
		mn.waitForElementToAppear(1000);
		mn.performClickOnWebelement(
				"//ul[contains(@ng-class,\"{'error':AddShiftForm.submitted && AddShiftForm.SECTION_ID.$error.required}\")]//span[@id='select_label']");
		mn.waitForElementToAppear(1000);
		mn.performClickOnWebelement(
				"//li[@class='dropdown w-100 show']//ul[@id='divNewNotifications']//li//span[normalize-space()='"
						+ Section + "']");

		//if (false) {
		if(r/2==0)	{  // just for random time, template one test.
		
			colNum = getColumnName(row, "Shift Template");
			String ShiftTemplate=iterationAAstring(row, sheet, cell, colNum, rows, r);
			System.out.println(ShiftTemplate);
			String Template = ShiftTemplate;//"Office 2";
			mn.waitForElementToAppear(1000);
			mn.performClickOnWebelement(
					"(//a[contains(@ng-class,\"{'disabled':VIEW_MODE}\")])[4]//span[@class=\"select-label\"][@id=\"select_label\"]");
			mn.waitForElementToAppear(1000);
			mn.performClickOnWebelement(
					"//li[contains(@class,'dropdown w-100 show')]//ul[@id='divNewNotifications']//li//span[normalize-space()='"
							+ Template + "']");

		}

		else {

			mn.waitForElementToAppear(1000);
			WebElement element9 = driver.findElement(By.xpath("//input[@name='SCHEDULED_START']"));
			// Thread.sleep(3000);
			Thread.sleep(1600);
			actions.moveToElement(element9).click().build().perform();	
			mn.performClickOnWebelement("//input[@name='SCHEDULED_START']");
			colNum = getColumnName(row, "StartTimeString");
			String StartTimeString=iterationAAstring(row, sheet, cell, colNum, rows, r);
			System.out.println(StartTimeString);
			String startTimeforMethod = StartTimeString;//"14:45";// 12:45
			startTimeCompleteFlow(startTimeforMethod, driver);
			mn.waitForElementToAppear(1000);
			WebElement element10 = driver.findElement(By.xpath("//input[@name='SCHEDULED_END']"));
			Thread.sleep(1600);
			actions.moveToElement(element10).click().build().perform(); 
			mn.performClickOnWebelement("//input[@name='SCHEDULED_END']");
			colNum = getColumnName(row, "EndTimeString");
			String EndTimeString=iterationAAstring(row, sheet, cell, colNum, rows, r);
			System.out.println(EndTimeString);
			String endTimeforMethod = EndTimeString;
			startTimeCompleteFlow(endTimeforMethod, driver);
			// shift count by default 1.
			mn.waitForElementToAppear(1000);
			driver.findElement(By.xpath("(//input[@name=\"SHIFT_COUNT\"])[2]")).clear();
			mn.waitForElementToAppear(1000);
			colNum = getColumnName(row, "Shift Count");
			long ShiftCount=iterationAAlong(row, sheet, cell, colNum, rows, r);
			System.out.println(ShiftCount);
			driver.findElement(By.xpath("(//input[@name=\"SHIFT_COUNT\"])[2]")).sendKeys(ShiftCount+"");//("2");
			mn.waitForElementToAppear(1000);
			colNum = getColumnName(row, "Paid break");
			long Paidbreak=iterationAAlong(row, sheet, cell, colNum, rows, r);
			System.out.println(Paidbreak);
			driver.findElement(By.xpath("//input[@ng-model=\"AddShiftSearch.SCHEDULED_PAID_BREAK\"]")).sendKeys(Paidbreak+"");
			mn.waitForElementToAppear(1000);
			colNum = getColumnName(row, "Unpaid break");
			long UnPaidbreak=iterationAAlong(row, sheet, cell, colNum, rows, r);
			System.out.println(UnPaidbreak);
			driver.findElement(By.xpath("//input[@ng-model=\"AddShiftSearch.SCHEDULED_UNPAID_BREAK\"]")).sendKeys(UnPaidbreak+"");
				/*	}
					// Special wage
					if (true)// true or false
					{		*/		
			colNum = getColumnName(row, "Special wage");
			String Specialwage=iterationAAstring(row, sheet, cell, colNum, rows, r);
			System.out.println(Specialwage);
			if(Specialwage.equalsIgnoreCase("yes")) {
			
				mn.waitForElementToAppear(1000);
			mn.performClickOnWebelement("//span[@name='SPECIAL_WAGE']");

			mn.waitForElementToAppear(750);
			mn.performClickOnWebelement(
					"//ul[@ng-class=\"{'error':AddShiftForm.submitted && AddShiftForm.WAGE_TYPE_ID.$error.required && AddShiftSearch.IS_SPECIAL_WAGE==true}\"]//span[@id='select_label']//span");
			mn.waitForElementToAppear(750);
			colNum = getColumnName(row, "Wage Type");
			String WageType1=iterationAAstring(row, sheet, cell, colNum, rows, r);
			System.out.println(WageType1);
			String WageType = WageType1;//"HOURLY";
			mn.performClickOnWebelement(
					"//li[@class='dropdown w-100 show']//ul[@id='divNewNotifications']//li[normalize-space()='"
							+ WageType + "']");
			mn.waitForElementToAppear(1000);
			colNum = getColumnName(row, "Value");
			long Value=iterationAAlong(row, sheet, cell, colNum, rows, r);
			System.out.println(Value);
			driver.findElement(By.xpath("//div[@class=\"col-xxl-12 col-xl-12 col-md-12\"]//input[@name=\"WAGE\"]"))
					.sendKeys(Value+"");
			}			
		}
		System.out.println("done");
		Thread.sleep(500);
		colNum = getColumnName(row, "Comments");
		String Comments=iterationAAstring(row, sheet, cell, colNum, rows, r);
		System.out.println(Comments);
		driver.findElement(By.xpath(
				"//textarea[contains(@class,'mb-0 scrollbar-wrapper ng-pristine ng-untouched ng-valid ng-empty ng-valid-maxlength')]"))
				.sendKeys(Comments);//("testing Add Shift");
		Thread.sleep(1000);
		WebElement adi = driver.findElement(
				By.xpath("//button[contains(@class,'btn btn-primary my-2 ng-binding')][normalize-space()='Save']"));
		actions.click(adi).build().perform();
				mn.waitForElementToAppear(500);
				mn.waitForElementToAppear(500);		
				String PromptMessage=driver.findElement(By.xpath("//div[@class='toast-message']")).getText();
				System.out.println(PromptMessage);  
				Assert.assertEquals(PromptMessage, "Record saved successfully");
		
		}
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	public static void startTimeCompleteFlow(String startTime, WebDriver driver) throws InterruptedException {

		String values = null;
		// String startTime="6:00";

		String[] startTimeArray = startTime.split(":");
		String startTime1st = startTimeArray[0];
		String startTime2nd = startTimeArray[1];

		// System.out.println(startTime1st );
		// System.out.println(startTime2nd );

		int startTime1stint = Integer.parseInt(startTime1st);
		int startTime2ndint = Integer.parseInt(startTime2nd);

		HashMap<Integer, String> adi = new HashMap();
		adi.put(00, "-90 & 40");
		adi.put(01, "-30 & 40");
		adi.put(02, "30 & 40");
		adi.put(03, "100 & 40");
		adi.put(04, "-90 & 65");
		adi.put(05, "-30 & 65");
		adi.put(06, "30 & 65");
		adi.put(07, "100 & 65");
		adi.put(8, "-90 & 95");
		adi.put(9, "-30 & 95");
		adi.put(10, "30 & 95");
		adi.put(11, "100 & 95");
		adi.put(12, "-90 & 120");
		adi.put(13, "-30 & 120");
		adi.put(14, "30 & 120");
		adi.put(15, "100 & 120");
		adi.put(16, "-90 & 145");
		adi.put(17, "-30 & 145");
		adi.put(18, "30 & 145");
		adi.put(19, "100 & 145");
		adi.put(20, "-90 & 175");
		adi.put(21, "-30 & 175");
		adi.put(22, "30 & 175");
		adi.put(23, "100 & 175");

		if (adi.containsKey(startTime1stint)) {
			// System.out.println(adi.get(startTime1stint));
			values = adi.get(startTime1stint);
		}

		String[] a = values.split("&");
		String a0 = a[0].trim();
		String a1 = a[1].trim();

		int startTime1x = Integer.parseInt(a0);
		int startTime1y = Integer.parseInt(a1);
		;

//	int startTime1x = 570;
//	int startTime1y = 300;
		Actions actions = new Actions(driver);
		Thread.sleep(1000);
		actions.moveByOffset(startTime1x, startTime1y).click().build().perform();
//		TO GET BACK TO ORIGINAL POSITION OF OFFSET....just do opposite sign.		
		Thread.sleep(1000);
		actions.moveByOffset(-startTime1x, -startTime1y).build().perform();
//	

		HashMap<Integer, String> adi2 = new HashMap();
		adi2.put(00, "-90 & 40");
		adi2.put(05, "-30 & 40");
		adi2.put(10, "30 & 40");
		adi2.put(15, "100 & 40");
		adi2.put(20, "-90 & 65");
		adi2.put(25, "-30 & 65");
		adi2.put(30, "30 & 65");
		adi2.put(35, "100 & 65");
		adi2.put(40, "-90 & 95");
		adi2.put(45, "-30 & 95");
		adi2.put(50, "30 & 95");
		adi2.put(55, "100 & 95");

		if (adi2.containsKey(startTime2ndint)) {
			// System.out.println(adi2.get(startTime2ndint));
			values = adi2.get(startTime2ndint);
		}

		String[] b = values.split("&");
		String b0 = b[0].trim();
		String b1 = b[1].trim();

		int startTime2x = Integer.parseInt(b0);
		int startTime2y = Integer.parseInt(b1);

//		int startTime2x = 500;
//		int startTime2y = 355;

		Thread.sleep(1000);
		actions.moveByOffset(startTime2x, startTime2y).click().build().perform();
//		TO GET BACK TO ORIGINAL POSITION OF OFFSET....just do opposite sign.		
		Thread.sleep(1000);
		actions.moveByOffset(-startTime2x, -startTime2y).build().perform();
	}

//public static void startTimeCompleteFlow(String startTime, WebDriver driver) throws InterruptedException {
//	
//	  
//	String values = null;
//	//String startTime="6:00";
//	
//	String[] startTimeArray =startTime.split(":");
//	String startTime1st=startTimeArray[0];
//	String startTime2nd=startTimeArray[1];
//	
//	//System.out.println(startTime1st );
//	//System.out.println(startTime2nd );
//
//	
//	int startTime1stint= Integer.parseInt(startTime1st);
//	int startTime2ndint= Integer.parseInt(startTime2nd);
//	
//	HashMap<Integer, String> adi=new HashMap();
//	adi.put(00, "380 & 300");
//	adi.put(01, "440 & 300");
//	adi.put(02, "500 & 300");
//	adi.put(03, "570 & 300");
//	adi.put(04, "380 & 325");
//	adi.put(05, "440 & 325");
//	adi.put(06, "500 & 325");
//	adi.put(07, "570 & 325");
//	adi.put(8 , "380 & 355");
//	adi.put( 9, "440 & 355");
//	adi.put(10, "500 & 355");
//	adi.put(11, "570 & 355");
//	adi.put(12, "380 & 380");
//	adi.put(13, "440 & 380");
//	adi.put(14, "500 & 380");
//	adi.put(15, "570 & 380");
//	adi.put(16, "380 & 405");
//	adi.put(17, "440 & 405");
//	adi.put(18, "500 & 405");
//	adi.put(19, "570 & 405");
//	adi.put(20, "380 & 435");
//	adi.put(21, "440 & 435");
//	adi.put(22, "500 & 435");
//	adi.put(23, "570 & 435");
//
//	
//	if (adi.containsKey(startTime1stint)) {
//		//System.out.println(adi.get(startTime1stint));
//		values=adi.get(startTime1stint);
//	}
//	
//	String[] a=values.split("&");
//	String a0=a[0].trim();
//	String a1=a[1].trim();
//
//	int startTime1x = Integer.parseInt(a0);
//	int startTime1y = Integer.parseInt(a1);;
//    
//
//    
//    
//    
//    
//    
////	int startTime1x = 570;
////	int startTime1y = 300;
//	Actions actions =new Actions(driver);
//		Thread.sleep(1000);
//		actions.moveByOffset(startTime1x, startTime1y).click().build().perform();
////		TO GET BACK TO ORIGINAL POSITION OF OFFSET....just do opposite sign.		
//		Thread.sleep(1000);
//		actions.moveByOffset(-startTime1x, -startTime1y).build().perform();	
////	
//		
//		
//		
//		
//		
//		HashMap<Integer, String> adi2=new HashMap();
//		adi2.put(00, "380 & 300");
//		adi2.put(05, "440 & 300");
//		adi2.put(10, "500 & 300");
//		adi2.put(15, "570 & 300");
//		adi2.put(20, "380 & 325");
//		adi2.put(25, "440 & 325");
//		adi2.put(30, "500 & 325");
//		adi2.put(35, "570 & 325");
//		adi2.put(40, "380 & 355");
//		adi2.put(45, "440 & 355");
//		adi2.put(50, "500 & 355");
//		adi2.put(55, "570 & 355");
//		
//		
//		if (adi2.containsKey(startTime2ndint)) {
//			//System.out.println(adi2.get(startTime2ndint));
//			values=adi2.get(startTime2ndint);
//		}
//		
//		String[] b=values.split("&");
//		String b0=b[0].trim();  
//		String b1=b[1].trim();
//
//		int startTime2x = Integer.parseInt(b0);
//		int startTime2y = Integer.parseInt(b1);
//
//
//		
////		int startTime2x = 500;
////		int startTime2y = 355;
//		
//		Thread.sleep(1000);
//		actions.moveByOffset(startTime2x, startTime2y).click().build().perform();
////		TO GET BACK TO ORIGINAL POSITION OF OFFSET....just do opposite sign.		
//		Thread.sleep(1000);
//		actions.moveByOffset(-startTime2x, -startTime2y).build().perform();	
//}

	public static void endTimeCompleteFlow(String startTime, WebDriver driver) throws InterruptedException {

		String values = null;
		// String startTime="6:00";

		String[] startTimeArray = startTime.split(":");
		String startTime1st = startTimeArray[0];
		String startTime2nd = startTimeArray[1];

		// System.out.println(startTime1st );
		// System.out.println(startTime2nd );

		int startTime1stint = Integer.parseInt(startTime1st);
		int startTime2ndint = Integer.parseInt(startTime2nd);

		HashMap<Integer, String> adi = new HashMap();
		adi.put(00, "660 & 300");
		adi.put(01, "720 & 300");
		adi.put(02, "780 & 300");
		adi.put(03, "850 & 300");
		adi.put(04, "660 & 325");
		adi.put(05, "720 & 325");
		adi.put(06, "780 & 325");
		adi.put(07, "850 & 325");
		adi.put(8, "660 & 355");
		adi.put(9, "720 & 355");
		adi.put(10, "780 & 355");
		adi.put(11, "850 & 355");
		adi.put(12, "660 & 380");
		adi.put(13, "720 & 380");
		adi.put(14, "780 & 380");
		adi.put(15, "850 & 380");
		adi.put(16, "660 & 405");
		adi.put(17, "720 & 405");
		adi.put(18, "780 & 405");
		adi.put(19, "850 & 405");
		adi.put(20, "660 & 435");
		adi.put(21, "720 & 435");
		adi.put(22, "780 & 435");
		adi.put(23, "850 & 435");

		if (adi.containsKey(startTime1stint)) {
			// System.out.println(adi.get(startTime1stint));
			values = adi.get(startTime1stint);
		}

		String[] a = values.split("&");
		String a0 = a[0].trim();
		String a1 = a[1].trim();

		int startTime1x = Integer.parseInt(a0);
		int startTime1y = Integer.parseInt(a1);
		;

//	int startTime1x = 570;
//	int startTime1y = 300;
		Actions actions = new Actions(driver);
		Thread.sleep(1000);
		actions.moveByOffset(startTime1x, startTime1y).click().build().perform();
//		TO GET BACK TO ORIGINAL POSITION OF OFFSET....just do opposite sign.		
		Thread.sleep(1000);
		actions.moveByOffset(-startTime1x, -startTime1y).build().perform();
//	

		HashMap<Integer, String> adi2 = new HashMap();
		adi2.put(00, "660 & 300");
		adi2.put(05, "720 & 300");
		adi2.put(10, "780 & 300");
		adi2.put(15, "850 & 300");
		adi2.put(20, "660 & 325");
		adi2.put(25, "720 & 325");
		adi2.put(30, "780 & 325");
		adi2.put(35, "850 & 325");
		adi2.put(40, "660 & 355");
		adi2.put(45, "720 & 355");
		adi2.put(50, "780 & 355");
		adi2.put(55, "850 & 355");

		if (adi2.containsKey(startTime2ndint)) {
			// System.out.println(adi2.get(startTime2ndint));
			values = adi2.get(startTime2ndint);
		}

		String[] b = values.split("&");
		String b0 = b[0].trim();
		String b1 = b[1].trim();

		int startTime2x = Integer.parseInt(b0);
		int startTime2y = Integer.parseInt(b1);

//		int startTime2x = 500;
//		int startTime2y = 355;

		Thread.sleep(1000);
		actions.moveByOffset(startTime2x, startTime2y).click().build().perform();
//		TO GET BACK TO ORIGINAL POSITION OF OFFSET....just do opposite sign.		
		Thread.sleep(1000);
		actions.moveByOffset(-startTime2x, -startTime2y).build().perform();
	}

}
