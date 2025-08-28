package EmployeeAddManuallyFeature;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Date;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.File;
import java.io.FileInputStream;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.utils.DateUtil;
import com.google.common.collect.Table.Cell;

public class PrimaryDetails extends UtilityComponent {
	
	//for(int i=5;i<16;i++) {
    //int i=19;	
	public PrimaryDetails(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);	
	}
		JavascriptExecutor js = (JavascriptExecutor) driver;
		public String mandatoryFields(XSSFRow row, XSSFSheet sheet, XSSFCell cell, int colNum, int rows, int r) throws InterruptedException {
			waitForElementToAppear(1000);
//			driver.findElement(By.cssSelector("input[placeholder='Select Date / Type here.. ']")).click();
//			waitForElementToAppear(1000);
		//	String DateOfBirth=takeDataFromExcel(6, row);
			////colNum = getColumnName(row, "Date of birth");		
			colNum = getColumnName(row, "Date of birth");
			String DateOfBirth=iterationAAstring(row, sheet, cell, colNum, rows, r);
				//driver.findElement(By.xpath("//input[@name='DOB'][@ng-model=\"PrimaryDetails.DOB\"]")).sendKeys(DateOfBirth);
				driver.findElement(By.xpath("//div[@class=\"date-column\"]//input[@name='DOB'][@ng-model=\"PrimaryDetails.DOB\"]")).sendKeys(DateOfBirth);
				Actions act=new Actions(driver);
//				waitForElementToAppear(200);
//				act.sendKeys(Keys.ENTER).build().perform();
			waitForElementToAppear(1300);
			System.out.println(DateOfBirth);

  /*          for date specific
//			colNum = getColumnIndex(row, "Effective");
//			String eff=iterationAAAdate(row, sheet, cell, colNum, rows, r);
//			System.out.println(eff);     */
			
//			// new text field added on primary details ....today date is 12 March 2024
//			colNum = getColumnName(row, "Title");
//			String Title=iterationAAstring(row, sheet, cell, colNum, rows, r);
//			
//			//String Title= "Mr";  //Mr //Mrs  //Ms
//			////performClickOnWebelement("//button[@ng-class=\"{'error':primaryForm.submitted && primaryForm.TITLE_ID.$error.required,'disabled':EDIT_MODE}\"]");
//			performClickOnWebelement("//button[@ng-class=\"{'error':primaryForm.submitted && primaryForm.TITLE_NAME.$error.required,'disabled':EDIT_MODE}\"]");
//			waitForElementToAppear(500);
//			performClickOnWebelement("//div[@class='dropdown-menu w-100 show']//ul[@id='dropdownList']//li//span[normalize-space()='"+Title+"']");
//			waitForElementToAppear(500);
//			
			
		//	String Firstname=takeDataFromExcel( 0, row);
			colNum = getColumnName(row, "First Name");
			String Firstname=iterationAAstring(row, sheet, cell, colNum, rows, r);
			driver.findElement(By.name("FIRST_NAME")).sendKeys(Firstname);
		//	String Middlename=takeDataFromExcel(1, row);
			colNum = getColumnName(row, "Middle Name");
			String Middlename=iterationAAstring(row, sheet, cell, colNum, rows, r);
			driver.findElement(By.name("MIDDLE_NAME")).sendKeys(Middlename+"");		
		// Lastname=takeDataFromExcel(2, row);
			colNum = getColumnName(row, "Last Name");
			String Lastname=iterationAAstring(row, sheet, cell, colNum, rows, r);
			driver.findElement(By.name("LAST_NAME")).sendKeys(Lastname);

//			// Nationality
//			driver.findElement(
//					//By.xpath("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div[1]/div/div[2]/form/div[3]/div[4]/ul/li"))
//					By.xpath("/html/body/div[1]/div[2]/div[2]/ng-view/div[1]/div[2]/form/div[3]/div[4]/ul/li/a/span"))
//					.click();
//			waitForElementToAppear(1000);
//		//	String Nationality=takeDataFromExcel(3, row);
//			colNum = getColumnName(row, "Nationality");
//			String Nationality=iterationAAstring(row, sheet, cell, colNum, rows, r);
//			for(int n=1;n<=236;n++) {
//				WebElement NaIterate=driver.findElement(By.xpath("(//li[@class='ng-scope'])["+n+"]"));
//			String NationalityIterate=	driver.findElement(By.xpath("(//li[@class='ng-scope'])["+n+"]")).getText();
//			
//			if(NationalityIterate.equalsIgnoreCase(Nationality)) {
//				NaIterate.click();
//				break;
//				}
//			} 
			
			
			waitForElementToAppear(1300);
			driver.findElement(
					//By.xpath("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div[1]/div/div[2]/form/div[3]/div[4]/ul/li"))
					//By.xpath("/html/body/div[1]/div[2]/div[2]/ng-view/div[1]/div[2]/form/div[3]/div[4]/ul/li/a/span"))
			By.xpath("(//button[@id='searchableDropdownButton'])[1]"))
			.click();
			waitForElementToAppear(1000);
			colNum = getColumnName(row, "Nationality");
			String Nationality=iterationAAstring(row, sheet, cell, colNum, rows, r);
			Thread.sleep(1000);	
			driver.findElement(By.xpath("//input[@ng-model=\"PrimaryDetails.DISPLAY_NATIONALITY_TEXT_SEARCH\"]")).sendKeys(Nationality);
			Thread.sleep(1000);
			//for(int i=3;i<=6;i++) {
			
			
			
		/*	for(int i=2;i<=6;i++) {
					Thread.sleep(500);	
			//String NationalityVerifyied=driver.findElement(By.xpath("/html/body/div[1]/div[2]/div[2]/ng-view/div[1]/div[2]/form/div[3]/div[4]/ul/li/ul/li["+i+"]")).getText();
			String NationalityVerifyied=driver.findElement(By.xpath("//body[1]/div[1]/div[2]/div[2]/ng-view[1]/div[1]/div[2]/form[1]/div[3]/div[4]/div[1]/div[1]/ul[1]/li["+i+"]/span")).getText();
		     insteaed of these 4 lines,we use this because of new deployment
		*/ 
			
			for(int i=1;i<=4;i++) {
				Thread.sleep(700);	
		//String NationalityVerifyied=driver.findElement(By.xpath("/html/body/div[1]/div[2]/div[2]/ng-view/div[1]/div[2]/form/div[3]/div[4]/ul/li/ul/li["+i+"]")).getText();
		//String NationalityVerifyied=driver.findElement(By.xpath("(//li[@ng-click='SELECTED_NATIONALITY_Fn(_nationality)'])["+i+"]")).getText();
		  //07July2025
		String NationalityVerifyied=driver.findElement(By.xpath("(//li[@ng-click='SELECTED_NATIONALITY_Fn(_nationality,1)'])["+i+"]")).getText();

		
			if(Nationality.equalsIgnoreCase(NationalityVerifyied)) {
				//performClickOnWebelement("/html/body/div[1]/div[2]/div[2]/ng-view/div[1]/div[2]/form/div[3]/div[4]/ul/li/ul/li["+i+"]");
				performClickOnWebelement("(//li[@ng-click='SELECTED_NATIONALITY_Fn(_nationality,1)'])["+i+"]");
				}
			}
			
			
			
			/*               Gender automatically select because new field "Title" added.
			// Gender
			driver.findElement(
					//By.xpath("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div[1]/div/div[2]/form/div[3]/div[6]/ul/li/a"))
					//By.xpath("//ul[@ng-class=\"{'error':primaryForm.submitted && primaryForm.GENDER_ID.$error.required}\"]//span[@id='select_label']"))
			///////////////////////////////////////////////////By.xpath("//button[@id='searchableGenderButton']"))
					By.xpath("//button[@id='searchableGenderButton'])[2]"))
			.click();
			waitForElementToAppear(1000);
		//	String Gender=takeDataFromExcel(5, row);
			colNum = getColumnName(row, "Gender");
			String Gender=iterationAAstring(row, sheet, cell, colNum, rows, r);
		
			if(Gender.equalsIgnoreCase("male")) {
			driver.findElement(By.xpath("//span[normalize-space()='Male']")).click();
			}
			else if(Gender.equalsIgnoreCase("Female")) {
			driver.findElement(By.xpath("//span[normalize-space()='Female']")).click();
			}
			else if(Gender.equalsIgnoreCase("Do not wish to specify")) {
			driver.findElement(By.xpath("//span[normalize-space()='Do not wish to specify']")).click();	
			}
			
			*/
			
		//	XSSFCell cell10=row.getCell(10);
		//	String PrimaryPhone=cell10.getStringCellValue();
			colNum = getColumnName(row, "Primary Phone");
			//String PrimaryPhone=takeDataFromExcel(10, row);
			///String PrimaryPhone=iterationAAstring(row, sheet, cell, colNum, rows, r);
			long PrimaryPhone=iterationAAlong(row, sheet, cell, colNum, rows, r);
			///driver.findElement(By.xpath("//*[@id=\"primaryphone\"]")).sendKeys(PrimaryPhone+"");	
			driver.findElement(By.xpath("//*[@name=\"PRIMARY_PHONE_TEXT\"]")).sendKeys(PrimaryPhone+"");	

		//	String Email=takeDataFromExcel(12, row);
			colNum = getColumnName(row, "Email");
			String Email=iterationAAstring(row, sheet, cell, colNum, rows, r);
			driver.findElement(By.xpath("//*[@id=\"EMAIL\"]")).sendKeys(Email);	
		//	String AddressLine1=takeDataFromExcel(16, row);
			colNum = getColumnName(row, "Address Line 1");
			String AddressLine1=iterationAAstring(row, sheet, cell, colNum, rows, r);
			driver.findElement(
					//By.xpath("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div[1]/div/div[2]/form/div[6]/div[1]/input"))
					By.xpath("(//input[@name='ADDRESS_LINE1'])[1]"))
					.sendKeys(AddressLine1);
		//	String AddressLine2=takeDataFromExcel(17, row);
			colNum = getColumnName(row, "Address Line 2");
			String AddressLine2=iterationAAstring(row, sheet, cell, colNum, rows, r);
			driver.findElement(
					//By.xpath("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div[1]/div/div[2]/form/div[6]/div[2]/input"))
					By.xpath("(//input[@name='ADDRESS_LINE2'])[1]"))
					.sendKeys(AddressLine2);
		
	
//			
//			// Country
//			//performClickOnWebelement("//ul[@ng-class=\"{'error':primaryForm.submitted && primaryForm.COUNTRY_ID.$error.required}\"]//span[@id='select_label']");
//			performClickOnWebelement("/html/body/div[1]/div[2]/div[2]/ng-view/div[1]/div[2]/form/div[6]/div[3]/ul/li/a/span");
//
//			waitForElementToAppear(1000);
//		//	String Country=takeDataFromExcel(18, row);
//			colNum = getColumnName(row, "Country");
//			String Country=iterationAAstring(row, sheet, cell, colNum, rows, r);
//				for(int n=240;n<=475;n++) {
//				WebElement CoIterate=driver.findElement(By.xpath("(//li[@class='ng-scope'])["+n+"]"));
//			String CountryIterate=	driver.findElement(By.xpath("(//li[@class='ng-scope'])["+n+"]")).getText();
//			
//			if(CountryIterate.equalsIgnoreCase(Country)) {
//				waitForElementToAppear(850);//
//				CoIterate.click();
//				break;
//				}
//			} 	
				
			
	
			//performClickOnWebelement("/html/body/div[1]/div[2]/div[2]/ng-view/div[1]/div[2]/form/div[6]/div[3]/ul/li/a/span");
			//performClickOnWebelement("//ul[@ng-class=\"{'error':primaryForm.submitted && primaryForm.COUNTRY_ID.$error.required}\"]//span[@id='select_label']");
			performClickOnWebelement("//div[@class='row']//button[@id='searchableDropdownButton']");
	
				waitForElementToAppear(1000);
				colNum = getColumnName(row, "Country");
				String Country=iterationAAstring(row, sheet, cell, colNum, rows, r);
				//String Country="West Bank";
				Thread.sleep(1000);
			//	performClickOnWebelement("(//ul[@class=\"dropdown-menu scrollbar-wrapper w-100\"])[3]"
			//			+ "//span[normalize-space()='"+ Country +"']");
			// org.openqa.selenium.NoSuchElementException:	
				driver.findElement(By.xpath("//input[@ng-model=\"PrimaryDetails.DISPLAY_COUNTRY_TEXT_SEARCH\"]")).sendKeys(Country);

				Thread.sleep(1000);
				for(int i=2;i<=6;i++) {
					Thread.sleep(550);	
				//String CountryVerifyied=driver.findElement(By.xpath("/html/body/div[1]/div[2]/div[2]/ng-view/div[1]/div[2]/form/div[6]/div[3]/ul/li/ul/li["+i+"]")).getText();
				//String CountryVerifyied=driver.findElement(By.xpath("(//ul[contains(@ng-class,\"{'error':primaryForm.submitted && primaryForm.COUNTRY_ID.$error.required}\")]//ul[@id='divNewNotifications'])//li["+i+"]")).getText();
				String CountryVerifyied=driver.findElement(By.xpath("//div[@class='row']//div[@class='col-xxl-2 col-xl-2 col-md-2']//li["+i+"]")).getText();

				
				if(Country.equalsIgnoreCase(CountryVerifyied)) {
					//performClickOnWebelement("/html/body/div[1]/div[2]/div[2]/ng-view/div[1]/div[2]/form/div[6]/div[3]/ul/li/ul/li["+i+"]");
					performClickOnWebelement("//div[@class='row']//div[@class='col-xxl-2 col-xl-2 col-md-2']//li["+i+"]");
					}
				}
											
				
		//	String State=takeDataFromExcel(19, row);
			colNum = getColumnName(row, "State");
    		String State=iterationAAstring(row, sheet, cell, colNum, rows, r);
//			waitForElementToAppear(1000);
			driver.findElement(By.xpath("//input[@name='COUNTY']")).sendKeys(State);			
		//	String City=takeDataFromExcel(20, row);
			colNum = getColumnName(row, "City");
			String City=iterationAAstring(row, sheet, cell, colNum, rows, r);
			driver.findElement(By.name("CITY")).sendKeys(City);

	//  /*		
			
////			    ALL COUNTRY CODES
//			// starts from sp.
////////			if(Country.trim().toLowerCase().equalsIgnoreCase("India")) {
////////				
////////			}
////////			else {
//			//performClickOnWebelement("(//div[@title='India (भारत): +91'])[2]");			    
//				performClickOnWebelement("(//div[@class='iti__arrow'])[2]");
//				for(int n=2;n<=245;n++) {				    	
//	    	    String LowerCountry=Country.trim().toLowerCase();
//		        WebElement CountrySP= driver.findElement(By.xpath("(//span[@class='iti__country-name'])["+n+"]"));
//		        String CountrySPname= driver.findElement(By.xpath("(//span[@class='iti__country-name'])["+n+"]")).getText();
//			    String LowerCountrySPname=CountrySPname.trim().toLowerCase();
//
//			if(LowerCountrySPname.contains(LowerCountry)) {
//		    performClickOnWebelement("(//span[@class='iti__country-name'])["+n+"]");			   
//				break;
//				}
//		    }
//			// from 247 to 490 phone no.
//		   waitForElementToAppear(1000);
//		  // performClickOnWebelement("(//div[@title='India (भारत): +91'])[2]");
//		   performClickOnWebelement("(//div[@class='iti__arrow'])[3]");
//		   waitForElementToAppear(1000);					
//		    for(int n=247;n<=490;n++) {				    	
//	  	    String LowerCountry=Country.trim().toLowerCase();
//		        WebElement CountrySP= driver.findElement(By.xpath("(//span[@class='iti__country-name'])["+n+"]"));
//		        String CountrySPname= driver.findElement(By.xpath("(//span[@class='iti__country-name'])["+n+"]")).getText();
//			    String LowerCountrySPname=CountrySPname.trim().toLowerCase();
//
//			if(LowerCountrySPname.contains(LowerCountry)) {
//			    performClickOnWebelement("(//span[@class='iti__country-name'])["+n+"]");
//				break;
//				}
//		    }
//		   
//			// from 492 to	735 primary phone but after 1sec time.
//		    waitForElementToAppear(1000);
//		   // performClickOnWebelement("(//div[@title='India (भारत): +91'])");
//		    performClickOnWebelement("(//div[@class='iti__arrow'])[1]");
//		    waitForElementToAppear(1500);
//		    for(int n=492;n<=735;n++) {				    	
//		    String LowerCountry=Country.trim().toLowerCase();
//		        WebElement CountrySP= driver.findElement(By.xpath("(//span[@class='iti__country-name'])["+n+"]"));
//		        String CountrySPname= driver.findElement(By.xpath("(//span[@class='iti__country-name'])["+n+"]")).getText();
//			    String LowerCountrySPname=CountrySPname.trim().toLowerCase();
//			if(LowerCountrySPname.contains(LowerCountry)) {
//			    performClickOnWebelement("(//span[@class='iti__country-name'])["+n+"]");				    
//				break;
//				}                    
//		    }                       
////		 }                      //     */
			
			return Email;
	}			
				public void nonmandatoryPrimaryFields(WebDriver driver, XSSFRow row, XSSFSheet sheet, XSSFCell cell, int colNum, int rows, int r) throws InterruptedException, AWTException {

					//				Upload Profile Picture

//			//driver.findElement(By.xpath("//input[@class=\"item-img filepreviewprofile\"]")).sendKeys("C:\\\\Users\\\\Wenodo\\\\Downloads\\\\user image.jpg");
//				    String filePath = System.getProperty("user.dir") + "/src/test/java/ProfilePicFolder/user image.jpg";
//	        //driver.findElement(By.xpath("//input[@class=\"item-img filepreviewprofile\"]")).sendKeys(filePath);
//	        //	(//input[@type='file'])[1]
//	    	     	driver.findElement(By.xpath("(//input[@type='file'])[1]")).sendKeys(filePath);
//	    	     	waitForElementToAppear(1000);
//  			 performClickOnWebelement("(//button[normalize-space()='Save Photo'])");

  			 
 //			 DONT TOUCH THESE COMMENTED LINES
  			 
		/*			 waitForElementToAppear(1000);
  		WebElement profile=	driver.findElement(By.xpath("//div[@class=\"col-xxl-auto col-md-auto col-xl-auto\"]//a[@class=\"btn btn-primary\"]"));
		Actions act2=new Actions(driver);
	//	act2.click(profile).build().perform();
		act2.sendKeys(profile, filePath).build().perform();
  		waitForElementToAppear(1000);
  		 performClickOnWebelement("(//button[normalize-space()='Save Photo'])"); 
   		waitForElementToAppear(1000);
  		waitForElementToAppear(1000);
  		Robot robot = new Robot();
        robot.keyPress(KeyEvent.VK_ESCAPE);
        robot.keyRelease(KeyEvent.VK_ESCAPE);  		
        waitForElementToAppear(1000);
   		waitForElementToAppear(1000);
   		robot.keyPress(KeyEvent.VK_ESCAPE);
        robot.keyRelease(KeyEvent.VK_ESCAPE);  */
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        String script = "var event = new KeyboardEvent('keydown', {key: 'Escape'}); document.dispatchEvent(event);";
//        js.executeScript(script);
//  		act2.sendKeys(Keys.ESCAPE).build().perform();
//  		
//   	    	waitForElementToAppear(2000);
////   	     act2.sendKeys(Keys.ESCAPE).perform();  		 
//  		 
//   	   js.executeScript("var e = new KeyboardEvent('keydown', {key: 'Escape'}); document.dispatchEvent(e);");
//  		 
//  		 WE WILL DO IT AT THE END....WHEN APPLICATION IS STABLE.
  			 		  
		   
  			 
	 	//  NON MANDATORY FIELDS OF Primary details field		   	   
		waitForElementToAppear(1800);
	//	String Knownas=takeDataFromExcel(4, row);
		colNum = getColumnName(row, "Known As");
		String Knownas=iterationAAstring(row, sheet, cell, colNum, rows, r);
		waitForElementToAppear(600);////
		//////////driver.findElement(By.xpath("(//input[@name='KNOWN_AS'])")).sendKeys(Knownas);
		driver.findElement(By.xpath("(//input[@name='KNOWN_AS' or @ng-model='PrimaryDetails.KNOWN_AS'])")).sendKeys(Knownas);
		//	String NInumber=takeDataFromExcel(7, row);
	
		
		
		// new text field added on primary details ....today date is 12 March 2024
		colNum = getColumnName(row, "Title");
		String Title=iterationAAstring(row, sheet, cell, colNum, rows, r);
		
		//String Title= "Mr";  //Mr //Mrs  //Ms
		////performClickOnWebelement("//button[@ng-class=\"{'error':primaryForm.submitted && primaryForm.TITLE_ID.$error.required,'disabled':EDIT_MODE}\"]");
		performClickOnWebelement("//button[@ng-class=\"{'error':primaryForm.submitted && primaryForm.TITLE_NAME.$error.required,'disabled':EDIT_MODE}\"]");
		waitForElementToAppear(500);
		performClickOnWebelement("//div[@class='dropdown-menu w-100 show']//ul[@id='dropdownList']//li//span[normalize-space()='"+Title+"']");
		waitForElementToAppear(500);
	
		
		try {
		colNum = getColumnName(row, "NI Number");
		String NInumber=iterationAAstring(row, sheet, cell, colNum, rows, r);
		//long NInumber=iterationAAlong(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("(//input[@name='NI_NUMBER'])[1]")).sendKeys(NInumber+"");
		}
		catch (Exception e) {
			System.out.println("NI number is disable for GCC entity,not country");
		}
		
		
		
				
				
		String	disable=driver.findElement(By.xpath("//input[@name='EMPLOYEE_NUMBER']")).getAttribute("disabled");
//		System.out.println(disable);
//		System.out.println(disable);		
//		System.out.println(disable);		
	//	true--->aditya@momo.com----->attribute hai(here given)-->employee no. disable hai.
	//	null--->robert@anderson.com------>employee no. enable hai.
	//////////	if (disable.equals(true)) {  java.lang.NullPointerException
		String adi="true";
		if(adi.equals(disable)) {
		
		}
	//////java.lang.NullPointerException: Cannot invoke "String.equals(Object)" because "disable" is null
	///////// Not working....	if (disable.equals(null)) {      //  or use else as well.
	else {
		colNum = getColumnName(row, "Employee Number");
		//long EmployeeNumber=iterationAAlong(row, sheet, cell, colNum, rows, r);
		String EmployeeNumber=iterationAAstring(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("(//input[@name='EMPLOYEE_NUMBER'])[1]")).sendKeys(EmployeeNumber+"");
	}

	//	String TaxID=takeDataFromExcel(8, row);
		colNum = getColumnName(row, "Tax ID");
		String TaxID=iterationAAstring(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("(//input[@name='TAX_ID'])")).sendKeys(TaxID);
	//	String ShareCode=takeDataFromExcel(9, row);
		colNum = getColumnName(row, "Share Code");
		String ShareCode=iterationAAstring(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("//input[@name='SHARE_CODE']")).sendKeys(ShareCode);
		waitForElementToAppear(500);
		
	//	XSSFCell cell11=row.getCell(11);
	//	String SecondaryPhone=cell11.getStringCellValue();
		colNum = getColumnName(row, "Secondary Phone");
		///String SecondaryPhone=iterationAAstring(row, sheet, cell, colNum, rows, r);
		long SecondaryPhone=iterationAAlong(row, sheet, cell, colNum, rows, r);
			//String SecondaryPhone=takeDataFromExcel(9, row);
		///driver.findElement(By.xpath("//input[@id='secondaryphone']")).sendKeys(SecondaryPhone+"");
		driver.findElement(By.xpath("//input[@name='SECONDARY_PHONE_TEXT']")).sendKeys(SecondaryPhone+"");
	//	String ContactName=takeDataFromExcel(13, row);
		colNum = getColumnName(row, "Contact Name");
		String ContactName=iterationAAstring(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("//input[@name='EMERGENCY_CONTACT_NAME']")).sendKeys(ContactName);
	//	String Relation=takeDataFromExcel(14, row);
		colNum = getColumnName(row, "Relation");
		String Relation=iterationAAstring(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("//input[@name='EMERGENCY_CONTACT_RELATION']")).sendKeys(Relation);
	//	XSSFCell cell15=row.getCell(15);
	//	long PhoneNo=(long) cell15.getNumericCellValue();
		colNum = getColumnName(row, "Phone Number");
		//long PhoneNo=iterationAAlong(row, sheet, cell, colNum, rows, r); depend upon excel file 
		///String PhoneNo =iterationAAstring(row, sheet, cell, colNum, rows, r);
		long PhoneNo =iterationAAlong(row, sheet, cell, colNum, rows, r);
		//driver.findElement(By.xpath("//input[@name='EMERGENCY_PHONE_NUMBER']")).sendKeys(PhoneNo+"");
		driver.findElement(By.xpath("//input[@name='EMERGENCY_PHONE_NUMBER_TEXT']")).sendKeys(PhoneNo+"");

		//	XSSFCell cell21=row.getCell(21);
	//	long PostCode=(long) cell21.getNumericCellValue();
		colNum = getColumnName(row, "Post Code");
		long PostCode=iterationAAlong(row, sheet, cell, colNum, rows, r); 
		driver.findElement(By.xpath("//input[@name='POSTAL_CODE']")).sendKeys(PostCode+"");
		waitForElementToAppear(500);

	//	String AHName=takeDataFromExcel(22, row);
		colNum = getColumnName(row, "Account Holder Name");
		String AHName=iterationAAstring(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("//input[@name='ACCOUNT_HOLDER_NAME']")).sendKeys(AHName);
	//	XSSFCell cell23=row.getCell(23);
	//	long AccountNumber=(long) cell23.getNumericCellValue();
		colNum = getColumnName(row, "Account Number");  // for gcc country Labour Card Number
		long AccountNumber=iterationAAlong(row, sheet, cell, colNum, rows, r); 
		driver.findElement(By.xpath("//input[@name='ACCOUNT_NUMBER']")).sendKeys(AccountNumber+"");
	//	XSSFCell cell24=row.getCell(24);
	//	String SortCode=cell24.getStringCellValue();
		colNum = getColumnName(row, "Sort Code");       //for gcc country IBAN Number
		//long SortCode=iterationAAlong(row, sheet, cell, colNum, rows, r);  sort code is Alphanumeric
		String SortCode=iterationAAstring(row, sheet, cell, colNum, rows, r);
		//driver.findElement(By.xpath("//input[@name='SORT_CODE']")).sendKeys(SortCode);
		
		//driver.findElement(By.xpath("//input[@name='IFSC_CODE']")).sendKeys(SortCode);
		//   Commenting ifsc code because of Invalid format in my excel.
		
		//	String BankName=takeDataFromExcel(25, row);
		colNum = getColumnName(row, "Bank Name");
		String BankName=iterationAAstring(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("//input[@name='BANK_NAME']")).sendKeys(BankName);
		waitForElementToAppear(500);
		

		/*
//				***** DEPENDS UPON COUNRTY SELECTED IN ENTITY(not in country)....
//				...Acc to that we make it enable or disable
			   performClickOnWebelement("//a[@aria-expanded='true']//span[@id='select_label']");
			   waitForElementToAppear(500);
			   
			   
			 ///////  performClickOnWebelement("(//span[normalize-space()='Plan-3'])[1]");
			   String ExcelLoan="Plan-3";
			    colNum = getColumnName(row, "Student Loan Type");
				String StudentLoanType=iterationAAstring(row, sheet, cell, colNum, rows, r);
				int loan=driver.findElements(By.xpath("(//ul[@id='divNewNotifications'])[4]/li")).size();			   
			   //System.out.println(loan);
			   for(int i=1;i<=loan;i++) {
		
					Thread.sleep(350);
					String data= performGetTextOnWebelement("(//ul[@id='divNewNotifications'])[4]/li["+i+"]");   
					if(StudentLoanType.equalsIgnoreCase(data)) {
				performClickOnWebelement("(//ul[@id='divNewNotifications'])[4]/li["+i+"]");
			//System.out.println(data);
			break;
				}
			}					
		   
		   
		   waitForElementToAppear(500);
		   colNum = getColumnName(row, "Student Loan Amount");
		   //String StudentLoanAmount=iterationAAstring(row, sheet, cell, colNum, rows, r);
		   long StudentLoanAmount=iterationAAlong(row, sheet, cell, colNum, rows, r);

		   driver.findElement(By.xpath("(//input[@name='STUDENT_LOAN_TYPE'])[1]")).sendKeys(StudentLoanAmount+"");		 								
		
		 								*/
		   //save
		   //performClickOnWebelement("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div[1]/div/div[2]/div/button[2]");
		   performClickOnWebelement("(//button[normalize-space()='Save & Continue'])[1]");	
		   //performClickOnWebelement("//button[@ng-click='HRM_CHECK_EMPLOYEE_NUMBER()']");	
			}	
	
}
