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
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import EmployeeAddManuallyFeature.UtilityComponent;
import io.github.bonigarcia.wdm.WebDriverManager;

public class CompleteAddShiftTemplates extends UtilityComponent {

	public CompleteAddShiftTemplates(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) throws InterruptedException, IOException {
		String excelfilename = "ExcelShiftTemplate";
		String excelFilePath = "C:\\Users\\Wenodo\\Downloads\\" + excelfilename + ".xlsx";
		FileInputStream inputstream = new FileInputStream(excelFilePath);
		XSSFWorkbook workbook = new XSSFWorkbook(inputstream);
		XSSFSheet sheet = workbook.getSheet("Sheet1");
		int rows = sheet.getLastRowNum();
		System.out.println(rows);		
		XSSFRow row = sheet.getRow(0);
		XSSFCell cell = null;
		int colNum = -1;
		for (int r = 5; r < 6; r++) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://testing.wenodo.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		CompleteAddShiftTemplates mn = new CompleteAddShiftTemplates(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		driver.findElement(By.xpath("(//input[@placeholder='E-mail Address'])[1]"))
				.sendKeys("sophie@wiltonsholdings.com");// robert@anderson.com //aditya@momo.com //akash@jiji9.com
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("Test123");
		Thread.sleep(500);
		driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
		mn.waitForElementToAppear(3500);
		driver.findElement(By.xpath("//*[@id=\"24\"]/div[2]/a/span")).click();
		mn.waitForElementToAppear(3000);
		mn.waitForElementToAppear(3000);// app slow
		driver.findElement(By.xpath("//li[@ng-click=\"REDIRECTION_PAGE_Fn('HRM_Schedule',24)\"]")).click();
		mn.performClickOnWebelement("//button[normalize-space()='Add Shift Templates']");
		mn.waitForElementToAppear(1000);
		colNum = getColumnName(row, "Shift Name");
		String ShiftName=iterationAAstring(row, sheet, cell, colNum, rows, r);
		System.out.println(ShiftName);
		driver.findElement(By.xpath("//input[@name=\"SHIFT_NAME\"]")).sendKeys(ShiftName);//("27 June 2025");
		Actions actions = new Actions(driver);
		mn.waitForElementToAppear(1000);
		mn.waitForElementToAppear(1000);
		mn.performClickOnWebelement("//input[@name=\"START_TIME\"]");
		colNum = getColumnName(row, "StartTimeString");
		String StartTimeString=iterationAAstring(row, sheet, cell, colNum, rows, r);
		System.out.println(StartTimeString);
		String startTimeforMethod =StartTimeString ;//"12:45";
		startTimeCompleteFlow(startTimeforMethod, driver);
		mn.waitForElementToAppear(1000);
		mn.performClickOnWebelement("//input[@name=\"END_TIME\"]");
		colNum = getColumnName(row, "EndTimeString");
		String EndTimeString=iterationAAstring(row, sheet, cell, colNum, rows, r);
		System.out.println(EndTimeString);
		String endTimeforMethod = EndTimeString;
		endTimeCompleteFlow(endTimeforMethod, driver);
		mn.waitForElementToAppear(1000);
		colNum = getColumnName(row, "Shift Count");
		long ShiftCount=iterationAAlong(row, sheet, cell, colNum, rows, r);
		System.out.println(ShiftCount);
		driver.findElement(By.xpath("//input[@name=\"SHIFT_COUNT\"]")).sendKeys(ShiftCount+"");//("2");
		mn.waitForElementToAppear(1000);
		colNum = getColumnName(row, "Paid break");
		long Paidbreak=iterationAAlong(row, sheet, cell, colNum, rows, r);
		System.out.println(Paidbreak);
		driver.findElement(By.xpath("//input[@ng-model=\"ShiftEmpSearch.SCHEDULED_PAID_BREAK\"]")).sendKeys(Paidbreak+"");
		mn.waitForElementToAppear(1000);
		colNum = getColumnName(row, "Unpaid break");
		long UnPaidbreak=iterationAAlong(row, sheet, cell, colNum, rows, r);
		System.out.println(UnPaidbreak);
		driver.findElement(By.xpath("//input[@ng-model=\"ShiftEmpSearch.SCHEDULED_UNPAID_BREAK\"]")).sendKeys(UnPaidbreak+"");
		mn.waitForElementToAppear(1000);
		colNum = getColumnName(row, "Note");
		String Note=iterationAAstring(row, sheet, cell, colNum, rows, r);
		System.out.println(Note);
		driver.findElement(By.xpath("(//div[@class=\"col-xxl-12 col-xl-12 col-md-12\"])//textarea[@name=\"NOTE\"]"))
				.sendKeys(Note);
		// Special wage
		//if (true)// true or false
		colNum = getColumnName(row, "Special wage");
		String Specialwage=iterationAAstring(row, sheet, cell, colNum, rows, r);
		System.out.println(Specialwage);
		if (Specialwage.equalsIgnoreCase("Yes"))// true or false

		{
			mn.waitForElementToAppear(1000);
			mn.performClickOnWebelement(
					"//div[@class=\"col-xxl-4 col-xl-4 col-md-4\"]//div[@class=\"checkbox_container mb-2\"]//input[@name=\"SPECIAL_WAGE\"]");
			mn.waitForElementToAppear(750);
			mn.performClickOnWebelement(
					"//ul[@ng-class=\"{'error':SHIFT_FORM.submitted && SHIFT_FORM.WAGE_TYPE_ID.$error.required && ShiftEmpSearch.IS_SPECIAL_WAGE==true}\"]//span[@id='select_label']");
			mn.waitForElementToAppear(750);
			colNum = getColumnName(row, "Wage Type");
			String WageType1=iterationAAstring(row, sheet, cell, colNum, rows, r);
			System.out.println(WageType1);
			String WageType =WageType1 ;//"HOURLY";
			mn.performClickOnWebelement(
					"//li[@class='dropdown w-100 show']//ul[@id='divNewNotifications']//li[normalize-space()='"
							+ WageType + "']");
			mn.waitForElementToAppear(1000);
			colNum = getColumnName(row, "Value");
			long Value=iterationAAlong(row, sheet, cell, colNum, rows, r);
			System.out.println(Value);
			driver.findElement(By.xpath("//input[@ng-model=\"ShiftEmpSearch.WAGE\"]")).sendKeys(Value+"");
		}
		mn.waitForElementToAppear(1000);
		mn.performClickOnWebelement("//input[@ng-click=\"HRM_INS_UPD_SHIFT_MASTER(1)\"]");
		mn.waitForElementToAppear(500);
		mn.waitForElementToAppear(500);		
		String PromptMessage=driver.findElement(By.xpath("//div[@class='toast-message']")).getText();
		System.out.println(PromptMessage);  
		Assert.assertEquals(PromptMessage, "Shift template save successfully");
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
		adi.put(00, "265 & 250");
		adi.put(01, "325 & 250");
		adi.put(02, "385 & 250");
		adi.put(03, "445 & 250");
		adi.put(04, "265 & 275");
		adi.put(05, "325 & 275");
		adi.put(06, "385 & 275");
		adi.put(07, "445 & 275");
		adi.put(8, "265 & 300");
		adi.put(9, "325 & 300");
		adi.put(10, "385 & 300");
		adi.put(11, "445 & 300");
		adi.put(12, "265 & 325");
		adi.put(13, "325 & 325");
		adi.put(14, "385 & 325");
		adi.put(15, "445 & 325");
		adi.put(16, "265 & 350");
		adi.put(17, "325 & 350");
		adi.put(18, "385 & 350");
		adi.put(19, "445 & 350");
		adi.put(20, "265 & 375");
		adi.put(21, "325 & 375");
		adi.put(22, "385 & 375");
		adi.put(23, "445 & 375");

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
		adi2.put(00, "265 & 250");
		adi2.put(05, "325 & 250");
		adi2.put(10, "385 & 250");
		adi2.put(15, "445 & 250");
		adi2.put(20, "265 & 275");
		adi2.put(25, "325 & 275");
		adi2.put(30, "385 & 275");
		adi2.put(35, "445 & 275");
		adi2.put(40, "265 & 300");
		adi2.put(45, "325 & 300");
		adi2.put(50, "385 & 300");
		adi2.put(55, "445 & 300");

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
		adi.put(00, "525 & 250");
		adi.put(01, "585 & 250");
		adi.put(02, "645 & 250");
		adi.put(03, "705 & 250");
		adi.put(04, "525 & 275");
		adi.put(05, "585 & 275");
		adi.put(06, "645 & 275");
		adi.put(07, "705 & 275");
		adi.put(8, "525 & 300");
		adi.put(9, "585 & 300");
		adi.put(10, "645 & 300");
		adi.put(11, "705 & 300");
		adi.put(12, "525 & 325");
		adi.put(13, "585 & 325");
		adi.put(14, "645 & 325");
		adi.put(15, "705 & 325");
		adi.put(16, "525 & 350");
		adi.put(17, "585 & 350");
		adi.put(18, "645 & 350");
		adi.put(19, "705 & 350");
		adi.put(20, "525 & 375");
		adi.put(21, "585 & 375");
		adi.put(22, "645 & 375");
		adi.put(23, "705 & 375");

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
		adi2.put(00, "525 & 250");
		adi2.put(05, "585 & 250");
		adi2.put(10, "645 & 250");
		adi2.put(15, "705 & 250");
		adi2.put(20, "525 & 275");
		adi2.put(25, "585 & 275");
		adi2.put(30, "645 & 275");
		adi2.put(35, "705 & 275");
		adi2.put(40, "525 & 300");
		adi2.put(45, "585 & 300");
		adi2.put(50, "645 & 300");
		adi2.put(55, "705 & 300");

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