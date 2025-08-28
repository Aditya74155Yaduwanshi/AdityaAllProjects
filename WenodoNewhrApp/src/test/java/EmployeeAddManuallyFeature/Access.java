package EmployeeAddManuallyFeature;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class Access extends UtilityComponent {

	public Access(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	///// JavascriptExecutor js = (JavascriptExecutor) driver;
	public void accessPageMandatoryFields(WebDriver driver, XSSFRow row, XSSFSheet sheet, XSSFCell cell, int colNum,
		int rows, int r) throws InterruptedException {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		performClickOnWebelement("//a[@class='text-limitations cursor-pointer']//span[@id='select_label']");
		// 6-employee,5-AssistantManager, same for 4,3,2 also.
		//// performClickOnWebelement("//*[@id=\"divNewNotifications\"]/li[6]");
		// String Role="Assistant Manager";
		colNum = getColumnName(row, "Role");
		String Role = iterationAAstring(row, sheet, cell, colNum, rows, r);
		performClickOnWebelement("//span[normalize-space()='" + Role + "']");
		waitForElementToAppear(750);
		js.executeScript("window.scrollBy(0,250)");
		performClickOnWebelement("//button[normalize-space()='Save & Continue']");

	}

}
