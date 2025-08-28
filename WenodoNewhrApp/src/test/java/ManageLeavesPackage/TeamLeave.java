package ManageLeavesPackage;

import java.awt.Desktop.Action;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.internal.invokers.AbstractParallelWorker.Arguments;

import EmployeeAddManuallyFeature.UtilityComponent;
import io.github.bonigarcia.wdm.WebDriverManager;

public class TeamLeave extends UtilityComponent{

	public TeamLeave(WebDriver driver) {
		super(driver);
	}

public static void main(String[] args) throws InterruptedException, IOException {
	
	String excelfilename = "TeamLeave10";
	String excelFilePath = "C:\\Users\\Wenodo\\Downloads\\" + excelfilename + ".xlsx";
	FileInputStream inputstream = new FileInputStream(excelFilePath);
	XSSFWorkbook workbook = new XSSFWorkbook(inputstream);
	XSSFSheet sheet = workbook.getSheet("Sheet1");
	int rows = sheet.getLastRowNum();
	System.out.println(rows);	
	XSSFRow row = sheet.getRow(0);
	XSSFCell cell = null;
	int colNum = -1;
	for (int r = 5; r < 6; r++) {
		
		try {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
	//	WebDriver driver = new EdgeDriver();
		driver.get("https://testing.wenodo.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();	
		TeamLeave mn=new TeamLeave(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;	
		driver.findElement(By.xpath("(//input[@placeholder='E-mail Address'])[1]"))
		.sendKeys("sophie@wiltonsholdings.com");
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("Test123");
		Thread.sleep(500);
		driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
		mn.waitForElementToAppear(3500);
		driver.findElement(By.xpath("//*[@id=\"24\"]/div[2]/a/span")).click();
		mn.waitForElementToAppear(3000);
		mn.waitForElementToAppear(3000);//app slow
		mn.performClickOnWebelement("(//li[@ng-click=\"REDIRECTION_PAGE_Fn('HRM_My_Leaves',24)\"])");
		mn.waitForElementToAppear(1800);
		driver.findElement(By.xpath("//a[normalize-space()='Team Leave']")).click();
		WebElement teamLeave= driver.findElement(By.xpath("//a[normalize-space()='Team Leave']"));
		js.executeScript("arguments[0].click()", teamLeave);
		mn.waitForElementToAppear(2200);
		driver.findElement(By.xpath("//ul[@ng-class=\"{'error':TeamLeaveForm.submitted && TeamLeaveForm.DDL_EMPLOYEE_ID.$error.required}\"]//span[@id='select_label']")).click();
		mn.waitForElementToAppear(1000);
		//String EmpName="Alexander Annan";
		colNum = getColumnName(row, "Employee");
		String Employee=iterationAAstring(row, sheet, cell, colNum, rows, r);
		System.out.println(Employee);
		String EmpName=Employee;	
		driver.findElement(By.xpath("(//input[@class='mb-1 ng-pristine ng-untouched ng-valid ng-empty'])[1]")).sendKeys(EmpName);	
		mn.waitForElementToAppear(1000);//now app slow		
		driver.findElement(By.xpath("//ul[@ng-class=\"{'error':TeamLeaveForm.submitted && TeamLeaveForm.DDL_EMPLOYEE_ID.$error.required}\"]//ul[@id='divNewNotifications']"
				+ "//li//span[normalize-space()='" + EmpName + "']")).click();
		driver.findElement(By.xpath("//ul[@ng-class=\"{'error':TeamLeaveForm.submitted && TeamLeaveForm.BEHAF_OF_ABSENCE_TYPE_ID.$error.required}\"]"
				+ "//a[@class='text-limitations cursor-pointer']")).click();		
		mn.waitForElementToAppear(1000);
		//String AbsenceType="Annual Leave";	
		colNum = getColumnName(row, "Absence Type");
		String AbsenceTypeexcel=iterationAAstring(row, sheet, cell, colNum, rows, r);
		System.out.println(AbsenceTypeexcel);
		String AbsenceType=AbsenceTypeexcel;	
		driver.findElement(By.xpath("//ul[@ng-class=\"{'error':TeamLeaveForm.submitted && TeamLeaveForm.BEHAF_OF_ABSENCE_TYPE_ID.$error.required}\"]"
				+ "//ul[@id='divNewNotifications']//li//span[@class='ng-binding'][normalize-space()='" + AbsenceType + "']")).click();
		mn.waitForElementToAppear(1000);
		driver.findElement(By.xpath("//div[@ng-init='DateInputLoadTeamLeave()']//input[@placeholder='Select Date']")).click();
		mn.waitForElementToAppear(1000);
		driver.findElement(By.xpath("(//th[@colspan='5'])[1]")).click();
		mn.waitForElementToAppear(1000);
		driver.findElement(By.xpath("(//th[@colspan='5'])[2]")).click();
		mn.waitForElementToAppear(1000);
		colNum = getColumnName(row, "StartDateExcel");
		String StartDateExcel=iterationAAstring(row, sheet, cell, colNum, rows, r);
		System.out.println(StartDateExcel);		
		String[] parts = StartDateExcel.split("/");
        String startdateexcel1 =String.valueOf(Integer.parseInt(parts[0])); // Removes leading 0..  //parts[0];
        System.out.println(startdateexcel1);        
        String startmonthexcel = parts[1];
        String startyearexcel = parts[2];		
//		String startyear="2025";
//		String startmonth="Jun";
//		String startdate="28";
        String startyear=startyearexcel;
		String startmonth=startmonthexcel;
		String startdate=startdateexcel1;
		driver.findElement(By.xpath("//div[@class='datepicker datepicker-dropdown dropdown-menu datepicker-orient-left datepicker-orient-bottom']"
				+ "//td[@colspan=\"7\"]//span[normalize-space()='"+startyear+"']")).click();
		mn.waitForElementToAppear(1000);
		driver.findElement(By.xpath("//div[@class='datepicker datepicker-dropdown dropdown-menu datepicker-orient-left datepicker-orient-bottom']"
				+ "//td[@colspan=\"7\"]//span[normalize-space()='"+startmonth+"']")).click();
		mn.waitForElementToAppear(1000);
		int date = Integer.parseInt(startdate);
		if (date >= 21) {
			int size = driver.findElements(By.xpath(
					"(//div[@class='datepicker datepicker-dropdown dropdown-menu datepicker-orient-left datepicker-orient-bottom']//div[@class='datepicker-days']"
							+ "//td[normalize-space()='" + startdate + "'])")).size();
			System.out.println(size);
			if (size > 1) {
				System.out.println("inside if part gya");
				driver.findElement(By.xpath(
						"(//div[@class='datepicker datepicker-dropdown dropdown-menu datepicker-orient-left datepicker-orient-bottom']//div[@class='datepicker-days']"
								+ "//td[normalize-space()='" + startdate + "'])[2]"))
						.click();
			}
			else {
				driver.findElement(By.xpath(
						"(//div[@class='datepicker datepicker-dropdown dropdown-menu datepicker-orient-left datepicker-orient-bottom']//div[@class='datepicker-days']"
								+ "//td[normalize-space()='" + startdate + "'])"))
						.click();
				}
			}
			else {
					driver.findElement(By.xpath(
							"(//div[@class='datepicker datepicker-dropdown dropdown-menu datepicker-orient-left datepicker-orient-bottom']//div[@class='datepicker-days']"
									+ "//td[normalize-space()='" + startdate + "'])"))
							.click();
				}
		String completeStartDate = startdate+startmonth+startyear;
		System.out.println(completeStartDate);	
		colNum = getColumnName(row, "EndDateExcel");
		String EndDateExcel=iterationAAstring(row, sheet, cell, colNum, rows, r);
		System.out.println(EndDateExcel);		
		String[] parts2 = EndDateExcel.split("/");
        String endDateExcel1 =String.valueOf(Integer.parseInt(parts2[0])); // Removes leading 0.. //parts2[0];
        String endtmonthexcel = parts2[1];
        String endyearexcel = parts2[2];  
//	  	String endyear = "2025";
//		String endmonth = "Jun";
//		String enddate = "28";
        String endyear=endyearexcel;
		String endmonth=endtmonthexcel;
		String enddate=endDateExcel1;	
		String completeEndDate = enddate + endmonth + endyear;
		System.out.println(completeEndDate);
		if(completeStartDate.equalsIgnoreCase(completeEndDate))
		{
			}		
		else {		
		driver.findElement(By.xpath("//input[@ng-model='TeamLeaveFormSearch.END_DATE']")).click();
		mn.waitForElementToAppear(1000);
		driver.findElement(By.xpath("(//th[@colspan='5'])[1]")).click();
		mn.waitForElementToAppear(1000);
		driver.findElement(By.xpath("(//th[@colspan='5'])[2]")).click();
		mn.waitForElementToAppear(1000);		
		driver.findElement(By.xpath("//div[@class='datepicker datepicker-dropdown dropdown-menu datepicker-orient-left datepicker-orient-bottom']"
				+ "//td[@colspan=\"7\"]//span[normalize-space()='"+endyear+"']")).click();
		mn.waitForElementToAppear(1000);
		driver.findElement(By.xpath("//div[@class='datepicker datepicker-dropdown dropdown-menu datepicker-orient-left datepicker-orient-bottom']"
				+ "//td[@colspan=\"7\"]//span[normalize-space()='"+endmonth+"']")).click();
		mn.waitForElementToAppear(1000);
		int intEndDate=Integer.parseInt(enddate);
		System.out.println(intEndDate);
		if(intEndDate>=21) {
		int size	=	driver.findElements(By.xpath("(//div[@class='datepicker datepicker-dropdown dropdown-menu datepicker-orient-left datepicker-orient-bottom']//div[@class='datepicker-days']"
						+ "//td[normalize-space()='"+intEndDate+"'])")).size();
			if(size>1) {
				driver.findElement(By.xpath("(//div[@class='datepicker datepicker-dropdown dropdown-menu datepicker-orient-left datepicker-orient-bottom']//div[@class='datepicker-days']"
						+ "//td[normalize-space()='"+intEndDate+"'])[2]")).click();
			}
		}
		else{
			driver.findElement(By.xpath("(//div[@class='datepicker datepicker-dropdown dropdown-menu datepicker-orient-left datepicker-orient-bottom']//div[@class='datepicker-days']"
				+ "//td[normalize-space()='"+intEndDate+"'])")).click();
		   }
		}
		colNum = getColumnName(row, "StartTimeString");
		String StartTimeString=iterationAAstring(row, sheet, cell, colNum, rows, r);
		System.out.println(StartTimeString);
		driver.findElement(By.xpath("//input[@moment-picker=\"TeamLeaveFormSearch.START_TIME\"]")).sendKeys(StartTimeString);//("04:00");
		mn.waitForElementToAppear(500);
		colNum = getColumnName(row, "EndTimeString");
		String EndTimeString=iterationAAstring(row, sheet, cell, colNum, rows, r);
		System.out.println(EndTimeString);
		driver.findElement(By.xpath("//input[@moment-picker=\"TeamLeaveFormSearch.END_TIME\"]")).sendKeys(EndTimeString);
		mn.waitForElementToAppear(500);
		driver.findElement(By.xpath("(//input[@id='TEAM_LEAVE'])[1]")).sendKeys("C:\\Users\\Wenodo\\eclipse-AdiWenodoWorkspace\\WenodoNewhrApp\\src\\test\\java\\ProfilePicFolder\\user image.jpg");
		mn.waitForElementToAppear(500);
		colNum = getColumnName(row, "Reason");
		String Reason=iterationAAstring(row, sheet, cell, colNum, rows, r);
		System.out.println(Reason);
		driver.findElement(By.xpath("(//textarea[@name='REASON'])[1]")).sendKeys(Reason);//("mY Leave");
		mn.waitForElementToAppear(800);
		colNum = getColumnName(row, "Ignore work Pattern");
		String IgnoreworkPattern1=iterationAAstring(row, sheet, cell, colNum, rows, r);
		System.out.println(IgnoreworkPattern1);
		String IgnoreWorkPattern=IgnoreworkPattern1;//"No"; //Yes
		if(IgnoreWorkPattern.equalsIgnoreCase("Yes")) {
			Actions act=new Actions(driver);
            act.click(driver.findElement(By.xpath("(//input[@name='IGNORE_WORK_PATTERN'])[1]"))).build().perform();
		}
		mn.waitForElementToAppear(500);
		js.executeScript("window.scrollBy(0,500)");
		mn.waitForElementToAppear(500);
		mn.performClickOnWebelement("//button[@ng-click='HRM_INS_UPD_LEAVE_REQUESTS_TEAM(2)'][normalize-space()='Submit Now']");		
		mn.waitForElementToAppear(500);
		mn.waitForElementToAppear(500);
		String PromptMessage=driver.findElement(By.xpath("//div[@class='toast-message']")).getText();
		System.out.println(PromptMessage); 
		//Assert.assertEquals(PromptMessage, "Leave request successfully submitted");
				
		}
		catch (Exception e) {
			// TODO: handle exception
		}
	}
  }	
}

