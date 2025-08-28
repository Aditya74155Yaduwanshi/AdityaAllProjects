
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

public class Assets extends UtilityComponent {
	public Assets(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);	
		}	
	
		JavascriptExecutor js = (JavascriptExecutor) driver;
		////Actions act=new Actions(driver);
	
	public void assetsPageMandatoryFields(WebDriver driver,XSSFRow row, XSSFSheet sheet, XSSFCell cell, int colNum, int rows, int r) throws InterruptedException {
		waitForElementToAppear(1000);
		Actions act=new Actions(driver);
	    performClickOnWebelement("//a[@ng-class=\"{'disabled':EDIT_MODE}\"]//span[@id='select_label']");
	    waitForElementToAppear(750);
	    ////performClickOnWebelement("//*[@id=\"divNewNotifications\"]/li[2]");
		//String AssetType="Laptop";
		colNum = getColumnName(row, "Asset Type");
		String AssetType=iterationAAstring(row, sheet, cell, colNum, rows, r);
		//String Asse=AssetType.equalsIgnoreCase(AssetType); waste to do case sensitive.
		// no need  System.out.println(AssetType);
		Thread.sleep(1000);
		
		///////////performClickOnWebelement("//span[normalize-space()='"+ AssetType + "']");
		/*	     LEARNS FROM HERE
		performClickOnWebelement("//li[@ng-repeat='_secondary in SECONDARY_REPORTING_MANAGER_DROPDOWN | fil"
				+ "ter:{EMPLOYEE_NAME : EmploymentInfo.DISPLAY_SEC_TEXT_SEARCH}']"
				+ "//span[@class='ng-binding'][normalize-space()='"+ ReportingManagerSecondary + "']"); */
		
		//// not this one "\" error ->performClickOnWebelement("(//li[@class='ng-scope'])//span[normalize-space()='\"+ AssetType + \"']");
		performClickOnWebelement("(//li[@class='ng-scope'])//span[normalize-space()='"+ AssetType + "']"); //remove by default add \ otherwise it again come in double quote.
		
		
		
		
		
		
		
		
		
	  //  waitForElementToAppear(750);
		act.sendKeys(Keys.TAB).build().perform();
		waitForElementToAppear(750);
		//act.sendKeys(Keys.ENTER).build().perform();
		colNum = getColumnName(row, "Issue Date");
		String IssueDate=iterationAAstring(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("//input[@name='ISSUE_DATE0']")).sendKeys(IssueDate);//
		
//		waitForElementToAppear(200);
//		act.sendKeys(Keys.ENTER).build().perform();
		
		waitForElementToAppear(750);
		act.sendKeys(Keys.TAB).build().perform();
		
		waitForElementToAppear(750);
		//act.sendKeys(Keys.ENTER).build().perform();
	       //return date
		
		colNum = getColumnName(row, "Return Date");
		
		String ReturnDate=iterationAAstring(row, sheet, cell, colNum, rows, r);
		waitForElementToAppear(1000);
		driver.findElement(By.xpath("//input[@name='RETURN_DATE0']")).sendKeys(ReturnDate);//

	//		waitForElementToAppear(200);
	//		act.sendKeys(Keys.ENTER).build().perform();
//		WebElement rdate=driver.findElement(By.xpath("//input[@name='RETURN_DATE0']"));//
//		act.sendKeys(rdate, ReturnDate).build().perform();
		waitForElementToAppear(500);
	    
		colNum = getColumnName(row, "Notes");
		String Notes=iterationAAstring(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.name("NOTES0")).sendKeys(Notes);
	  
	}
	 
	public void nonMandatoryFieldsAssetsPage(WebDriver driver,XSSFRow row, XSSFSheet sheet, XSSFCell cell, int colNum, int rows, int r) throws InterruptedException {		    
		// NON MANDATORY FIELDS
	    //upload file
		waitForElementToAppear(750);
	    //driver.findElement(By.xpath("(//input[@id='Asset0'])")).sendKeys("C:\\\\Users\\\\Wenodo\\\\Downloads\\\\user image.jpg");
	  	String filePath5 = System.getProperty("user.dir") + "/src/test/java/ProfilePicFolder/user image.jpg";
	    driver.findElement(By.xpath("(//input[@id='Asset0'])")).sendKeys(filePath5);
	    waitForElementToAppear(1000);
	    
	    //save
	    waitForElementToAppear(750);
	    //performClickOnWebelement("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div[1]/div/div[2]/div[2]/button[3]");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,250)");
		waitForElementToAppear(350);
		performClickOnWebelement("//button[normalize-space()='Save & Continue']");
	}
}
