package EmployeeAddManuallyFeature;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;

public class Absences extends UtilityComponent {

	public Absences(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	JavascriptExecutor js = (JavascriptExecutor) driver;

	public void AbsencePageMandatoryField(WebDriver driver, XSSFRow row, XSSFSheet sheet, XSSFCell cell, int colNum,
			int rows, int r) throws InterruptedException {
		waitForElementToAppear(2000);
		performClickOnWebelement("//*[@id=\"left-collapseOne0\"]/div[1]/div[1]/ul/li/a");
		//// performClickOnWebelement("(//li[@class='ng-scope'])[1]");
		// String HoliEntPlan="Occasionally";
		colNum = getColumnName(row, "Holiday Entitlement Plan");
		String HoliEntPlan = iterationAAstring(row, sheet, cell, colNum, rows, r);
		//// String Enhancement=HoliEntPlan+"-Annual Leave";
		String Enhancement = HoliEntPlan;
		// performClickOnWebelement("//span[normalize-space()='"+ HoliEntPlan + "']");
		performClickOnWebelement("//span[normalize-space()='" + Enhancement + "']");

//	    
//	    //Effective date
//		///driver.findElement(By.className("dateinput")).click();
//		colNum = getColumnName(row, "Effective Date");
//		//String EffectiveDate=iterationAAstring(row, sheet, cell, colNum, rows, r);
//		long EffectiveDate=iterationAAlong(row, sheet, cell, colNum, rows, r);
//		//driver.findElement(By.className("dateinput")).sendKeys(EffectiveDate);
//		//			waitForElementToAppear(400);
//		//			driver.findElement(By.className("dateinputOpen")).click();
//					waitForElementToAppear(500);
////					driver.findElement(By.className("dateinputOpen")).clear();		
////					waitForElementToAppear(400);
//		////	driver.findElement(By.className("dateinputOpen")).sendKeys(EffectiveDate+"");
//		//	driver.findElement(By.className("dateinputOpen")).sendKeys(EffectiveDate+"");
//		

//      // Locate the input field
//      WebElement inputField = driver.findElement(By.className("dateinputOpen"));
//
//      // Use JavaScriptExecutor to send keys
//      System.out.println(EffectiveDate);
//      JavascriptExecutor js = (JavascriptExecutor) driver;
//      js.executeScript("arguments[0].value='"+EffectiveDate+"';", inputField);					

		// 02April2025
		waitForElementToAppear(1000);
		colNum = getColumnIndex(row, "Effective");
		String effectivedate = iterationAAAdate(row, sheet, cell, colNum, rows, r);
		System.out.println("Adi effective date is " + effectivedate);

//			// added in 16May2025
//			waitForElementToAppear(500);
//			 WebElement inputField = driver.findElement(By.className("dateinputOpen"));
//
//		        // Create Actions instance
//		        Actions actions = new Actions(driver);
//
//		        // Send keys using Actions
//		        actions.moveToElement(inputField)
//		               .click().build()
//		               .perform();
//		   			waitForElementToAppear(500);
//
//		        actions.moveToElement(inputField)
//	               .sendKeys(effectivedate)
//		               .build()
//		               .perform();
//			

		driver.findElement(By.className("dateinputOpen")).click();
		// performClickOnWebelement("(//input[@placeholder='Add here'])[1]");
		waitForElementToAppear(850);
		performClickOnWebelement("(//th[@colspan=\"5\"])[1]");
		waitForElementToAppear(850);
		performClickOnWebelement("(//th[@colspan=\"5\"])[2]");

		// String adidate="1/Apr/2025";
		String adidate = iterationAAAdate(row, sheet, cell, colNum, rows, r); // now its not date its string.
//		        String adidate= iterationAAstring(row, sheet, cell, colNum, rows, r);
//		        System.out.println("adidate is "+adidate);
//		        String[] parts = adidate.split("/");
//		        String day=parts[0];
//		        String month=parts[1];
//		        String year=parts[2];
//
//		        
//		        waitForElementToAppear(850);
//		        performClickOnWebelement("//td[@colspan=\"7\"]//span[normalize-space()='"+year+"']");
//		        waitForElementToAppear(850);
//		        performClickOnWebelement("//td[@colspan=\"7\"]//span[normalize-space()='"+month+"']");
//		        waitForElementToAppear(850);
//		        performClickOnWebelement("(//tbody)[3]//tr//td[@class='day' or @class='today day' or @class='highlighted day'][normalize-space()='"+day+"']");

//		        JavascriptExecutor js = (JavascriptExecutor) driver;
//		        //js.executeScript("arguments[0].value='Hello via JavaScript';", inputField);
//		        js.executeScript("arguments[0].value = arguments[1];", inputField, effectivedate);

		driver.findElement(By.className("dateinputOpen")).sendKeys(effectivedate + "");

		waitForElementToAppear(1000);
		Actions act = new Actions(driver);
		act.sendKeys(Keys.ENTER).build().perform();
	}

	public void nonMandatoryFieldsAbsencesPage(WebDriver driver, XSSFRow row, XSSFSheet sheet, XSSFCell cell,
			int colNum, int rows, int r) throws InterruptedException {
		waitForElementToAppear(1000);
//		colNum = getColumnName(row, "Accrued");
//		long Accrued=iterationAAlong(row, sheet, cell, colNum, rows, r);
//		driver.findElement(By.xpath("(//input[@name='ACCRUED_0'])")).sendKeys(Accrued+"");
		colNum = getColumnName(row, "Adjustment");
		long Adjustment = iterationAAlong(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("(//input[@name='ADJUSTMENT_0'])")).sendKeys(Adjustment + "");
		colNum = getColumnName(row, "Taken");
		long Taken = iterationAAlong(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("(//input[@name='TAKEN_0'])")).sendKeys(Taken + "");

//		colNum = getColumnName(row, "Available Till Date");
//		long AvailableTillDate=iterationAAlong(row, sheet, cell, colNum, rows, r);
//		driver.findElement(By.xpath("(//input[@name='AVAILABLE_TILL_DATE_0'])")).sendKeys(AvailableTillDate+"");
//		colNum = getColumnName(row, "Booked");
//		long Booked=iterationAAlong(row, sheet, cell, colNum, rows, r);
//		driver.findElement(By.xpath("(//input[@name='BOOKED_0'])")).sendKeys(Booked+"");
//	    colNum = getColumnName(row, "Remaining Annual Balance");
//		long RemainingAnnualBalance=iterationAAlong(row, sheet, cell, colNum, rows, r);
//		driver.findElement(By.xpath("(//input[@name='REMAINING_ANNUAL_BALANCE_0'])")).sendKeys(RemainingAnnualBalance+"");

		waitForElementToAppear(500);
		colNum = getColumnName(row, "Total Days Worked");
		long TotalDaysWorked = iterationAAlong(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("(//input[@name='TOTAL_DAYS_WORKED_0'])")).sendKeys(TotalDaysWorked + "");
		colNum = getColumnName(row, "Avg. Hours Worked");
		long AvgHoursWorked = iterationAAlong(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("(//input[@name='AVG_HOURS_WORKED_0'])")).sendKeys(AvgHoursWorked + "");
		colNum = getColumnName(row, "Avg. Pay");
		long AvgPay = iterationAAlong(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("(//input[@name='AVG_PAY_0'])")).sendKeys(AvgPay + "");

		// save

		waitForElementToAppear(500);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,250)");

		waitForElementToAppear(750);
		/// waitForElementToAppear(1000);
		performClickOnWebelement("//button[normalize-space()='Save & Continue']");

	}
}
