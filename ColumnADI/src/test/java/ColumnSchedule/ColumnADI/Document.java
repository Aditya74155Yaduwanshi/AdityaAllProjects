package ColumnSchedule.ColumnADI;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class Document extends UtilityComponent {
	public Document(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);	
	
	}	
		JavascriptExecutor js = (JavascriptExecutor) driver; 
	
	public void saveDocumentPage(WebDriver driver) throws InterruptedException {
	   //Uploads
	   waitForElementToAppear(500);   
       //driver.findElement(By.xpath("//input[@id='HRM_CONTRACTS']")).sendKeys("C:\\\\Users\\\\Wenodo\\\\Downloads\\\\user image.jpg");
	   	String filePath2 = System.getProperty("user.dir") + "/src/test/java/ProfilePicFolder/user image.jpg";
	    driver.findElement(By.xpath("//input[@id='HRM_CONTRACTS']")).sendKeys(filePath2);
	    waitForElementToAppear(300);
	    driver.findElement(By.xpath("(//input[@placeholder='Enter expiry date'])[1]")).sendKeys("11/04/2030");
	    waitForElementToAppear(1000);
	    
	  //driver.findElement(By.xpath("//input[@id='HRM_RTW_DOCUMENTS']")).sendKeys("C:\\\\Users\\\\Wenodo\\\\Downloads\\\\user image.jpg");
		String filePath3 = System.getProperty("user.dir") + "/src/test/java/ProfilePicFolder/user image.jpg";
 	    driver.findElement(By.xpath("//input[@id='HRM_RTW_DOCUMENTS']")).sendKeys(filePath3);
 	    waitForElementToAppear(300);
	    driver.findElement(By.xpath("(//input[@placeholder='Enter expiry date'])[2]")).sendKeys("11/04/2030");
	    waitForElementToAppear(1000);

	  //driver.findElement(By.xpath("//input[@id='HRM_ID_PROOF_LICENCE']")).sendKeys("C:\\\\Users\\\\Wenodo\\\\Downloads\\\\user image.jpg");
		String filePath4 = System.getProperty("user.dir") + "/src/test/java/ProfilePicFolder/user image.jpg";
 	    driver.findElement(By.xpath("//input[@id='HRM_ID_PROOF_LICENCE']")).sendKeys(filePath4);
 	    waitForElementToAppear(300);
	    driver.findElement(By.xpath("(//input[@placeholder='Enter expiry date'])[3]")).sendKeys("11/04/2030");
	    waitForElementToAppear(1000);
	  // WebElement ele57 =driver.findElement(By.xpath("(//button[normalize-space()='Save Photo'])"));
	  // js.executeScript("arguments[0].click()", ele57);		    
    
	   // SAVE
	   waitForElementToAppear(1000);
	   //performClickOnWebelement("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div[1]/div/div[2]/div[10]/button[3]");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,250)");
		waitForElementToAppear(350);
		performClickOnWebelement("//button[normalize-space()='Save & Continue']");

	}
}
