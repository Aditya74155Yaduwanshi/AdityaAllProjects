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

public class Qualification extends UtilityComponent {
	public Qualification(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);	
	
	}		
	JavascriptExecutor js = (JavascriptExecutor) driver; 
	////Actions act=new Actions(driver);
	
	public void qualificationMandatoryFields(WebDriver driver,XSSFRow row, XSSFSheet sheet, XSSFCell cell, int colNum, int rows, int r) throws InterruptedException {	
		waitForElementToAppear(1200);	
		Actions act=new Actions(driver);
		performClickOnWebelement("(//span[@id='select_label'])[1]");
		waitForElementToAppear(1200);
		////performClickOnWebelement("//li[@class='ng-scope']");
		//String QualificationType="Masters";
		colNum = getColumnName(row, "Qualification Type");
		String QualificationType=iterationAAstring(row, sheet, cell, colNum, rows, r);
		performClickOnWebelement("//span[normalize-space()='"+ QualificationType + "']");
	
		
		
	    waitForElementToAppear(750);
	    WebElement ele38= driver.findElement(
			By.xpath("(//input[@placeholder='Type here..'])[1]"));
	    // js.executeScript("arguments[0].value='Institution001243'", ele38);
		colNum = getColumnName(row, "Accreditation");
		String Accreditation=iterationAAstring(row, sheet, cell, colNum, rows, r);
	    //send keys using action class.
	    act.sendKeys(ele38, Accreditation).build().perform();
	   
	    validUpToDate();
		//act.sendKeys(Keys.ENTER).build().perform();//date when achieved ,present or future date.
	    colNum = getColumnName(row, "Date when achieved");
		String Datewhenachieved=iterationAAstring(row, sheet, cell, colNum, rows, r);
	    driver.findElement(By.xpath("(//input[@name='DATE_WHEN_ACHIEVED0'])")).sendKeys(Datewhenachieved);//
	    Thread.sleep(750);
	    act.sendKeys(Keys.TAB).build().perform();
	    act.sendKeys(Keys.TAB).build().perform();
	    act.sendKeys(Keys.TAB).build().perform();
	    Thread.sleep(750);		
	    
	    
	    
	    //	act.sendKeys(Keys.ENTER).build().perform();
	    //valid upto date
	    colNum = getColumnName(row, "Valid up to date");
		String Validuptodate=iterationAAstring(row, sheet, cell, colNum, rows, r);
	    driver.findElement(By.xpath("(//input[@name='VALID_UPTO_DATE0'])")).sendKeys(Validuptodate);//
	    waitForElementToAppear(200);
		act.sendKeys(Keys.ENTER).build().perform();
		//waitForElementToAppear(500);

	}
	
	public void nonMandatoryFieldsQualificationPage(WebDriver driver,XSSFRow row, XSSFSheet sheet, XSSFCell cell, int colNum, int rows, int r) throws InterruptedException {
		// upload file
			

		 waitForElementToAppear(750);
		 //driver.findElement(By.xpath("(//input[@id='certificate0'])")).sendKeys("C:\\\\Users\\\\Wenodo\\\\Downloads\\\\user image.jpg");
		  String filePath6 = System.getProperty("user.dir") + "/src/test/java/ProfilePicFolder/user image.jpg";
		 driver.findElement(By.xpath("(//input[@id='certificate0'])")).sendKeys(filePath6);
//		 WebElement uoploadDocument=driver.findElement(By.xpath("(//input[@id='certificate0'])"));
//		 act.sendKeys(uoploadDocument, filePath6).build().perform();
		/// waitForElementToAppear(3000);
		 waitForElementToAppear(1200);
		 //save
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(0,250)");	
			waitForElementToAppear(350);
			performClickOnWebelement("//button[normalize-space()='Save & Continue']");
	}
}
