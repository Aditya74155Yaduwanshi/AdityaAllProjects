package UserSignUp;

public class CompleteEmployee18OCT {
/*   
   
   
   package EmployeeAddManually;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;

public class CompleteAddManually {
	public static void main(String[] args) throws InterruptedException, IOException {
		
		ExtentHtmlReporter htmlReporter=new ExtentHtmlReporter("AdiExtentReport18OCT.html");
		ExtentReports extent=new ExtentReports();
		extent.attachReporter(htmlReporter);		
		ExtentTest EmployeeAddManually = extent.createTest("EmployeeAddManually Module");
				
		String excelfilename="Employees2";
		String excelFilePath="C:\\Users\\Wenodo\\Downloads\\"+excelfilename+".xlsx";
		FileInputStream inputstream=new FileInputStream(excelFilePath);			
		XSSFWorkbook workbook=new XSSFWorkbook(inputstream);				
		XSSFSheet sheet= workbook.getSheet("Sheet1");
		int rows=sheet.getLastRowNum();
		int cols=sheet.getRow(1).getLastCellNum();
		for(int r=7;r<=rows;r++) {//1
			XSSFRow row=sheet.getRow(r);
			
		
			
		System.setProperty("webdriver.chrome.driver",
		"C:\\Users\\Wenodo\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();	
		JavascriptExecutor js = (JavascriptExecutor) driver;	
		
		LandingPage landing =new LandingPage(driver);
		PrimaryDetails pm=new PrimaryDetails(driver);
		EmploymentInfo ei =new EmploymentInfo(driver);
		Wages w=new Wages(driver);
		Absences ab=new Absences(driver);
		Access ac=new Access(driver);   
		Document doc=new Document(driver);
		Assets as=new Assets(driver);
		Qualification q=new Qualification(driver);
		Notes n=new Notes(driver);	
		int rowNumber=r+1;

		try {
		
//		EmployeeAddManually.log(Status.INFO, "Test Data for(Employee Add Manually) excel sheet name "+excelfilename+" row number "+rowNumber+" has started." );
//		extent.flush();
		
		landing.launchTheApplication(driver);
//		EmployeeAddManually.log(Status.PASS, "Successfully Launch The Application" );
		landing.loginApplication(driver);
//		EmployeeAddManually.log(Status.PASS, "Successfully Login done" );
		landing.redirectingToEmployeeAddManually(driver);
//		EmployeeAddManually.log(Status.PASS, "redirectingToEmployeeAddManually successfully done" );
//		extent.flush();
		
		pm.mandatoryFields(row);	
		pm.nonmandatoryPrimaryFields(driver,row);
//		EmployeeAddManually.log(Status.PASS, "primaryDetails section fields successfully filled" );
//		extent.flush();
		
		ei.employmentInfoMandatoryFields(driver,row);
		ei.nonMandatoryEmploymentFields(driver);
//		EmployeeAddManually.log(Status.PASS, "Employment section Details successfully filled" );
//		extent.flush();
		
		w.wagesMandatoryFields(driver);		
		w.nonMandatoryFieldWages(driver);
//		EmployeeAddManually.log(Status.PASS, "Wages section Details successfully filled" );
//		extent.flush();
		
		ab.AbsencePageMandatoryField(driver);	
		ab.nonMandatoryFieldsAbsencesPage(driver);
//		EmployeeAddManually.log(Status.PASS, "Absence section Details successfully filled" );
//		extent.flush();
		
		ac.accessPageMandatoryFields(driver);	
		doc.saveDocumentPage(driver);
//		EmployeeAddManually.log(Status.PASS, "Access & Document section Details successfully filled" );
//		extent.flush();
		//aditest1.pass("enter user email");
		//extent.flush(); //Adi pay Attention
		
		as.assetsPageMandatoryFields();
		as.nonMandatoryFieldsAssetsPage(driver);
//		EmployeeAddManually.log(Status.PASS, "Assets section Details successfully filled" );
//		extent.flush();
		
		q.qualificationMandatoryFields(driver);	 
		q.nonMandatoryFieldsQualificationPage(driver);
		n.notesPageFields(driver);
//		EmployeeAddManually.log(Status.PASS, "Notes section Details successfully filled" );
//		extent.flush();
		
		
        int rowNum = r; 
        int colNum = 30;
        Row row2 = sheet.getRow(rowNum);
        XSSFCell cell2 = (XSSFCell) row2.createCell(colNum);
        cell2.setCellValue("Created Employee Backup");
        FileOutputStream fos = new FileOutputStream(excelFilePath);
            workbook.write(fos);

				
		//workbook.close();
		//inputstream.close();
		driver.close();
		EmployeeAddManually.log(Status.PASS, "test case completed for(Employee Add Manually) excel sheet name "+excelfilename+"row number"+rowNumber+".");
//		EmployeeAddManually.info(" ");
		extent.flush();
		}
		
	
		catch (Exception e) {
		System.out.println("catch adi");
		
	        int rowNum = r; 
	        int colNum = 30;
	        Row row2 = sheet.getRow(rowNum);
	        XSSFCell cell2 = (XSSFCell) row2.createCell(colNum);
	        cell2.setCellValue("Not Created Backup");
	        FileOutputStream fos = new FileOutputStream(excelFilePath);
	            workbook.write(fos);
	            
		e.printStackTrace();
		
//		workbook.close(); this will
//		fos.close();		corrupt the file.
		//driver.close();
		EmployeeAddManually.log(Status.FAIL, "test case failed for(Employee Add Manually) excel sheet name "+excelfilename+"row number"+rowNumber+"." );
//		EmployeeAddManually.info(" ");
		extent.flush();
		}
		System.out.println("Completed till row number "+rowNumber);
		}
		workbook.close();
		inputstream.close();
	}	
}			
			













	
	
//	public static void callAllClassObjects(WebDriver driver) {
//		LandingPage landing =new LandingPage(driver);
//		PrimaryDetails pm=new PrimaryDetails(driver);
//		EmploymentInfo ei =new EmploymentInfo(driver);
//		Wages w=new Wages(driver);
//		Absences ab=new Absences(driver);
//		Access ac=new Access(driver);   
//		Assets as=new Assets(driver);
//		Document doc=new Document(driver);
//		Qualification q=new Qualification(driver);
//		Notes n=new Notes(driver);
//      }
	
	
	package EmployeeAddManually;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class LandingPage extends UtilityComponent{
	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);	
	}
	
	JavascriptExecutor js = (JavascriptExecutor) driver;  

	public void launchTheApplication(WebDriver driver) {
		
		driver.get("https://testing.wenodo.com/Login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
	    String pageTitle =driver.getTitle();
		System.out.println(" The Title of the page is "+ pageTitle);
	//	WebElement logo=driver.findElement(By.xpath(""));
	//	System.out.println("Display status of logo "+logo.isDisplayed());
		//or boolean logoStatus=driver.findElement(By.xpath("")).isDisplayed();
		// sysou("Display status: "+logoStatus);
	
	}
	
	public void loginApplication(WebDriver driver) throws InterruptedException {
		driver.findElement(By.xpath("/html/body/div/div/div/div[2]/div[3]/div/login/div[2]/input"))
		.sendKeys("robert@anderson.com");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("Demo@123");
		driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
		waitForElementToAppear(3000);
	}
	
	public void redirectingToEmployeeAddManually(WebDriver driver) throws InterruptedException {
		driver.findElement(By.xpath("//*[@id=\"24\"]/div[2]/a/span")).click();
		waitForElementToAppear(3000);
		driver.findElement(By.xpath("//*[@id=\"cssmenu\"]/ul/li[2]/a")).click();

		driver.findElement(By.xpath("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div[1]/div[7]/button")).click();
		driver.findElement(By.xpath("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div[1]/div[7]/ul/li[1]/a")).click();
		
	}
	
	

}


package EmployeeAddManually;

import java.time.Duration;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class PrimaryDetails extends UtilityComponent {
	
	//for(int i=5;i<16;i++) {
    //int i=19;	
	public PrimaryDetails(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);	
	}
	JavascriptExecutor js = (JavascriptExecutor) driver;  

		public void mandatoryFields(XSSFRow row) throws InterruptedException {
			waitForElementToAppear(500);
			driver.findElement(By.cssSelector("input[placeholder='Select Date / Type here.. ']")).click();
			waitForElementToAppear(1000);
			String DateOfBirth=takeDataFromExcel(6, row);
			driver.findElement(By.cssSelector("input[placeholder='Select Date / Type here.. ']")).sendKeys(DateOfBirth);
			waitForElementToAppear(500);
			
			String Firstname=takeDataFromExcel( 0, row);
			driver.findElement(By.name("FIRST_NAME")).sendKeys(Firstname);
			String Middlename=takeDataFromExcel(1, row);
			driver.findElement(By.name("MIDDLE_NAME")).sendKeys(Middlename);		
			String Lastname=takeDataFromExcel(2, row);
			driver.findElement(By.name("LAST_NAME")).sendKeys(Lastname);

			// Nationality
			driver.findElement(
					//By.xpath("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div[1]/div/div[2]/form/div[3]/div[4]/ul/li"))
					By.xpath("/html/body/div[1]/div[2]/div[2]/ng-view/div[1]/div[2]/form/div[3]/div[4]/ul/li/a/span"))
					.click();
			waitForElementToAppear(1000);
			String Nationality=takeDataFromExcel(3, row);
			for(int n=1;n<=236;n++) {
				WebElement NaIterate=driver.findElement(By.xpath("(//li[@class='ng-scope'])["+n+"]"));
			String NationalityIterate=	driver.findElement(By.xpath("(//li[@class='ng-scope'])["+n+"]")).getText();
			
			if(NationalityIterate.equalsIgnoreCase(Nationality)) {
				NaIterate.click();
				break;
				}
			} 
					
			// Gender
			driver.findElement(
					//By.xpath("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div[1]/div/div[2]/form/div[3]/div[6]/ul/li/a"))
					By.xpath("//ul[@ng-class=\"{'error':primaryForm.submitted && primaryForm.GENDER_ID.$error.required}\"]//span[@id='select_label']"))
					.click();
			waitForElementToAppear(1000);
			String Gender=takeDataFromExcel(5, row);

			if(Gender.equalsIgnoreCase("male")) {
			driver.findElement(By.xpath("//span[normalize-space()='Male']")).click();
			}
			else if(Gender.equalsIgnoreCase("Female")) {
			driver.findElement(By.xpath("//span[normalize-space()='Female']")).click();
			}
			else if(Gender.equalsIgnoreCase("Do not wish to specify")) {
			driver.findElement(By.xpath("//span[normalize-space()='Do not wish to specify']")).click();	
			}
			
			XSSFCell cell10=row.getCell(10);
			String PrimaryPhone=cell10.getStringCellValue();
			//String PrimaryPhone=takeDataFromExcel(10, row);
			driver.findElement(By.xpath("//*[@id=\"primaryphone\"]")).sendKeys(PrimaryPhone+"");	
			
			String Email=takeDataFromExcel(12, row);
			driver.findElement(By.xpath("//*[@id=\"EMAIL\"]")).sendKeys(Email);	
			String AddressLine1=takeDataFromExcel(16, row);
			driver.findElement(
					//By.xpath("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div[1]/div/div[2]/form/div[6]/div[1]/input"))
					By.xpath("(//input[@name='ADDRESS_LINE1'])[1]"))
					.sendKeys(AddressLine1);
			String AddressLine2=takeDataFromExcel(17, row);
			driver.findElement(
					//By.xpath("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div[1]/div/div[2]/form/div[6]/div[2]/input"))
					By.xpath("(//input[@name='ADDRESS_LINE2'])[1]"))
					.sendKeys(AddressLine2);
			
			// Country
			//performClickOnWebelement("//ul[@ng-class=\"{'error':primaryForm.submitted && primaryForm.COUNTRY_ID.$error.required}\"]//span[@id='select_label']");
			performClickOnWebelement("/html/body/div[1]/div[2]/div[2]/ng-view/div[1]/div[2]/form/div[6]/div[3]/ul/li/a/span");

			waitForElementToAppear(1000);
			String Country=takeDataFromExcel(18, row);
				for(int n=240;n<=475;n++) {
				WebElement CoIterate=driver.findElement(By.xpath("(//li[@class='ng-scope'])["+n+"]"));
			String CountryIterate=	driver.findElement(By.xpath("(//li[@class='ng-scope'])["+n+"]")).getText();
			
			if(CountryIterate.equalsIgnoreCase(Country)) {
				CoIterate.click();
				break;
				}
			} 			
			String State=takeDataFromExcel(19, row);
			waitForElementToAppear(1000);
			driver.findElement(By.xpath("//input[@name='COUNTY']")).sendKeys(State);			
			String City=takeDataFromExcel(20, row);
			driver.findElement(By.name("CITY")).sendKeys(City);
		
//			    ALL COUNTRY CODES
			// starts from sp.
			if(Country.trim().toLowerCase().equalsIgnoreCase("India")) {
				
			}
			else {
			performClickOnWebelement("(//div[@title='India (भारत): +91'])[2]");			    
		    for(int n=2;n<=245;n++) {				    	
	    	    String LowerCountry=Country.trim().toLowerCase();
		        WebElement CountrySP= driver.findElement(By.xpath("(//span[@class='iti__country-name'])["+n+"]"));
		        String CountrySPname= driver.findElement(By.xpath("(//span[@class='iti__country-name'])["+n+"]")).getText();
			    String LowerCountrySPname=CountrySPname.trim().toLowerCase();

			if(LowerCountrySPname.contains(LowerCountry)) {
		    performClickOnWebelement("(//span[@class='iti__country-name'])["+n+"]");			   
				break;
				}
		    }
			// from 247 to 490 phone no.
		   waitForElementToAppear(1000);
		   performClickOnWebelement("(//div[@title='India (भारत): +91'])[2]");
		   waitForElementToAppear(1000);					
		    for(int n=247;n<=490;n++) {				    	
	  	    String LowerCountry=Country.trim().toLowerCase();
		        WebElement CountrySP= driver.findElement(By.xpath("(//span[@class='iti__country-name'])["+n+"]"));
		        String CountrySPname= driver.findElement(By.xpath("(//span[@class='iti__country-name'])["+n+"]")).getText();
			    String LowerCountrySPname=CountrySPname.trim().toLowerCase();

			if(LowerCountrySPname.contains(LowerCountry)) {
			    performClickOnWebelement("(//span[@class='iti__country-name'])["+n+"]");
				break;
				}
		    }
		   
			// from 492 to	735 primary phone but after 1sec time.
		    waitForElementToAppear(1000);
		    performClickOnWebelement("(//div[@title='India (भारत): +91'])");
		    waitForElementToAppear(1500);
		    for(int n=492;n<=735;n++) {				    	
		    String LowerCountry=Country.trim().toLowerCase();
		        WebElement CountrySP= driver.findElement(By.xpath("(//span[@class='iti__country-name'])["+n+"]"));
		        String CountrySPname= driver.findElement(By.xpath("(//span[@class='iti__country-name'])["+n+"]")).getText();
			    String LowerCountrySPname=CountrySPname.trim().toLowerCase();
			if(LowerCountrySPname.contains(LowerCountry)) {
			    performClickOnWebelement("(//span[@class='iti__country-name'])["+n+"]");				    
				break;
				}
		    }
		 }
	}			
				public void nonmandatoryPrimaryFields(WebDriver driver,XSSFRow row) throws InterruptedException {
				//Upload Profile Picture
			 driver.findElement(By.xpath("//input[@class=\"item-img filepreviewprofile\"]")).sendKeys("C:\\\\Users\\\\Wenodo\\\\Downloads\\\\user image.jpg");
			 waitForElementToAppear(1000);
  			 performClickOnWebelement("(//button[normalize-space()='Save Photo'])");
		         
  			 	//  NON MANDATORY FIELDS OF Primary details field		   	   
				waitForElementToAppear(1500);
				String Knownas=takeDataFromExcel(4, row);
				driver.findElement(By.xpath("(//input[@name='KNOWN_AS'])")).sendKeys(Knownas);
				String NInumber=takeDataFromExcel(7, row);
				driver.findElement(By.xpath("(//input[@name='NI_NUMBER'])[1]")).sendKeys(NInumber);
				String TaxID=takeDataFromExcel(8, row);
				driver.findElement(By.xpath("(//input[@name='TAX_ID'])")).sendKeys(TaxID);
				String ShareCode=takeDataFromExcel(9, row);
				driver.findElement(By.xpath("//input[@name='SHARE_CODE']")).sendKeys(ShareCode);
				waitForElementToAppear(500);
				
				XSSFCell cell11=row.getCell(11);
				String SecondaryPhone=cell11.getStringCellValue();
				//	String SecondaryPhone=takeDataFromExcel(9, row);
				driver.findElement(By.xpath("//input[@id='secondaryphone']")).sendKeys(SecondaryPhone);
				String ContactName=takeDataFromExcel(13, row);
				driver.findElement(By.xpath("//input[@name='EMERGENCY_CONTACT_NAME']")).sendKeys(ContactName);
				String Relation=takeDataFromExcel(14, row);
				driver.findElement(By.xpath("//input[@name='EMERGENCY_CONTACT_RELATION']")).sendKeys(Relation);
				XSSFCell cell15=row.getCell(15);
				long PhoneNo=(long) cell15.getNumericCellValue();
				driver.findElement(By.xpath("//input[@name='EMERGENCY_PHONE_NUMBER']")).sendKeys(PhoneNo+"");
				XSSFCell cell21=row.getCell(21);
				long PostCode=(long) cell21.getNumericCellValue();
				driver.findElement(By.xpath("//input[@name='POSTAL_CODE']")).sendKeys(PostCode+"");
				waitForElementToAppear(500);

				String AHName=takeDataFromExcel(22, row);
				driver.findElement(By.xpath("//input[@name='ACCOUNT_HOLDER_NAME']")).sendKeys(AHName);
				XSSFCell cell23=row.getCell(23);
				long AccountNumber=(long) cell23.getNumericCellValue();
				driver.findElement(By.xpath("//input[@name='ACCOUNT_NUMBER']")).sendKeys(AccountNumber+"");
				XSSFCell cell24=row.getCell(24);
				String SortCode=cell24.getStringCellValue();
				driver.findElement(By.xpath("//input[@name='SORT_CODE']")).sendKeys(SortCode);
				String BankName=takeDataFromExcel(25, row);
				driver.findElement(By.xpath("//input[@name='BANK_NAME']")).sendKeys(BankName);
				waitForElementToAppear(500);

			   performClickOnWebelement("//a[@aria-expanded='true']//span[@id='select_label']");
			   waitForElementToAppear(500);
			   performClickOnWebelement("(//span[normalize-space()='Plan-3'])[1]");
			   waitForElementToAppear(500);
			   driver.findElement(By.xpath("(//input[@name='STUDENT_LOAN_TYPE'])[1]")).sendKeys("4343434343");
		   
			   //save
			   //performClickOnWebelement("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div[1]/div/div[2]/div/button[2]");
			   performClickOnWebelement("(//button[normalize-space()='Save & Continue'])[1]");	
			}	
	
}



package EmployeeAddManually;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;

public class EmploymentInfo extends UtilityComponent {		
	public EmploymentInfo(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);	
	
	}		
		JavascriptExecutor js = (JavascriptExecutor) driver; 

	public void employmentInfoMandatoryFields(WebDriver driver,XSSFRow row) throws InterruptedException {		
		Actions act = new Actions(driver);
		hiringDate();
		driver.findElement(By.xpath("//input[@name='HIRING_DATE']")).sendKeys("Jan 1,2001");//
		waitForElementToAppear(500);
		
		//termination date
		act.sendKeys(Keys.TAB).build().perform();
		waitForElementToAppear(750);
		driver.findElement(By.xpath("//input[@name='TERMINATION_DATE']")).sendKeys("Jan 5,2026");//
		waitForElementToAppear(1000);
		
		String AdditionalEmail=takeDataFromExcel(26, row);
		driver.findElement(By.xpath("//input[@name='ADDITIONAL_CONTACT_EMAIL']")).sendKeys(AdditionalEmail);
			
		//starter declaration
		performClickOnWebelement("(//span[@id='select_label'])[1]");
		performClickOnWebelement("(//span[contains(text(),'A - This is my first job since 6 April and I have ')])[1]");
		waitForElementToAppear(2000);
		
		performClickOnWebelement("(//label[normalize-space()='Verified'])[1]");
		
		//Schedule		
		performClickOnWebelement("(//span[@id='select_label'])[4]");
		performClickOnWebelement("(//li[contains(@ng-repeat,'_schedule in INCLUDE_IN_SCHEDULE_DROPDOWN')])[1]");
		
		//WorkPatternAllocation
		performClickOnWebelement("(//span[@id='select_label'])[5]");
		performClickOnWebelement("//span[normalize-space()='Manager']");
		
		//site name
		performClickOnWebelement("//div[@class='row ng-scope']//div[1]//ul[1]//li[1]//a[1]//span[1]");
		//performClickOnWebelement("(//li[@class='ng-scope'])[14]");
		performClickOnWebelement("(//li[@ng-repeat='_branch in BRANCH_DROPDOWN'])[2]");

		//StartDate		
		startDate();
		
		//Department
		performClickOnWebelement("(//span[@id='select_label'])[7]");
		//performClickOnWebelement("(//span[normalize-space()='IT'])[1]");
		performClickOnWebelement("(//span[normalize-space()='It'])[1]");

		//position
		performClickOnWebelement("(//span[@id='select_label'])[8]");
		waitForElementToAppear(1500);
		performClickOnWebelement("//div[@class='row ng-scope']//div[4]//ul[1]//li[1]//ul[1]//li[5]");
		
	}
		public void nonMandatoryEmploymentFields(WebDriver driver) throws InterruptedException {
		//reporting manager primary
		waitForElementToAppear(1300);
		performClickOnWebelement("(//span[@id='select_label'])[2]");
		//performClickOnWebelement("(//li[@class='ng-scope'])[6]");
		performClickOnWebelement("(//li[@ng-repeat='_primary in SECONDARY_REPORTING_MANAGER_DROPDOWN | filter:{EMPLOYEE_NAME : EmploymentInfo.DISPLAY_PRI_TEXT_SEARCH}'])[3]");
		waitForElementToAppear(750);

		//reporting manager secondary
		performClickOnWebelement("(//span[@id='select_label'])[3]");
		//performClickOnWebelement("(//li[@class='ng-scope'])[8]");
		performClickOnWebelement("(//li[@ng-repeat='_secondary in SECONDARY_REPORTING_MANAGER_DROPDOWN | filter:{EMPLOYEE_NAME : EmploymentInfo.DISPLAY_SEC_TEXT_SEARCH}'])[3]");

		driver.findElement(By.xpath("(//input[@name='TEAMHUB_PIN'])")).sendKeys("Adi123");
		driver.findElement(By.xpath("(//input[@name='CLOCKIN_CLOCKOUT_PIN'])")).sendKeys("Adi123");
		driver.findElement(By.xpath("(//input[@name='SOURCE'])")).sendKeys("Wenodo");
		driver.findElement(By.xpath("(//textarea[@name='ADD_NOTES_FOR_THIS_EMPLOYEE'])")).sendKeys("Welcome to Wenodo");

		//section dropdown left	
		waitForElementToAppear(750);
		performClickOnWebelement("//a[@aria-expanded='false']//span[@id='select_label']");
		performClickOnWebelement("(//li[@class='ng-scope'])[22]");
		
		//save
		waitForElementToAppear(1000);
		performClickOnWebelement("//button[normalize-space()='Save & Continue']");

	}


}


package EmployeeAddManually;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class Wages extends UtilityComponent{
	
	public Wages(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);	
	
	}	
	
	JavascriptExecutor js = (JavascriptExecutor) driver; 

	public void wagesMandatoryFields(WebDriver driver) throws InterruptedException {
		Thread.sleep(2000);
		//Pay type
	    performClickOnWebelement("(//span[@id='select_label'])[1]");
	    waitForElementToAppear(750);
	    // 1-Salaried 2-Hourly rate,3-Shift rate,4-Daily rate.
	    performClickOnWebelement("//li[@class='ng-scope'][3]");
    
    
	    //pay schedule
	    performClickOnWebelement("(//span[@id='select_label'])[2]");
	    performClickOnWebelement("//span[normalize-space()='Aditya Yaduwanshi']");

	    //Hourly rate  
		driver.findElement(By.xpath("//input[@name='HOURLY_RATE0']")).sendKeys("50");
		
		// NI Category	
		//driver.findElement(By.xpath("(//span[@id='select_label'])[4]")).click();
		driver.findElement(By.xpath("//ul[@ng-class=\"{'error':WagesForm.submitted && WagesForm.NI_CATEGORY_ID.$error.required}\"]//span[@id='select_label']")).click();
		//driver.findElement(By.xpath("/html/body/div[1]/div[2]/div[2]/ng-view/div[1]/div/div[2]/form/div[2]/div[1]/ul/li/ul/li[5]")).click();
		driver.findElement(By.xpath("(//li[@class='ng-scope'])[19]")).click();
		
		}
	
	public void nonMandatoryFieldWages(WebDriver driver) throws InterruptedException {
		waitForElementToAppear(1000);
		driver.findElement(By.xpath("(//input[@name='TRONC_RATE0'])")).sendKeys("123");
		driver.findElement(By.xpath("(//input[@ng-model='WagesSearch.PENSIONS'])")).sendKeys("30");
		driver.findElement(By.xpath("(//input[@ng-model='WagesSearch.EMPLOYER_NI_PRCNT'])")).sendKeys("40");
		driver.findElement(By.xpath("(//input[@ng-model='WagesSearch.HOLIDAY_ACCRUEL_PRCNT'])")).sendKeys("50");
			
		// save	
		waitForElementToAppear(1300);
		driver.findElement(By.xpath("//button[normalize-space()='Save & Continue']")).click();	
		
	}

}


package EmployeeAddManually;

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

	public void AbsencePageMandatoryField(WebDriver driver) throws InterruptedException {							
		waitForElementToAppear(2000);
	    performClickOnWebelement("//a[@ng-class=\"{'disabled':EDIT_MODE}\"]//span[@id='select_label']");
	    performClickOnWebelement("(//li[@class='ng-scope'])[1]");
		//Effective date
		driver.findElement(By.className("dateinput")).click();
		waitForElementToAppear(1000);
		Actions act=new Actions(driver);
		act.sendKeys(Keys.ENTER).build().perform();
		}
	
	public void nonMandatoryFieldsAbsencesPage(WebDriver driver) throws InterruptedException {
		waitForElementToAppear(1000);
		driver.findElement(By.xpath("(//input[@name='ACCRUED_0'])")).sendKeys("4");
		driver.findElement(By.xpath("(//input[@name='ADJUSTMENT_0'])")).sendKeys("2");
		driver.findElement(By.xpath("(//input[@name='TAKEN_0'])")).sendKeys("2");
		
		driver.findElement(By.xpath("(//input[@name='AVAILABLE_TILL_DATE_0'])")).sendKeys("5");
		driver.findElement(By.xpath("(//input[@name='BOOKED_0'])")).sendKeys("2");
		driver.findElement(By.xpath("(//input[@name='REMAINING_ANNUAL_BALANCE_0'])")).sendKeys("3");
		waitForElementToAppear(500);
		driver.findElement(By.xpath("(//input[@name='TOTAL_DAYS_WORKED_0'])")).sendKeys("30");
		driver.findElement(By.xpath("(//input[@name='AVG_HOURS_WORKED_0'])")).sendKeys("9");
		driver.findElement(By.xpath("(//input[@name='AVG_PAY_0'])")).sendKeys("250");
		
		// save		
		waitForElementToAppear(1000);
		performClickOnWebelement("//button[normalize-space()='Save & Continue']");
		
	}
}


package EmployeeAddManually;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class Access extends UtilityComponent {
	
	public Access(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);		
	}	
	
	JavascriptExecutor js = (JavascriptExecutor) driver; 

	public void accessPageMandatoryFields(WebDriver driver) throws InterruptedException {
	    performClickOnWebelement("//*[@id=\"select_label\"]");
	    //6-employee,5-AssistantManager, same for 4,3,2 also.
	    performClickOnWebelement("//*[@id=\"divNewNotifications\"]/li[6]");
		  
	    //save
	    //performClickOnWebelement("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div[1]/div/div[2]/div/button[2]");
	    performClickOnWebelement("//button[normalize-space()='Save & Continue']");
	   
	}

}


package EmployeeAddManually;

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
       driver.findElement(By.xpath("//input[@id='HRM_CONTRACTS']")).sendKeys("C:\\\\Users\\\\Wenodo\\\\Downloads\\\\user image.jpg");
       waitForElementToAppear(1000);
    
	   driver.findElement(By.xpath("//input[@id='HRM_RTW_DOCUMENTS']")).sendKeys("C:\\\\Users\\\\Wenodo\\\\Downloads\\\\user image.jpg");
	   waitForElementToAppear(1000);

	   driver.findElement(By.xpath("//input[@id='HRM_ID_PROOF_LICENCE']")).sendKeys("C:\\\\Users\\\\Wenodo\\\\Downloads\\\\user image.jpg");
	   waitForElementToAppear(1000);
	  // WebElement ele57 =driver.findElement(By.xpath("(//button[normalize-space()='Save Photo'])"));
	  // js.executeScript("arguments[0].click()", ele57);		    
    
	   // SAVE
	   waitForElementToAppear(1000);
	   //performClickOnWebelement("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div[1]/div/div[2]/div[10]/button[3]");
	   performClickOnWebelement("//button[normalize-space()='Save & Continue']");

	}
}


package EmployeeAddManually;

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
		Actions act=new Actions(driver);
	
	public void assetsPageMandatoryFields() throws InterruptedException {
		waitForElementToAppear(1000);
	    performClickOnWebelement("//*[@id=\"select_label\"]");
	    waitForElementToAppear(750);
	    performClickOnWebelement("//*[@id=\"divNewNotifications\"]/li[2]");
	    
	    waitForElementToAppear(750);
		act.sendKeys(Keys.TAB).build().perform();
		waitForElementToAppear(750);
		act.sendKeys(Keys.ENTER).build().perform();
		
		waitForElementToAppear(750);
		act.sendKeys(Keys.TAB).build().perform();
		waitForElementToAppear(750);
		//act.sendKeys(Keys.ENTER).build().perform();
	       //return date
		driver.findElement(By.xpath("//input[@name='RETURN_DATE0']")).sendKeys("Jan 5,2026");//
		waitForElementToAppear(500);
	    
	    driver.findElement(By.name("NOTES0")).sendKeys("Laptop and Adapter are provided");
	  

	}
	 
	public void nonMandatoryFieldsAssetsPage(WebDriver driver) throws InterruptedException {		    
		// NON MANDATORY FIELDS
	    //upload file
		waitForElementToAppear(750);
	    driver.findElement(By.xpath("(//input[@id='Asset0'])")).sendKeys("C:\\\\Users\\\\Wenodo\\\\Downloads\\\\user image.jpg");
	    waitForElementToAppear(1000);
	    
	    //save
	    waitForElementToAppear(750);
	    //performClickOnWebelement("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div[1]/div/div[2]/div[2]/button[3]");
	    performClickOnWebelement("//button[normalize-space()='Save & Continue']");
	}
}


package EmployeeAddManually;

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
	Actions act=new Actions(driver);
	
	public void qualificationMandatoryFields(WebDriver driver) throws InterruptedException {	
		waitForElementToAppear(1200);
	    performClickOnWebelement("(//span[@id='select_label'])[1]");
		waitForElementToAppear(1200);
		performClickOnWebelement("//li[@class='ng-scope']");

	    waitForElementToAppear(750);
	    WebElement ele38= driver.findElement(
			By.xpath("(//input[@placeholder='Type here..'])[1]"));
	    // js.executeScript("arguments[0].value='Institution001243'", ele38);
	    //send keys using action class.
	    act.sendKeys(ele38, "Institution").build().perform();
	   
	    validUpToDate();
	    //	act.sendKeys(Keys.ENTER).build().perform();
	    //valid upto date
	    driver.findElement(By.xpath("(//input[@name='VALID_UPTO_DATE0'])")).sendKeys("Jan 5,2026");//
	    waitForElementToAppear(500);

	}
	
	public void nonMandatoryFieldsQualificationPage(WebDriver driver) throws InterruptedException {
		// upload file
		 waitForElementToAppear(750);
		 driver.findElement(By.xpath("(//input[@id='certificate0'])")).sendKeys("C:\\\\Users\\\\Wenodo\\\\Downloads\\\\user image.jpg");
		 waitForElementToAppear(1000);
		
		 //save
	    performClickOnWebelement("//button[normalize-space()='Save & Continue']");
	}
}


package EmployeeAddManually;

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
		
	public void notesPageFields(WebDriver driver) throws InterruptedException {
		waitForElementToAppear(500);		
	    performClickOnWebelement("//div[@class='btn btn-light']");
		
	    waitForElementToAppear(1000);
	    driver.findElement(By.xpath("(//textarea[@placeholder='Type here..'])[1]")).sendKeys("Employee profile(mandatory fields) file has been completed");
	    	    
	    performClickOnWebelement("(//button[@ng-click='HRM_INS_UPD_EMPLOYEE_NOTES()'])[1]");
	    waitForElementToAppear(500);

	    performClickOnWebelement("(//button[normalize-space()='Save & Continue'])[1]");
	 
		}

}


Utility Class

package EmployeeAddManually;

import java.time.Duration;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class UtilityComponent {
	
	WebDriver driver;	
	public UtilityComponent(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
		//int i=93;
		JavascriptExecutor js = (JavascriptExecutor) driver;		
		
		
	public void performClickOnWebelement(String xpathlocator) {
		//System.out.println("inside");
		 JavascriptExecutor js = (JavascriptExecutor) driver; 
	     WebElement ele451 =driver.findElement(By.xpath(xpathlocator));
		 js.executeScript("arguments[0].click()", ele451);
		 //System.out.println("outside");
		}
	
	public String takeDataFromExcel(int cellnumber,XSSFRow row ) {
		XSSFCell cell0=row.getCell(cellnumber);
		String vname=cell0.getStringCellValue();
//		if (vname.isEmpty()) {
//			vname=" ";  no need .YES
//		}
		
			//			//Adi After S41-->  
			//			vname.toString();	  else {vname="";}	
	//	return vname;
	//}
	
	public void waitForElementToAppear(int ms) throws InterruptedException {
		Thread.sleep(ms);
	}
	
	
	public void hiringDate() throws InterruptedException {
		Actions act = new Actions(driver);
		Thread.sleep(1500);
		act.sendKeys(Keys.TAB).build().perform();
		Thread.sleep(1000);
		act.sendKeys(Keys.TAB).build().perform();
		Thread.sleep(750);		
	}
	public void startDate() throws InterruptedException {
		Actions act = new Actions(driver);
		Thread.sleep(1000);
		act.sendKeys(Keys.TAB).build().perform();
		act.sendKeys(Keys.TAB).build().perform();
		act.sendKeys(Keys.TAB).build().perform();
		act.sendKeys(Keys.TAB).build().perform();
		act.sendKeys(Keys.ENTER).build().perform();
	}
	public void validUpToDate() throws InterruptedException {
		 Actions act = new Actions(driver);
		Thread.sleep(750);
	    //   act.sendKeys(Keys.TAB).build().perform();
	    act.sendKeys(Keys.TAB).build().perform();
	    Thread.sleep(750);
		act.sendKeys(Keys.ENTER).build().perform();//date when achieved ,present or future date.
	    Thread.sleep(750);
	    act.sendKeys(Keys.TAB).build().perform();
	    act.sendKeys(Keys.TAB).build().perform();
	    act.sendKeys(Keys.TAB).build().perform();
	    Thread.sleep(750);		
	}
	
	
}
	
	
	
	
 
 
 
 
 
 
 
 */
}
