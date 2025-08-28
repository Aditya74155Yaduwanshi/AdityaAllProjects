package EmployeeAddManuallyFeature;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;

public class Wages extends UtilityComponent {

	public Wages(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	JavascriptExecutor js = (JavascriptExecutor) driver;

	public void wagesMandatoryFields(WebDriver driver, XSSFRow row, XSSFSheet sheet, XSSFCell cell, int colNum,
			int rows, int r) throws InterruptedException {
		Thread.sleep(2000);
		// Pay type
		performClickOnWebelement("(//span[@id='select_label'])[1]");
		waitForElementToAppear(750);
		// 1-Salaried 2-Hourly rate,3-Shift rate,4-Daily rate.
		//// performClickOnWebelement("//li[@class='ng-scope'][3]");
		// String PayType="Shift Rate";
		colNum = getColumnName(row, "Pay Type");
		String PayType = iterationAAstring(row, sheet, cell, colNum, rows, r);
		performClickOnWebelement("//span[normalize-space()='" + PayType + "']");

		// pay schedule
		performClickOnWebelement("(//span[@id='select_label'])[2]");
		//// performClickOnWebelement("//span[normalize-space()='Aditya Yaduwanshi']");
		// String PaySchedule="Erina khan";
		colNum = getColumnName(row, "Pay Schedule");
		String PaySchedule = iterationAAstring(row, sheet, cell, colNum, rows, r);
		performClickOnWebelement("//span[normalize-space()='" + PaySchedule + "']");

		// Hourly rate
		colNum = getColumnName(row, "Hourly Rate");
		/// String HourlyRate=iterationAAstring(row, sheet, cell, colNum, rows, r);
		long HourlyRate = iterationAAlong(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("//input[@name='HOURLY_RATE0']")).sendKeys(HourlyRate + "");

		waitForElementToAppear(1000);
		colNum = getColumnName(row, "Tronc Rate");
		/// String TroncRate=iterationAAstring(row, sheet, cell, colNum, rows, r);
		long TroncRate = iterationAAlong(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("(//input[@name='TRONC_RATE0'])")).sendKeys(TroncRate + "");

		// NI Category
		WebElement NIdropdown = driver.findElement(By.xpath("(//span[contains(text(),'Choose')])[1]"));
		Actions act = new Actions(driver);
		act.click(NIdropdown).build().perform();
		//// driver.findElement(By.xpath("(//li[@class='ng-scope'])[20]")).click();
		// String NI="K-Employees who work in investment zones and are ove";
		colNum = getColumnName(row, "NI Category");
		String NI = iterationAAstring(row, sheet, cell, colNum, rows, r);
//		waitForElementToAppear(350);
		performClickOnWebelement("//span[normalize-space()='" + NI + "']");

		waitForElementToAppear(500);
		performClickOnWebelement("//input[@name='PAID_BANK_HOLIDAY']");
		waitForElementToAppear(500);

	}

	public void nonMandatoryFieldWages(WebDriver driver, XSSFRow row, XSSFSheet sheet, XSSFCell cell, int colNum,
			int rows, int r) throws InterruptedException {
		/*
		 * give in above // waitForElementToAppear(1000); // colNum = getColumnName(row,
		 * "Tronc Rate"); // ///String TroncRate=iterationAAstring(row, sheet, cell,
		 * colNum, rows, r); // long TroncRate=iterationAAlong(row, sheet, cell, colNum,
		 * rows, r); //
		 * driver.findElement(By.xpath("(//input[@name='TRONC_RATE0'])")).sendKeys(
		 * TroncRate+"");
		 */

		// NO NEED BY DEFAULT FILL
//		colNum = getColumnName(row, "Pensions (Employer Contribution)");
//		long PensionEmployer=iterationAAlong(row, sheet, cell, colNum, rows, r);
//		driver.findElement(By.xpath("(//input[@ng-model='WagesSearch.PENSIONS'])")).sendKeys(PensionEmployer+"");
//		colNum = getColumnName(row, "Employers NI %");
//		long EmployerNI=iterationAAlong(row, sheet, cell, colNum, rows, r);
//		driver.findElement(By.xpath("(//input[@ng-model='WagesSearch.EMPLOYER_NI_PRCNT'])")).sendKeys(EmployerNI+"");
//    	colNum = getColumnName(row, "Holiday Accrual %");
//		long HolidayAccrual=iterationAAlong(row, sheet, cell, colNum, rows, r);
//		driver.findElement(By.xpath("(//input[@ng-model='WagesSearch.HOLIDAY_ACCRUEL_PRCNT'])")).sendKeys(HolidayAccrual+"");

		// save
		waitForElementToAppear(1200);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,250)");
		waitForElementToAppear(1100);
		// driver.findElement(By.xpath("//button[normalize-space()='Save &
		// Continue']")).click();
		// driver.findElement(By.xpath("//div[@class='card-footer
		// text-end']/button[normalize-space()='Save & Continue']")).click();
		/////////// driver.findElement(By.xpath("//div[@class='card-footer
		// text-end']/button[text()=' Save & Continue ']")).click();
		///// driver.findElement(By.xpath("//div[@class='card-footer
		// text-end']/button[@ng-click='HRM_INS_UPD_EMPLOYEE_WAGES()'][text()=' Save &
		// Continue ']")).click();
		performClickOnWebelement(
				"//div[@class='card-footer text-end']/button[@ng-click='HRM_INS_UPD_EMPLOYEE_WAGES()'][text()=' Save & Continue ']");
	}

}
