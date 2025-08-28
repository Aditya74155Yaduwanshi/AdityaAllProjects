package ColumnSchedule.ColumnADI;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class Notes extends UtilityComponent{
	
	public Notes(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);	
	}
		JavascriptExecutor js = (JavascriptExecutor) driver;  
		
	public void notesPageFields(WebDriver driver,XSSFRow row, XSSFSheet sheet, XSSFCell cell, int colNum, int rows, int r) throws InterruptedException {
		waitForElementToAppear(500);		
	   // performClickOnWebelement("//div[@class='btn btn-light']");
	    performClickOnWebelement("//div[@class='btn btn-light ng-scope']");
	   // performClickOnWebelement("//div[@class='btn btn-light ng-scope']");

	    waitForElementToAppear(1000);
		colNum = getColumnName(row, "Notes");
		String NotesLast=iterationAAstring(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("(//textarea[@placeholder='Type here..'])[1]")).sendKeys(NotesLast);
	    	    
	    performClickOnWebelement("(//button[@ng-click='HRM_INS_UPD_EMPLOYEE_NOTES()'])[1]");
	    waitForElementToAppear(750);

	   /// performClickOnWebelement("(//button[normalize-space()='Save & Continue'])[1]");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,250)");
		waitForElementToAppear(350);
		performClickOnWebelement("(//button[normalize-space()='Save'])[1]");

		}

}
