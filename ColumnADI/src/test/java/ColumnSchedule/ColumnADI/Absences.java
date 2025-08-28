package ColumnSchedule.ColumnADI;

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

public class Absences extends UtilityComponent{

	public Absences(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);		
		}
	
	JavascriptExecutor js = (JavascriptExecutor) driver; 

	public void AbsencePageMandatoryField(WebDriver driver,XSSFRow row, XSSFSheet sheet, XSSFCell cell, int colNum, int rows, int r) throws InterruptedException {							
		waitForElementToAppear(2000);
	    //performClickOnWebelement("//a[@ng-class=\"{'disabled':EDIT_MODE}\"]//span[@id='select_label']");
	    performClickOnWebelement("//*[@id=\"left-collapseOne0\"]/div[1]/div[1]/ul/li/a");
	   //// performClickOnWebelement("(//li[@class='ng-scope'])[1]");
	    //String HoliEntPlan="Occasionally";
	    colNum = getColumnName(row, "Holiday Entitlement Plan");
		String HoliEntPlan=iterationAAstring(row, sheet, cell, colNum, rows, r);
		performClickOnWebelement("//span[normalize-space()='"+ HoliEntPlan + "']");
	
	    
	    
	    //Effective date
		///driver.findElement(By.className("dateinput")).click();
		colNum = getColumnName(row, "Effective Date");
		String EffectiveDate=iterationAAstring(row, sheet, cell, colNum, rows, r);
		//driver.findElement(By.className("dateinput")).sendKeys(EffectiveDate);
		driver.findElement(By.className("dateinputOpen")).sendKeys(EffectiveDate);
		waitForElementToAppear(1000);
		Actions act=new Actions(driver);
		act.sendKeys(Keys.ENTER).build().perform();
		}
	
	public void nonMandatoryFieldsAbsencesPage(WebDriver driver,XSSFRow row, XSSFSheet sheet, XSSFCell cell, int colNum, int rows, int r) throws InterruptedException {
		waitForElementToAppear(1000);
//		colNum = getColumnName(row, "Accrued");
//		long Accrued=iterationAAlong(row, sheet, cell, colNum, rows, r);
//		driver.findElement(By.xpath("(//input[@name='ACCRUED_0'])")).sendKeys(Accrued+"");
		colNum = getColumnName(row, "Adjustment");
		long Adjustment=iterationAAlong(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("(//input[@name='ADJUSTMENT_0'])")).sendKeys(Adjustment+"");
		colNum = getColumnName(row, "Taken");
		long Taken=iterationAAlong(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("(//input[@name='TAKEN_0'])")).sendKeys(Taken+"");
	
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
		long TotalDaysWorked=iterationAAlong(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("(//input[@name='TOTAL_DAYS_WORKED_0'])")).sendKeys(TotalDaysWorked+"");
    	colNum = getColumnName(row, "Avg. Hours Worked");
		long AvgHoursWorked=iterationAAlong(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("(//input[@name='AVG_HOURS_WORKED_0'])")).sendKeys(AvgHoursWorked+"");
		colNum = getColumnName(row, "Avg. Pay");
		long AvgPay=iterationAAlong(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("(//input[@name='AVG_PAY_0'])")).sendKeys(AvgPay+"");
		
		// save		
		waitForElementToAppear(1000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,250)");
		waitForElementToAppear(350);
		performClickOnWebelement("//button[normalize-space()='Save & Continue']");
		
	}
}
