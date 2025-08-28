package EmployeeAddManuallyFeature;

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
		driver.findElement(By.xpath("//input[@name='HIRING_DATE']")).sendKeys(HiringDate);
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
		performClickOnWebelement("(//span[@id='select_label'])[1]");
		////performClickOnWebelement("(//span[contains(text(),'A - This is my first job since 6 April and I have ')])[1]");
		//String Declaration="C - As well as my new job, I have another job or receive a State or Occupational Pension.";
		colNum = getColumnName(row, "Starter Declaration");
		String StarterDeclaration=iterationAAstring(row, sheet, cell, colNum, rows, r);
		performClickOnWebelement("//span[normalize-space()='"+ StarterDeclaration + "']");
		waitForElementToAppear(1000);			
		//Employee type added in 11Jan2025.
		//performClickOnWebelement("(//ul[@ng-class=\"{'error':EmploymentInfoform.submitted && EmploymentInfoform.EMPLOYEE_TYPE_ID.$error.required}\"])[1]");
		performClickOnWebelement("//div[@class='row mt-3']//button[@id='searchableEmployeeTypeButton']");
//		colNum = getColumnName(row, "Starter Declaration");
//		String StarterDeclaration=iterationAAstring(row, sheet, cell, colNum, rows, r);
		//String EmpType="Salaried";
		colNum = getColumnName(row, "Employee Type");
		String EmpType=iterationAAstring(row, sheet, cell, colNum, rows, r);
		waitForElementToAppear(1000);
		performClickOnWebelement("//li[@ng-repeat='_type in EMPLOYEE_TYPES_LIST']//span[@class='ng-binding'][normalize-space()='"+EmpType+"']");	
		//performClickOnWebelement("(//label[normalize-space()='Verified'])[1]");
		performClickOnWebelement("//input[@name='RTW_STATUS']");
		waitForElementToAppear(750);
		performClickOnWebelement("//input[@name='EXCLUDE_FROM_PAYROLL']");
		waitForElementToAppear(550);
		//performClickOnWebelement("(//span[@id='select_label'])[4]");
		performClickOnWebelement("(//button[@id=\"searchableEmployeeTypeButton\"])[2]");
		////performClickOnWebelement("(//li[contains(@ng-repeat,'_schedule in INCLUDE_IN_SCHEDULE_DROPDOWN')])[1]");
		//String Schedule="No";
		colNum = getColumnName(row, "Include in Schedule");
		String IncludeinSchedule=iterationAAstring(row, sheet, cell, colNum, rows, r);
		if(IncludeinSchedule.equalsIgnoreCase("Yes"))
			performClickOnWebelement("(//li[contains(@ng-repeat,'_schedule in INCLUDE_IN_SCHEDULE_DROPDOWN')])[1]");
		else
			performClickOnWebelement("(//li[contains(@ng-repeat,'_schedule in INCLUDE_IN_SCHEDULE_DROPDOWN')])[2]");
		
		//WorkPatternAllocation
		//performClickOnWebelement("(//span[@id='select_label'])[5]");
		performClickOnWebelement("//div[@class='col-xxl-3 col-xl-3 col-md-3']//button[@id='searchableWorkPatternButton']");
		//String WorkPattern="Manager";		
		colNum = getColumnName(row, "Work Pattern Allocation");
		String WorkPatternAllocation=iterationAAstring(row, sheet, cell, colNum, rows, r);
		performClickOnWebelement("//li[@ng-repeat='_WorkPattern in WORK_PATTERN_DROPDOWN']//span[normalize-space()='"+ WorkPatternAllocation + "']");
		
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

		//site name
		Thread.sleep(1200);
		performClickOnWebelement("//a[@aria-expanded='false']//span[@id='select_label']");
		//performClickOnWebelement("(//li[@class='ng-scope'])[14]");
		/////performClickOnWebelement("(//li[@ng-repeat='_branch in BRANCH_DROPDOWN'])[2]");
		//String SiteName="Bhopal";
		colNum = getColumnName(row, "Site Name");
		String SiteName=iterationAAstring(row, sheet, cell, colNum, rows, r);
		Thread.sleep(1200);
		//performClickOnWebelement("//span[normalize-space()='"+ SiteName + "']");
		performClickOnWebelement("//li[@class=\"ng-scope\"]//span[normalize-space()='"+ SiteName + "']");
		// no need this b/w secondary manager conflict resolve System.out.println(SiteName);				
		Thread.sleep(3000);
