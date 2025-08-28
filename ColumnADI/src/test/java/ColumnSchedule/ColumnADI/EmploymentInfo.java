package ColumnSchedule.ColumnADI;

import java.time.Duration;
import java.util.Set;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;

public class EmploymentInfo extends UtilityComponent {		
	public EmploymentInfo(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);	
	
	}		
		JavascriptExecutor js = (JavascriptExecutor) driver; 

	public void employmentInfoMandatoryFields(WebDriver driver,XSSFRow row, XSSFSheet sheet, XSSFCell cell, int colNum, int rows, int r) throws InterruptedException {		
		Actions act = new Actions(driver);
		hiringDate();
		colNum = getColumnName(row, "Hiring Date");
		String HiringDate=iterationAAstring(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("//input[@name='HIRING_DATE']")).sendKeys(HiringDate);//
//		waitForElementToAppear(200);
//		act.sendKeys(Keys.ENTER).build().perform();
		waitForElementToAppear(500);
			


		//termination date
//		act.sendKeys(Keys.TAB).build().perform();
//		waitForElementToAppear(750);
//		colNum = getColumnName(row, "Termination Date");
//		String TerminationDate=iterationAAstring(row, sheet, cell, colNum, rows, r);
//		driver.findElement(By.xpath("//input[@name='TERMINATION_DATE']")).sendKeys(TerminationDate);//
//		waitForElementToAppear(1000);
		
	//	String AdditionalEmail=takeDataFromExcel(26, row);
		colNum = getColumnName(row, "Additional Contact Email");
		String AdditionalEmail=iterationAAstring(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("//input[@name='ADDITIONAL_CONTACT_EMAIL']")).sendKeys(AdditionalEmail);

		
		//starter declaration
		performClickOnWebelement("(//span[@id='select_label'])[1]");
		////performClickOnWebelement("(//span[contains(text(),'A - This is my first job since 6 April and I have ')])[1]");
		//String Declaration="C - As well as my new job, I have another job or receive a State or Occupational Pension.";
		colNum = getColumnName(row, "Starter Declaration");
		String StarterDeclaration=iterationAAstring(row, sheet, cell, colNum, rows, r);
		performClickOnWebelement("//span[normalize-space()='"+ StarterDeclaration + "']");
		waitForElementToAppear(1000);
		
		
		performClickOnWebelement("(//label[normalize-space()='Verified'])[1]");
		
		//Schedule		
		performClickOnWebelement("(//span[@id='select_label'])[4]");
		
		
		
		
		////performClickOnWebelement("(//li[contains(@ng-repeat,'_schedule in INCLUDE_IN_SCHEDULE_DROPDOWN')])[1]");
		//String Schedule="No";
		colNum = getColumnName(row, "Include in Schedule");
		String IncludeinSchedule=iterationAAstring(row, sheet, cell, colNum, rows, r);
		if(IncludeinSchedule.equalsIgnoreCase("Yes"))
			performClickOnWebelement("(//li[contains(@ng-repeat,'_schedule in INCLUDE_IN_SCHEDULE_DROPDOWN')])[1]");
		else
			performClickOnWebelement("(//li[contains(@ng-repeat,'_schedule in INCLUDE_IN_SCHEDULE_DROPDOWN')])[2]");

		
		
		//WorkPatternAllocation
		performClickOnWebelement("(//span[@id='select_label'])[5]");
		//////performClickOnWebelement("//span[normalize-space()='Manager']");
		//////performClickOnWebelement("//span[normalize-space()=\"Manager\"]");
		///// EX->> driver.findElement(By.xpath("//div[@id='" + dynamicId + "']"));
		//String WorkPattern="Manager";		
		colNum = getColumnName(row, "Work Pattern Allocation");
		String WorkPatternAllocation=iterationAAstring(row, sheet, cell, colNum, rows, r);
		performClickOnWebelement("//span[normalize-space()='"+ WorkPatternAllocation + "']");

		
//		Thread.sleep(1200);
//		WebElement footer=driver.findElement(By.xpath("(//div[@class='card-body pb-0'])"));
//		//footer.findElement(By.xpath("(//span[@id='select_label'])[6]")).click();
//		JavascriptExecutor js = (JavascriptExecutor) driver; 
//	     WebElement ele451 =footer.findElement(By.xpath("(//span[@id='select_label'])[6]"));
//		 js.executeScript("arguments[0].click()", ele451);
//		colNum = getColumnName(row, "Site Name");
//		String SiteName=iterationAAstring(row, sheet, cell, colNum, rows, r);
//		Thread.sleep(1200);
//		footer.findElement(By.xpath("//span[normalize-space()='"+ SiteName + "']")).click();
		
		
		
		
		
		
		
		
		
		
//		//site name
//		Thread.sleep(1200);
//		performClickOnWebelement("//a[@aria-expanded='false']//span[@id='select_label']");
//		//performClickOnWebelement("(//li[@class='ng-scope'])[14]");
//		/////performClickOnWebelement("(//li[@ng-repeat='_branch in BRANCH_DROPDOWN'])[2]");
//		//String SiteName="Bhopal";
//		colNum = getColumnName(row, "Site Name");
//		String SiteName=iterationAAstring(row, sheet, cell, colNum, rows, r);
//		Thread.sleep(1200);
//		performClickOnWebelement("//span[normalize-space()='"+ SiteName + "']");
//		// no need this b/w secondary manager conflict resolve System.out.println(SiteName);
//		
	
		

		//site name
		Thread.sleep(1200);
		performClickOnWebelement("//a[@aria-expanded='false']//span[@id='select_label']");
		//performClickOnWebelement("(//li[@class='ng-scope'])[14]");
		/////performClickOnWebelement("(//li[@ng-repeat='_branch in BRANCH_DROPDOWN'])[2]");
		//String SiteName="Bhopal";
		colNum = getColumnName(row, "Site Name");
		String SiteName=iterationAAstring(row, sheet, cell, colNum, rows, r);
		Thread.sleep(1200);
		performClickOnWebelement("//span[normalize-space()='"+ SiteName + "']");
		// no need this b/w secondary manager conflict resolve System.out.println(SiteName);
		
		
		
		
		
		
		Thread.sleep(3000);

		//StartDate		
		startDate();
		////driver.findElement(By.xpath("//input[@name='START_DATE_0']")).sendKeys("July 04,2025");
		colNum = getColumnName(row, "Start Date");
		String StartDate=iterationAAstring(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("//input[@name='START_DATE_0']")).sendKeys(StartDate+"");
		
	//		waitForElementToAppear(200);
	//		act.sendKeys(Keys.ENTER).build().perform();
//		WebElement adi= driver.findElement(By.xpath("//input[@class='START_DATE_0']"));
//		act.sendKeys(adi, StartDate).build().perform();


		
		//Department
		performClickOnWebelement("(//span[@id='select_label'])[7]");
		////performClickOnWebelement("(//span[normalize-space()='IT'])[1]");
		//String Depart="Marketing";
		colNum = getColumnName(row, "Department");
		String Department=iterationAAstring(row, sheet, cell, colNum, rows, r);
		performClickOnWebelement("//span[normalize-space()='"+ Department + "']");
		
		
		//position
		waitForElementToAppear(750);
		//performClickOnWebelement("(//span[@id='select_label'])[8]");
		performClickOnWebelement("(//span[@id='select_label'])[9]");
		waitForElementToAppear(1500);
		////performClickOnWebelement("//div[@class='row ng-scope']//div[4]//ul[1]//li[1]//ul[1]//li[5]");
		//String Position="Sales";
		colNum = getColumnName(row, "Position");
		String Position=iterationAAstring(row, sheet, cell, colNum, rows, r);
		//performClickOnWebelement("//span[normalize-space()='"+ Position + "']");
		
		performClickOnWebelement("(//ul[@id='divNewNotifications'])[9]//span[normalize-space()='"+ Position + "']");

	}
		public void nonMandatoryEmploymentFields(WebDriver driver,XSSFRow row, XSSFSheet sheet, XSSFCell cell, int colNum, int rows, int r) throws InterruptedException {
		//reporting manager primary
		waitForElementToAppear(1300);
		performClickOnWebelement("(//span[@id='select_label'])[2]");
		//performClickOnWebelement("(//li[@class='ng-scope'])[6]");

		
		
		
	//*******************************************************
		
		if(false) {
			performClickOnWebelement("(//input[@id='flexCheckReporter'])[1]");
		}
		
		else{
			
			
		
	////	performClickOnWebelement("(//li[@ng-repeat='_primary in SECONDARY_REPORTING_MANAGER_DROPDOWN | filter:{EMPLOYEE_NAME : EmploymentInfo.DISPLAY_PRI_TEXT_SEARCH}'])[3]");
		colNum = getColumnName(row, "Reporting Manager (Primary)");
		String ReportingManagerPrimary=iterationAAstring(row, sheet, cell, colNum, rows, r);
		////driver.findElement(By.xpath("(//input[@ng-model='EmploymentInfo.DISPLAY_PRI_TEXT_SEARCH'])[1]")).sendKeys(ReportingManagerPrimary);		   
		////Thread.sleep(750);
	    ////performClickOnWebelement("//ul[@class=\"dropdown-menu scrollbar-wrapper w-100 show\"]/li[3]");
		performClickOnWebelement("//span[normalize-space()='"+ ReportingManagerPrimary + "']");

		
		
		
		
		
		
//		FOR NOW
		waitForElementToAppear(1000);

		//reporting manager secondary
		performClickOnWebelement("(//span[@id='select_label'])[3]");
		colNum = getColumnName(row, "Reporting Manager (Secondary)");
		waitForElementToAppear(750);
		String ReportingManagerSecondary=iterationAAstring(row, sheet, cell, colNum, rows, r);
		//performClickOnWebelement("//span[normalize-space()='"+ ReportingManagerSecondary + "']");
		performClickOnWebelement("//li[@ng-repeat='_secondary in SECONDARY_REPORTING_MANAGER_DROPDOWN | fil"
				+ "ter:{EMPLOYEE_NAME : EmploymentInfo.DISPLAY_SEC_TEXT_SEARCH}']"
				+ "//span[@class='ng-binding'][normalize-space()='"+ ReportingManagerSecondary + "']");

			waitForElementToAppear(750);
			//li[@ng-repeat='_secondary in SECONDARY_REPORTING_MANAGER_DROPDOWN | filter:{EMPLOYEE_NAME : EmploymentInfo.DISPLAY_SEC_TEXT_SEARCH}']//span[@class='ng-binding'][normalize-space()='Aditya Yaduwanshi']
		
		
			//  Recently added {{{ Reporting Manager (Secondary 2)  }}}
			performClickOnWebelement("(//span[@id='select_label'])[4]");
			colNum = getColumnName(row, "Reporting Manager (Secondary 2)");
			waitForElementToAppear(750);
			String ReportingManagerSecondary2=iterationAAstring(row, sheet, cell, colNum, rows, r);
		performClickOnWebelement("//li[@ng-repeat='TERTIARY in TERTIARY_REPORTING_MANAGER_DROPDOWN | fil"
				+ "ter:{EMPLOYEE_NAME : EmploymentInfo.DISPLAY_TERTIARY_TEXT_SEARCH}']"
				+ "//span[@class='ng-binding'][normalize-space()='"+ ReportingManagerSecondary2 + "']");
				waitForElementToAppear(750);

		}	
		
		//*******************************************************

		
		
		colNum = getColumnName(row, "TeamHub Pin");
		///String TeamHubPin=iterationAAstring(row, sheet, cell, colNum, rows, r);
		long TeamHubPin=iterationAAlong(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("(//input[@name='TEAMHUB_PIN'])")).sendKeys(TeamHubPin+"");
		colNum = getColumnName(row, "Clock In / Clock Out Pin");
		long ClockInOut=iterationAAlong(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("(//input[@name='CLOCKIN_CLOCKOUT_PIN'])")).sendKeys(ClockInOut+"");
		colNum = getColumnName(row, "Source");
		String Source=iterationAAstring(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("(//input[@name='SOURCE'])")).sendKeys(Source);
		colNum = getColumnName(row, "Add Notes for This Employee");
		String AddNotes=iterationAAstring(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("(//textarea[@name='ADD_NOTES_FOR_THIS_EMPLOYEE'])")).sendKeys(AddNotes);

		//section dropdown left	
		waitForElementToAppear(750);
		performClickOnWebelement("(//span[@id='select_label'])[9]");
		////performClickOnWebelement("(//li[@class='ng-scope'])[22]");
		//String Section="Full-Stack Developer";
		colNum = getColumnName(row, "Section");
		String Section=iterationAAstring(row, sheet, cell, colNum, rows, r);
		performClickOnWebelement("//span[normalize-space()='"+ Section + "']");

		
		
//		//site name
//				Thread.sleep(1200);
//				performClickOnWebelement("(//span[@id='select_label'])[6]");
//				//performClickOnWebelement("(//li[@class='ng-scope'])[14]");
//				/////performClickOnWebelement("(//li[@ng-repeat='_branch in BRANCH_DROPDOWN'])[2]");
//				//String SiteName="Bhopal";
//				colNum = getColumnName(row, "Site Name");
//				String SiteName=iterationAAstring(row, sheet, cell, colNum, rows, r);
//				Thread.sleep(1200);
//				performClickOnWebelement("//span[normalize-space()='"+ SiteName + "']");
//				// no need this b/w secondary manager conflict resolve System.out.println(SiteName);
//				
		
		
		
		//save
		waitForElementToAppear(1000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,250)");
		waitForElementToAppear(350);
		performClickOnWebelement("//button[normalize-space()='Save & Continue']");

	}


}