//
//		//StartDate		
//		startDate();
//		////driver.findElement(By.xpath("//input[@name='START_DATE_0']")).sendKeys("July 04,2025");
//		colNum = getColumnName(row, "Start Date");
//		String StartDate=iterationAAstring(row, sheet, cell, colNum, rows, r);
//		driver.findElement(By.xpath("//input[@name='START_DATE_0']")).clear();
//		driver.findElement(By.xpath("//input[@name='START_DATE_0']")).sendKeys(StartDate+"");
//		
	//		waitForElementToAppear(200);
	//		act.sendKeys(Keys.ENTER).build().perform();
//		WebElement adi= driver.findElement(By.xpath("//input[@class='START_DATE_0']"));
//		act.sendKeys(adi, StartDate).build().perform();
		
		//Department
		//performClickOnWebelement("(//span[@id='select_label'])[7]");
		performClickOnWebelement("//button[@id='searchableBranchButton0']");
		////performClickOnWebelement("(//span[normalize-space()='IT'])[1]");
		//String Depart="Marketing";
		colNum = getColumnName(row, "Department");
		String Department=iterationAAstring(row, sheet, cell, colNum, rows, r);
		performClickOnWebelement("//li[@ng-repeat='_department in _site.DEPARTMENT_SUGGESTIONS_DROPDOWN | filter:{DEPARTMENT_NAME : _site.DISPLAY_DEPARTMENT_TEXT_SEARCH}']//span[normalize-space()='"+ Department + "']");			
		//position
		waitForElementToAppear(750);
		//performClickOnWebelement("(//span[@id='select_label'])[8]");
		//performClickOnWebelement("(//span[@id='select_label'])[9]");
		//performClickOnWebelement("(//span[@id='select_label'])[10]");
		performClickOnWebelement("//button[@id='searchablePositionButton0']");
		waitForElementToAppear(1500);
		////performClickOnWebelement("//div[@class='row ng-scope']//div[4]//ul[1]//li[1]//ul[1]//li[5]");
		//String Position="Sales";
		colNum = getColumnName(row, "Position");
		String Position=iterationAAstring(row, sheet, cell, colNum, rows, r);
		//performClickOnWebelement("//span[normalize-space()='"+ Position + "']");
		performClickOnWebelement("//li[@ng-repeat='_position in _site.POSITIONS_SUGGESTIONS_DROPDOWN | filter:{POSITION_NAME : _site.DISPLAY_POSITION_TEXT_SEARCH}']//span[normalize-space()='"+ Position + "']");

	}
		public void nonMandatoryEmploymentFields(WebDriver driver,XSSFRow row, XSSFSheet sheet, XSSFCell cell, int colNum, int rows, int r) throws InterruptedException {
		//reporting manager primary
		waitForElementToAppear(1300);
		//performClickOnWebelement("(//span[@id='select_label'])[2]");
		performClickOnWebelement("//button[@id='searchablePrimaryButton']");
		//performClickOnWebelement("(//li[@class='ng-scope'])[6]");
		
	//*******************************************************
		// If we dont want to select any Manager...then pass true else false.
		if(false) {
			performClickOnWebelement("(//input[@id='flexCheckReporter'])[1]");
		}	
		else{
		
		colNum = getColumnName(row, "Reporting Manager (Primary)");
		String ReportingManagerPrimary=iterationAAstring(row, sheet, cell, colNum, rows, r);
		performClickOnWebelement("//li[@ng-repeat='_primary in PRIMARY_REPORTING_MANAGER_DROPDOWN | filter:{EMPLOYEE_NAME : EmploymentInfo.DISPLAY_PRI_TEXT_SEARCH}']//span[normalize-space()='"+ ReportingManagerPrimary + "']");
//		FOR NOW
		waitForElementToAppear(1000);
		//reporting manager secondary
		//performClickOnWebelement("(//span[@id='select_label'])[3]");
		performClickOnWebelement("//button[@id='searchableSecondryButton']");
		colNum = getColumnName(row, "Reporting Manager (Secondary)");
		waitForElementToAppear(750);
		String ReportingManagerSecondary=iterationAAstring(row, sheet, cell, colNum, rows, r);
		//performClickOnWebelement("//span[normalize-space()='"+ ReportingManagerSecondary + "']");
		performClickOnWebelement("//li[@ng-repeat='_secondary in SECONDARY_REPORTING_MANAGER_DROPDOWN | filter:{EMPLOYEE_NAME : EmploymentInfo.DISPLAY_SEC_TEXT_SEARCH}']//span[@class='ng-binding'][normalize-space()='"+ ReportingManagerSecondary + "']");

			waitForElementToAppear(750);
			//li[@ng-repeat='_secondary in SECONDARY_REPORTING_MANAGER_DROPDOWN | filter:{EMPLOYEE_NAME : EmploymentInfo.DISPLAY_SEC_TEXT_SEARCH}']//span[@class='ng-binding'][normalize-space()='Aditya Yaduwanshi']
				
			//  Recently added {{{ Reporting Manager (Secondary 2)  }}}
			//performClickOnWebelement("(//span[@id='select_label'])[4]");
			performClickOnWebelement("//button[@id='searchableTERTIARYButton']");
			colNum = getColumnName(row, "Reporting Manager (Secondary 2)");
			waitForElementToAppear(750);
			String ReportingManagerSecondary2=iterationAAstring(row, sheet, cell, colNum, rows, r);
		performClickOnWebelement("//li[@ng-repeat='TERTIARY in TERTIARY_REPORTING_MANAGER_DROPDOWN | filter:{EMPLOYEE_NAME : EmploymentInfo.DISPLAY_TERTIARY_TEXT_SEARCH}']//span[@class='ng-binding'][normalize-space()='"+ ReportingManagerSecondary2 + "']");
				waitForElementToAppear(750);

		}	
		
		//******************************************************		
		/*    REMOVED BY NASIR SIR PERMANENTLY
		     
	 	colNum = getColumnName(row, "TeamHub Pin");
		///String TeamHubPin=iterationAAstring(row, sheet, cell, colNum, rows, r);
		long TeamHubPin=iterationAAlong(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("(//input[@name='TEAMHUB_PIN'])")).sendKeys(TeamHubPin+"");
		colNum = getColumnName(row, "Clock In / Clock Out Pin");
		long ClockInOut=iterationAAlong(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("(//input[@name='CLOCKIN_CLOCKOUT_PIN'])")).sendKeys(ClockInOut+"");
		         */
		colNum = getColumnName(row, "Source");
		String Source=iterationAAstring(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("(//input[@name='SOURCE'])")).sendKeys(Source);
		colNum = getColumnName(row, "Add Notes for This Employee");
		String AddNotes=iterationAAstring(row, sheet, cell, colNum, rows, r);
		driver.findElement(By.xpath("(//textarea[@name='ADD_NOTES_FOR_THIS_EMPLOYEE'])")).sendKeys(AddNotes);
/*
          Now Section will commented because in wiltons its empty....dated 05Feb2025
  		//section dropdown left	
 
		waitForElementToAppear(750);
		//performClickOnWebelement("(//span[@id='select_label'])[9]");
		performClickOnWebelement("//button[@id='searchablePositionButton']");
		////performClickOnWebelement("(//li[@class='ng-scope'])[22]");
		//String Section="Full-Stack Developer";
		colNum = getColumnName(row, "Section");
		String Section=iterationAAstring(row, sheet, cell, colNum, rows, r);
		performClickOnWebelement("//span[normalize-space()='"+ Section + "']");

								*/ 
	  		//section dropdown left	
//					// As per geraldine email id.
//			waitForElementToAppear(750);
//			performClickOnWebelement("//button[@id='searchablePositionButton']");
//			waitForElementToAppear(750);
//			String Section="REVENUE";
//			
//			performClickOnWebelement("//div[@class=\"dropdown-menu w-100 show\"]//li//span[normalize-space()='"+ Section + "']");

		
		// as per new sophie id...09-may-2025
			waitForElementToAppear(750);
			performClickOnWebelement("//button[@id='searchablePositionButton']");
			colNum = getColumnName(row, "Section");
			waitForElementToAppear(750);
			String section=iterationAAstring(row, sheet, cell, colNum, rows, r);
		// performClickOnWebelement("//div[@class=\"dropdown-menu w-100 show\"]//li//span[normalize-space()="+ section + "]");
		//   //div[@class="dropdown-menu w-100 show"]//li//span[normalize-space()=Expeditor]
		performClickOnWebelement("//div[@class=\"dropdown-menu w-100 show\"]//li//span[normalize-space()='"+ section + "']");
		//System.out.println("//div[@class=\"dropdown-menu w-100 show\"]//li//span[normalize-space()='"+ section + "']");
		//  //div[@class="dropdown-menu w-100 show"]//li//span[normalize-space()='Expeditor']
		waitForElementToAppear(750);
		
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
		performClickOnWebelement("//button[normalize-space()='Save & Continue']");

	}

}
