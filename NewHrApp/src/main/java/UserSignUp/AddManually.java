package UserSignUp;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AddManually {
	public static void main(String[] args) throws InterruptedException, IOException {
		
//PRIMARY DETAILS		
		//for(int i=70;i<74;i++) {
		int i=218;
		
//		String Gender="Male";//female,Male,Do not wish to SPECIFY
//		String Nationality="Bahrain";
//		String Country="Australia";

		
		//Excel file
		String excelFilePath="C:\\Users\\Wenodo\\Downloads\\EmployeeDetails3.xlsx";
		FileInputStream inputstream=new FileInputStream(excelFilePath);
		
		XSSFWorkbook workbook=new XSSFWorkbook(inputstream);
		
		XSSFSheet sheet= workbook.getSheet("Sheet1");
		// or by index also  XSSFSheet sheet1= workbook.getSheetAt(i);
		
		int rows=sheet.getLastRowNum();
		int cols=sheet.getRow(1).getLastCellNum();
		
		//using for loop--1st-row and 2--column
		
		for(int r=5;r<=rows;r++) {
			XSSFRow row=sheet.getRow(r);
			
		//	for(int c=0;c<cols;c++) {
				XSSFCell cell=row.getCell(0);
				String Firstname=cell.getStringCellValue();
			
				
//				switch(cell.getCellType())			
//				{
//				case STRING: System.out.print(cell.getStringCellValue()); break;
//				case NUMERIC: System.out.print(cell.getNumericCellValue()); break;
//				case BOOLEAN: System.out.print(cell.getBooleanCellValue()); break;
//				
//				}//System.out.println("|||");
		//	}
		
		
		
		
		

		
		
		
		
	System.setProperty("webdriver.chrome.driver",
			"C:\\\\Users\\\\Wenodo\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");
//change chromeWebdriver path to this one in below.
	WebDriver driver = new ChromeDriver();
	driver.get("https://testing.wenodo.com/Login");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.manage().window().maximize();
	driver.findElement(By.xpath("/html/body/div/div/div/div[2]/div[3]/div/login/div[2]/input"))
			.sendKeys("robert@anderson.com");
	driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("Demo@123");
	driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
	Thread.sleep(3000);

	driver.findElement(By.xpath("//*[@id=\"24\"]/div[2]/a/span")).click();
	Thread.sleep(3000);
	driver.findElement(By.xpath("//*[@id=\"cssmenu\"]/ul/li[2]/a")).click();

	driver.findElement(By.xpath("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div[1]/div[7]/button")).click();
	driver.findElement(By.xpath("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div[1]/div[7]/ul/li[1]/a")).click();
	
	JavascriptExecutor js = (JavascriptExecutor) driver;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	//DATE OF BIRTH
	//driver.findElement(By.className("dateofbirth")).click();
//	driver.findElement(By.cssSelector("input[placeholder='Select Date / Type here.. ']")).click();
//	driver.findElement(By.xpath("//th[normalize-space()='September 2024']")).click();
//	driver.findElement(By.xpath("//th[normalize-space()='2024']")).click();
//	
//	driver.findElement(By.xpath("//div[@class='datepicker-years']//th[@class='prev'][normalize-space()='«']")).click();	
//	driver.findElement(By.xpath("//div[@class='datepicker-years']//th[@class='prev'][normalize-space()='«']")).click();
//	
//	driver.findElement(By.xpath("(//span[@class='year'][normalize-space()='2000'])[1]")).click();
//	
//	driver.findElement(By.xpath("//span[normalize-space()='Jan']")).click();
//	driver.findElement(By.xpath("//td[@class='highlighted day'][normalize-space()='1']")).click();
	Thread.sleep(500);
	driver.findElement(By.cssSelector("input[placeholder='Select Date / Type here.. ']")).click();
	Thread.sleep(1000);
	XSSFCell cell4=row.getCell(4);
	String DateOfBirth=cell4.getStringCellValue();
	driver.findElement(By.cssSelector("input[placeholder='Select Date / Type here.. ']")).sendKeys(DateOfBirth);//Sep 5,1980
	Thread.sleep(500);

	
	
	driver.findElement(By.name("FIRST_NAME")).sendKeys(Firstname);//"Test Aditya "+i
	driver.findElement(By.name("MIDDLE_NAME")).sendKeys("Automation");
	
	XSSFCell cell1=row.getCell(1);
	String Lastname=cell1.getStringCellValue();
	driver.findElement(By.name("LAST_NAME")).sendKeys(Lastname);//"Automation"

	// Nationality
	driver.findElement(
			By.xpath("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div[1]/div/div[2]/form/div[3]/div[4]/ul/li"))
			.click();
	Thread.sleep(1000);
//	WebElement ele2 = driver.findElement(
//			By.xpath("//*[@id=\"divNewNotifications\"]/li[101]"));
//	js.executeScript("arguments[0].click()", ele2);
	XSSFCell cell2=row.getCell(2);
	String Nationality=cell2.getStringCellValue().trim();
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
			By.xpath("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div[1]/div/div[2]/form/div[3]/div[6]/ul/li/a"))
			.click();
	Thread.sleep(1000);
	XSSFCell cell3=row.getCell(3);
	String Gender=cell3.getStringCellValue();

	if(Gender.equalsIgnoreCase("male")) {
	driver.findElement(By.xpath("//span[normalize-space()='Male']")).click();
	}
	else if(Gender.equalsIgnoreCase("Female")) {
	driver.findElement(By.xpath("//span[normalize-space()='Female']")).click();
	}
	else if(Gender.equalsIgnoreCase("Do not wish to specify")) {
	driver.findElement(By.xpath("//span[normalize-space()='Do not wish to specify']")).click();	
	}
	
	XSSFCell cell6=row.getCell(6);
	long PrimaryPhone=(long) cell6.getNumericCellValue();
System.out.println(PrimaryPhone);
	driver.findElement(By.xpath("//*[@id=\"primaryphone\"]")).sendKeys(PrimaryPhone+"");
	
	XSSFCell cell7=row.getCell(7);
	String Email=cell7.getStringCellValue();
	driver.findElement(By.xpath("//*[@id=\"EMAIL\"]")).sendKeys(Email);//"aditya.yaduwanshi"+i+"@wenodo.com"
	XSSFCell cell8=row.getCell(8);
	String AddressLine1=cell8.getStringCellValue();
	driver.findElement(
			By.xpath("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div[1]/div/div[2]/form/div[6]/div[1]/input"))
			.sendKeys(AddressLine1);
	XSSFCell cell9=row.getCell(9);
	String AddressLine2=cell9.getStringCellValue();
	driver.findElement(
			By.xpath("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div[1]/div/div[2]/form/div[6]/div[2]/input"))
			.sendKeys(AddressLine2);

	
	// Country
	WebElement ele3 = driver.findElement(
			By.xpath("//ul[@ng-class=\"{'error':primaryForm.submitted && primaryForm.COUNTRY_ID.$error.required}\"]//span[@id='select_label']"));
	js.executeScript("arguments[0].click()", ele3);

	Thread.sleep(1000);
//	WebElement ele4 = driver.findElement(
//			By.xpath("//div[@class='row']//ul[@class='nav nav-pills']//li[101]"));
//	js.executeScript("arguments[0].click()", ele4);
	XSSFCell cell10=row.getCell(10);
	String Country=cell10.getStringCellValue().trim();
	for(int n=240;n<=475;n++) {
		WebElement CoIterate=driver.findElement(By.xpath("(//li[@class='ng-scope'])["+n+"]"));
	String CountryIterate=	driver.findElement(By.xpath("(//li[@class='ng-scope'])["+n+"]")).getText();
	
	if(CountryIterate.equalsIgnoreCase(Country)) {
		CoIterate.click();
		break;
		}
	} 
	
	XSSFCell cell11=row.getCell(11);
	String State=cell11.getStringCellValue();	
	Thread.sleep(1000);
	driver.findElement(By.xpath("//input[@name='COUNTY']")).sendKeys(State);//"Madhya Pradesh"

	
	driver.findElement(By.name("CITY")).sendKeys("Bhopal");

	
	
	
//	    ALL COUNTRY CODES
	
	// starts learning fron sp.
			WebElement ele45= driver.findElement(
					  By.xpath("(//div[@title='India (भारत): +91'])[2]"));//1-Pp,2-Sp,3-Pn
						// 	NOW INDEXING CHANGE AFTER CLICK 1,1,1--Pp,Sp,Pn
		    js.executeScript("arguments[0].click()", ele45);
		///html/body/div[6]/ul/li[3]..3
		    Thread.sleep(1000);
		    // WebElement ele46= driver.findElement(
			//		  By.xpath("(//span[@class='iti__country-name'])[2]"));
		    //js.executeScript("arguments[0].click()", ele46);
	// from 2 to 245---seconadary   (//span[@class='iti__country-name'])[2]
		//    String Country="Anguilla";
		    
		    for(int n=2;n<=245;n++) {
		    	
	    	    String LowerCountry=Country.trim().toLowerCase();
		        WebElement CountrySP= driver.findElement(By.xpath("(//span[@class='iti__country-name'])["+n+"]"));
		        String CountrySPname= driver.findElement(By.xpath("(//span[@class='iti__country-name'])["+n+"]")).getText();
			    String LowerCountrySPname=CountrySPname.trim().toLowerCase();

			if(LowerCountrySPname.contains(LowerCountry)) {
				 WebElement ele46= driver.findElement(
						  By.xpath("(//span[@class='iti__country-name'])["+n+"]"));
			    js.executeScript("arguments[0].click()", ele46);

				break;
				}
		    }

	// from 247 to 490 phone no.
		    Thread.sleep(1000);

		    WebElement ele47= driver.findElement(
					  By.xpath("(//div[@title='India (भारत): +91'])[2]"));//1-Pp,2-Sp,3-Pn
		    							// 	NOW INDEXING CHANGE AFTER CLICK 1,1,1--Pp,Sp,Pn
		    js.executeScript("arguments[0].click()", ele47);
		    Thread.sleep(1000);
		   
		    for(int n=247;n<=490;n++) {
		    	
	  	    String LowerCountry=Country.trim().toLowerCase();
		        WebElement CountrySP= driver.findElement(By.xpath("(//span[@class='iti__country-name'])["+n+"]"));
		        String CountrySPname= driver.findElement(By.xpath("(//span[@class='iti__country-name'])["+n+"]")).getText();
			    String LowerCountrySPname=CountrySPname.trim().toLowerCase();

			if(LowerCountrySPname.contains(LowerCountry)) {
				 WebElement ele46= driver.findElement(
						  By.xpath("(//span[@class='iti__country-name'])["+n+"]"));
			    js.executeScript("arguments[0].click()", ele46);

				break;
				}
		    }
		   
			// from 492 to	735 primary phone but after 1sec time.
		    Thread.sleep(1000);

		    WebElement ele48= driver.findElement(
					  By.xpath("(//div[@title='India (भारत): +91'])"));//1-Pp,2-Sp,3-Pn
		    				// 	NOW INDEXING CHANGE AFTER CLICK 1,1,1--Pp,Sp,Pn
		    js.executeScript("arguments[0].click()", ele48);
		    Thread.sleep(1500);
		 //   String Country="Zimbabwe";

		    for(int n=492;n<=735;n++) {
		    	
		    String LowerCountry=Country.trim().toLowerCase();
		        WebElement CountrySP= driver.findElement(By.xpath("(//span[@class='iti__country-name'])["+n+"]"));
		        String CountrySPname= driver.findElement(By.xpath("(//span[@class='iti__country-name'])["+n+"]")).getText();
			    String LowerCountrySPname=CountrySPname.trim().toLowerCase();

			if(LowerCountrySPname.contains(LowerCountry)) {
				 WebElement ele46= driver.findElement(
						  By.xpath("(//span[@class='iti__country-name'])["+n+"]"));
			    js.executeScript("arguments[0].click()", ele46);

				break;
				}
		    }
			
	
	
	
//	 Upload Profile Picture
	 driver.findElement(By.xpath("//input[@class=\"item-img filepreviewprofile\"]")).sendKeys("C:\\\\Users\\\\Wenodo\\\\Downloads\\\\user image.jpg");
	   Thread.sleep(1000);
	  WebElement ele451 =driver.findElement(By.xpath("(//button[normalize-space()='Save Photo'])"));
		   js.executeScript("arguments[0].click()", ele451);
		   
//  NON MANDATORY FIELDS OF Primary details field		   	   
			//	driver.findElement(By.xpath("(//input[@name='KNOWN_AS'])")).sendKeys("HardWorking");
			Thread.sleep(1500);
//		   WebElement ele46 =driver.findElement(By.xpath("(//input[@name='KNOWN_AS'])"));
//			   js.executeScript("arguments[0].value='HardWorking'", ele46);
				driver.findElement(By.xpath("(//input[@name='KNOWN_AS'])")).sendKeys("HardWorking");
//			WebElement ele471 =driver.findElement(By.xpath("(//input[@name='NI_NUMBER'])[1]"));
//			   js.executeScript("arguments[0].value='Adi123'", ele471);
			driver.findElement(By.xpath("(//input[@name='NI_NUMBER'])[1]")).sendKeys("Adi@123");
//				WebElement ele481 =driver.findElement(By.xpath("(//input[@name='TAX_ID'])"));
//			   js.executeScript("arguments[0].value='Adi123'", ele481);
			driver.findElement(By.xpath("(//input[@name='TAX_ID'])")).sendKeys("Adi@123");
//	   WebElement ele49 =driver.findElement(By.xpath("//input[@name='SHARE_CODE']"));
//			   js.executeScript("arguments[0].value='Adi123'", ele49);
			driver.findElement(By.xpath("//input[@name='SHARE_CODE']")).sendKeys("Adi@123");
			Thread.sleep(500);

//			   WebElement ele50 =driver.findElement(By.xpath("//input[@id='secondaryphone']"));
//			   js.executeScript("arguments[0].value='7878787878'", ele50);
			driver.findElement(By.xpath("//input[@id='secondaryphone']")).sendKeys("7878787878");
//		   WebElement ele51 =driver.findElement(By.xpath("//input[@name='EMERGENCY_CONTACT_NAME']"));
//			   js.executeScript("arguments[0].value='Ankit'", ele51);
			driver.findElement(By.xpath("//input[@name='EMERGENCY_CONTACT_NAME']")).sendKeys("Ankit");
//	   WebElement ele52 =driver.findElement(By.xpath("//input[@name='EMERGENCY_CONTACT_RELATION']"));
//			   js.executeScript("arguments[0].value='Brother'", ele52);
			driver.findElement(By.xpath("//input[@name='EMERGENCY_CONTACT_RELATION']")).sendKeys("Brother");
//		   WebElement ele53 =driver.findElement(By.xpath("//input[@name='EMERGENCY_PHONE_NUMBER']"));
					driver.findElement(By.xpath("//input[@name='EMERGENCY_PHONE_NUMBER']")).sendKeys("4545545445");
//	   WebElement ele54 =driver.findElement(By.xpath("//input[@name='POSTAL_CODE']"));
//			   js.executeScript("arguments[0].value='Adi123'", ele54);
			driver.findElement(By.xpath("//input[@name='POSTAL_CODE']")).sendKeys("Adi@123");
			Thread.sleep(500);

//			   WebElement ele55 =driver.findElement(By.xpath("//input[@name='ACCOUNT_HOLDER_NAME']"));
//			   js.executeScript("arguments[0].value='AdiAnkit'", ele55);
				driver.findElement(By.xpath("//input[@name='ACCOUNT_HOLDER_NAME']")).sendKeys("AdiAnkit");
//			   WebElement ele56 =driver.findElement(By.xpath("//input[@name='ACCOUNT_NUMBER']"));
//			   js.executeScript("arguments[0].value='54545454541234'", ele56);
				driver.findElement(By.xpath("//input[@name='ACCOUNT_NUMBER']")).sendKeys("12345678911234");
//			   WebElement ele57 =driver.findElement(By.xpath("//input[@name='SORT_CODE']"));
//			   js.executeScript("arguments[0].value='Adi123'", ele57);
				driver.findElement(By.xpath("//input[@name='SORT_CODE']")).sendKeys("Adi@123");
//			   WebElement ele58 =driver.findElement(By.xpath("//input[@name='BANK_NAME']"));
//			   js.executeScript("arguments[0].value='PNB'", ele58);
				driver.findElement(By.xpath("//input[@name='BANK_NAME']")).sendKeys("PNB");
			   Thread.sleep(500);

			   WebElement ele59 =driver.findElement
					   (By.xpath("//ul[@ng-class=\"{'error':primaryForm.submitted && primaryForm.STUDENT_LOAN_ID.$error.required}\"]//span[@id='select_label']"));
			   js.executeScript("arguments[0].click()", ele59);
			   Thread.sleep(500);
			   WebElement ele60 =driver.findElement
					   (By.xpath("//span[normalize-space()='Plan-1']"));
			   js.executeScript("arguments[0].click()", ele60);
			   Thread.sleep(500);

//			   WebElement ele61 =driver.findElement(By.xpath("//input[@name='STUDENT_LOAN_TYPE']"));
//			   js.executeScript("arguments[0].value='5454545454'", ele61);
				driver.findElement(By.xpath("//input[@name='STUDENT_LOAN_TYPE']")).sendKeys("4343434343");

					   
		   
	//save
	WebElement ele = driver.findElement(
			By.xpath("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div[1]/div/div[2]/div/button[2]"));
	js.executeScript("arguments[0].click()", ele);


		
		
		
	
//EMPLOYMENT INFO
	
//	System.setProperty("webdriver.chrome.driver",
//			"C:\\Users\\Wenodo\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
//	WebDriver driver = new ChromeDriver();
//	driver.get("https://testing.wenodo.com/Hr/HRIndex#!/EmploymentInfo?EMP_ID=95");
//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//	driver.manage().window().maximize();
//	JavascriptExecutor js = (JavascriptExecutor) driver;

//	Thread.sleep(1500);
//	Actions act = new Actions(driver);
//	act.sendKeys(Keys.TAB).build().perform();
//	Thread.sleep(1000);
//	act.sendKeys(Keys.TAB).build().perform();        if select current date.
//	Thread.sleep(750);
//	//act.sendKeys(Keys.TAB).build().perform();
//	//Thread.sleep(750);
//	act.sendKeys(Keys.ENTER).build().perform();

//	Thread.sleep(1500);
//	driver.findElement(By.xpath("//input[@name='HIRING_DATE']")).click();
	Actions act = new Actions(driver);
	Thread.sleep(1500);
	act.sendKeys(Keys.TAB).build().perform();
	Thread.sleep(1000);
	act.sendKeys(Keys.TAB).build().perform();
	Thread.sleep(750);
	driver.findElement(By.xpath("//input[@name='HIRING_DATE']")).sendKeys("Jan 1,2001");//
	Thread.sleep(500);
	
	//termination date
	act.sendKeys(Keys.TAB).build().perform();
	Thread.sleep(750);
	driver.findElement(By.xpath("//input[@name='TERMINATION_DATE']")).sendKeys("Jan 5,2026");//
	Thread.sleep(500);
	
	
	
	XSSFCell cell12=row.getCell(12);
	String AdditionalEmail=cell12.getStringCellValue();
	driver.findElement(By.xpath("//input[@name='ADDITIONAL_CONTACT_EMAIL']")).sendKeys(AdditionalEmail);//"aditya.yaduwanshi10"+i+"@wenodo.com" // "adi"+Email
	
	//hiring date
	//	driver.findElement(By.cssSelector("input[placeholder='Type here..'][name='HIRING_DATE']")).click();
//	Thread.sleep(2000);
//	WebElement ele17 = driver.findElement(
//			By.cssSelector("input[placeholder='Type here..'][name='HIRING_DATE']"));
//	js.executeScript("arguments[0].click()", ele17);
//	Thread.sleep(2000);
//		
	//Thread.sleep(2000);
//	driver.findElement(By.xpath("//div[@class='datepicker-days']//th[@class='next'][normalize-space()='»']")).click();
//	driver.findElement(By.xpath("//div[@class='datepicker-days']//th[@class='next'][normalize-space()='»']")).click();
//	driver.findElement(By.xpath("//div[@class='datepicker-days']//th[@class='next'][normalize-space()='»']")).click();
//	driver.findElement(By.xpath("//td[@class='day'][normalize-space()='2']")).click();
	

	
	//starter declaration
	//driver.findElement(By.xpath("(//span[@id='select_label'])[1]")).click();
	WebElement ele13 = driver.findElement(
			By.xpath("(//span[@id='select_label'])[1]"));
	js.executeScript("arguments[0].click()", ele13);
	//driver.findElement(By.xpath("")).click();
	WebElement ele18 = driver.findElement(
			By.xpath("(//span[contains(text(),'A - This is my first job since 6 April and I have ')])[1]"));
	js.executeScript("arguments[0].click()", ele18);

	
//	driver.findElement(By.xpath("(//span[@id='select_label'])[2]")).click();
//	Thread.sleep(1000);	
//	
//	driver.findElement(By.xpath("(//span[@id='select_label'])[3]")).click();
//	Thread.sleep(2000);	
	
	WebElement ele5 = driver.findElement(
			By.xpath("(//label[normalize-space()='Verified'])[1]"));
	js.executeScript("arguments[0].click()", ele5);
		
	//Schedule		
	WebElement ele6 = driver.findElement(
			By.xpath("(//span[@id='select_label'])[4]"));
	js.executeScript("arguments[0].click()", ele6);
	WebElement ele7 = driver.findElement(
			By.xpath("(//li[contains(@ng-repeat,'_schedule in INCLUDE_IN_SCHEDULE_DROPDOWN')])[1]"));
	js.executeScript("arguments[0].click()", ele7);

	//WorkPatternAllocation
	WebElement ele8 = driver.findElement(
			By.xpath("(//span[@id='select_label'])[5]"));
	js.executeScript("arguments[0].click()", ele8);
	//driver.findElement(By.xpath()).click();
	WebElement ele17 = driver.findElement(
			By.xpath("//span[normalize-space()='Manager']"));
	js.executeScript("arguments[0].click()", ele17);
	
	//site name
	WebElement ele9 = driver.findElement(
			By.xpath("//div[@class='row ng-scope']//div[1]//ul[1]//li[1]//a[1]//span[1]"));
	js.executeScript("arguments[0].click()", ele9);
	//driver.findElement(By.xpath("(//li[@class='ng-scope'])[12]")).click();
	WebElement ele14 = driver.findElement(
			By.xpath("(//li[@class='ng-scope'])[14]"));
	js.executeScript("arguments[0].click()", ele14);
	
	//StartDate
	
	Thread.sleep(1000);
	act.sendKeys(Keys.TAB).build().perform();
	act.sendKeys(Keys.TAB).build().perform();
	act.sendKeys(Keys.TAB).build().perform();
	act.sendKeys(Keys.TAB).build().perform();

	act.sendKeys(Keys.ENTER).build().perform();
	
//			WebElement ele62 = driver.findElement(
//					By.xpath("(//input[@name='START_DATE_0'])"));
//			js.executeScript("arguments[0].click()", ele62);

	//Department
	WebElement ele10 = driver.findElement(
			By.xpath("(//span[@id='select_label'])[7]"));
	js.executeScript("arguments[0].click()", ele10);
	//driver.findElement(By.xpath("(//li[@class='ng-scope'])[14]")).click();
	WebElement ele15 = driver.findElement(
			By.xpath("(//li[@class='ng-scope'])[15]"));
	js.executeScript("arguments[0].click()", ele15);
	
	//position
	WebElement ele11 = driver.findElement(
			By.xpath("(//span[@id='select_label'])[8]"));
	js.executeScript("arguments[0].click()", ele11);
	Thread.sleep(1500);
	//driver.findElement(By.xpath("(//li[@class='ng-scope'])[19]")).click();
	WebElement ele16 = driver.findElement(
			By.xpath("//div[@class='row ng-scope']//div[4]//ul[1]//li[1]//ul[1]//li[5]"));
	js.executeScript("arguments[0].click()", ele16);  //3-developer,4-sales,5-tester.


		
	//WebElement ele17 = driver.findElement(
		//	By.name("HIRING_DATE"));
	//js.executeScript("arguments[0].click()", ele17);
		
//	WebElement ele18 = driver.findElement(
//			By.xpath("(//th[@class='next'][normalize-space()='»'])[1]"));
//	js.executeScript("arguments[0].click()", ele18);
//	WebElement ele19 = driver.findElement(
//			By.xpath("(//th[@class='next'][normalize-space()='»'])[1]"));
//	js.executeScript("arguments[0].click()", ele19);
//	WebElement ele20 = driver.findElement(
//			By.xpath("(//th[@class='next'][normalize-space()='»'])[1]"));
//	js.executeScript("arguments[0].click()", ele20);
//	WebElement ele21 = driver.findElement(
//			By.xpath("/html/body/div[7]/div[1]/table/tbody/tr[5]/td[2]"));
//	js.executeScript("arguments[0].click()", ele21);

// NON MANDATORY FIELDS	
	
	//termination date
//	Thread.sleep(1000);
//	driver.findElement(By.xpath("//input[@name='TERMINATION_DATE']")).click();
//	Thread.sleep(1000);
//	driver.findElement(By.xpath("//input[@name='TERMINATION_DATE']")).sendKeys("Jan 5,2026");//
//	Thread.sleep(500);
	
	//reporting manager primary
	Thread.sleep(1200);
	WebElement ele51 = driver.findElement(
			By.xpath("(//span[@id='select_label'])[2]"));
	js.executeScript("arguments[0].click()", ele51);
	WebElement ele52 = driver.findElement(
			By.xpath("(//li[@class='ng-scope'])[6]"));//5-rameez,6-Aditya
	js.executeScript("arguments[0].click()", ele52);
	Thread.sleep(750);

	//reporting manager secondary
		WebElement ele53 = driver.findElement(
				By.xpath("(//span[@id='select_label'])[3]"));
		js.executeScript("arguments[0].click()", ele53);
		WebElement ele54 = driver.findElement(
				By.xpath("(//li[@class='ng-scope'])[8]")); //7-rameez,8-Aditya
		js.executeScript("arguments[0].click()", ele54);
		Thread.sleep(750);

	driver.findElement(By.xpath("(//input[@name='TEAMHUB_PIN'])")).sendKeys("Adi123");
	driver.findElement(By.xpath("(//input[@name='CLOCKIN_CLOCKOUT_PIN'])")).sendKeys("Adi123");
	driver.findElement(By.xpath("(//input[@name='SOURCE'])")).sendKeys("Wenodo");
	driver.findElement(By.xpath("(//textarea[@name='ADD_NOTES_FOR_THIS_EMPLOYEE'])")).sendKeys("Welcome to Wenodo");

	//section dropdown left	
	Thread.sleep(750);
	//*[@id="pageWrapper"]/div[2]/div[2]/ng-view/div[1]/div/div[2]/form/div[12]/div[5]/ul/li/a
	WebElement ele55 = driver.findElement(
			By.xpath("//a[@aria-expanded='false']//span[@id='select_label']"));
	js.executeScript("arguments[0].click()", ele55);	
	WebElement ele56 = driver.findElement(
			By.xpath("(//li[@class='ng-scope'])[22]"));
	js.executeScript("arguments[0].click()", ele56);	
	
	
	//save
	Thread.sleep(1000);
	WebElement ele12 = driver.findElement(
			By.xpath("//button[normalize-space()='Save & Continue']"));
	js.executeScript("arguments[0].click()", ele12);

//	//driver.findElement(By.xpath("(//li[@class='ng-scope'])[18]")).click();
//	
////	driver.findElement(By.xpath("(//span[@id='select_label'])[9]")).click();
////	Thread.sleep(1000);	
//	
	
		
		
		
// WAGES
		
//		System.setProperty("webdriver.chrome.driver",
//			"C:\\Users\\Wenodo\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
//	WebDriver driver = new ChromeDriver();
//	driver.get("https://testing.wenodo.com/Hr/HRIndex#!/Wages?EMP_ID=129");
//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//	driver.manage().window().maximize();
//	JavascriptExecutor js = (JavascriptExecutor) driver;
		
	//driver.findElement(By.xpath("(//span[@id='select_label'])[1]")).click();
	Thread.sleep(2000);
	//Pay type
	WebElement ele20 = driver.findElement(
			By.xpath("(//span[@id='select_label'])[1]"));
	    js.executeScript("arguments[0].click()", ele20);
	//driver.findElement(By.xpath("//li[@class='ng-scope'])[4]")).click();
	Thread.sleep(750);
	    WebElement ele19 = driver.findElement(
		By.xpath("//li[@class='ng-scope'][3]"));
	    // 1-Salaried 2-Hourly rate,3-Shift rate,4-Daily rate.
    js.executeScript("arguments[0].click()", ele19);
    
    
    //pay schedule
	//driver.findElement(By.xpath("(//span[@id='select_label'])[2]")).click();
	WebElement ele22 = driver.findElement(
			By.xpath("(//span[@id='select_label'])[2]"));
	    js.executeScript("arguments[0].click()", ele22);
	WebElement ele21 = driver.findElement(
			By.xpath("//span[normalize-space()='Aditya Yaduwanshi']"));
	    js.executeScript("arguments[0].click()", ele21);

	  //Hourly rate  
		driver.findElement(By.xpath("//input[@name='HOURLY_RATE0']")).sendKeys("50");
		
			
		// NI Category	
		driver.findElement(By.xpath("(//span[@id='select_label'])[4]")).click();
		// /html/body/div[1]/div[2]/div[2]/ng-view/div[1]/div/div[2]/form/div[2]/div[1]/ul/li/ul/li[5]
		driver.findElement(By.xpath("/html/body/div[1]/div[2]/div[2]/ng-view/div[1]/div/div[2]/form/div[2]/div[1]/ul/li/ul/li[5]")).click();

	
// NON MANDATORY FIELDS	
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//input[@name='TRONC_RATE0'])")).sendKeys("123");
		driver.findElement(By.xpath("(//input[@ng-model='WagesSearch.PENSIONS'])")).sendKeys("30");
		driver.findElement(By.xpath("(//input[@ng-model='WagesSearch.EMPLOYER_NI_PRCNT'])")).sendKeys("40");
		driver.findElement(By.xpath("(//input[@ng-model='WagesSearch.HOLIDAY_ACCRUEL_PRCNT'])")).sendKeys("50");
	
	
		
		
		// save	
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[normalize-space()='Save & Continue']")).click();
		
		
		
		
///// ABSENCES
			
//				System.setProperty("webdriver.chrome.driver",
//						"C:\\Users\\Wenodo\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
//				WebDriver driver = new ChromeDriver();
//				driver.get("https://testing.wenodo.com/Hr/HRIndex#!/EmpAbsences?EMP_ID=143&STEP_NO=2");
//				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//				driver.manage().window().maximize();
//				JavascriptExecutor js = (JavascriptExecutor) driver;
				
			//	driver.findElement(By.xpath("(//span[@id='select_label'])[1]")).click();
			Thread.sleep(2000);
				WebElement ele24 = driver.findElement(
						By.xpath("//a[@ng-class=\"{'disabled':EDIT_MODE}\"]//span[@id='select_label']"));
				    js.executeScript("arguments[0].click()", ele24);
				//    driver.findElement(By.xpath("(//li[@class='ng-scope'])[1]")).click();   
				    WebElement ele25 = driver.findElement(
							By.xpath("(//li[@class='ng-scope'])[1]"));
					    js.executeScript("arguments[0].click()", ele25);
			//Effective date
			driver.findElement(By.className("dateinput")).click();
			Thread.sleep(1000);
			act.sendKeys(Keys.ENTER).build().perform();

	// NON MANDATORY FIELDS
			Thread.sleep(1000);
			driver.findElement(By.xpath("(//input[@name='ACCRUED_0'])")).sendKeys("4");
			driver.findElement(By.xpath("(//input[@name='ADJUSTMENT_0'])")).sendKeys("2");
			driver.findElement(By.xpath("(//input[@name='TAKEN_0'])")).sendKeys("2");
			
			driver.findElement(By.xpath("(//input[@name='AVAILABLE_TILL_DATE_0'])")).sendKeys("5");
			driver.findElement(By.xpath("(//input[@name='BOOKED_0'])")).sendKeys("2");
			driver.findElement(By.xpath("(//input[@name='REMAINING_ANNUAL_BALANCE_0'])")).sendKeys("3");
			Thread.sleep(500);
			driver.findElement(By.xpath("(//input[@name='TOTAL_DAYS_WORKED_0'])")).sendKeys("30");
			driver.findElement(By.xpath("(//input[@name='AVG_HOURS_WORKED_0'])")).sendKeys("9");
			driver.findElement(By.xpath("(//input[@name='AVG_PAY_0'])")).sendKeys("250");

			
			
			// save		
			Thread.sleep(1000);
		    WebElement ele28= driver.findElement(
		    		By.xpath("//button[normalize-space()='Save & Continue']"));
			 js.executeScript("arguments[0].click()", ele28);
						

////  ACCESS
						
				WebElement ele26 = driver.findElement(
						By.xpath("//*[@id=\"select_label\"]"));
			    js.executeScript("arguments[0].click()", ele26);
			    WebElement ele27 = driver.findElement(
						By.xpath("//*[@id=\"divNewNotifications\"]/li[6]"));
			    //6-employee,5-AssistantManager, same for 4,3,2 also.
			    js.executeScript("arguments[0].click()", ele27);
				  
			    //save
			    WebElement ele29 = driver.findElement(
						By.xpath("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div[1]/div/div[2]/div/button[2]"));
			    js.executeScript("arguments[0].click()", ele29);
				   
						    
////  DOCUMENT
			    
	// NON MANDATORY FIELDS
			    
			    //Uploads
			    Thread.sleep(500);
			       driver.findElement(By.xpath("//input[@id='HRM_CONTRACTS']")).sendKeys("C:\\\\Users\\\\Wenodo\\\\Downloads\\\\user image.jpg");
				   Thread.sleep(1000);
//				   WebElement ele55 =driver.findElement(By.xpath("(//button[normalize-space()='Save Photo'])"));
//					   js.executeScript("arguments[0].click()", ele55);
			    
				   driver.findElement(By.xpath("//input[@id='HRM_RTW_DOCUMENTS']")).sendKeys("C:\\\\Users\\\\Wenodo\\\\Downloads\\\\user image.jpg");
				   Thread.sleep(1000);
//				   WebElement ele56 =driver.findElement(By.xpath("(//button[normalize-space()='Save Photo'])"));	
//				   js.executeScript("arguments[0].click()", ele56);		    
			
				   driver.findElement(By.xpath("//input[@id='HRM_ID_PROOF_LICENCE']")).sendKeys("C:\\\\Users\\\\Wenodo\\\\Downloads\\\\user image.jpg");
					   Thread.sleep(1000);
//				   WebElement ele57 =driver.findElement(By.xpath("(//button[normalize-space()='Save Photo'])"));
//				   js.executeScript("arguments[0].click()", ele57);		    
			    
			    // SAVE
			    Thread.sleep(750);
			    WebElement ele30= driver.findElement(
						By.xpath("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div[1]/div/div[2]/div[10]/button[3]"));
			    js.executeScript("arguments[0].click()", ele30);

////  ASSETS
			    
//				System.setProperty("webdriver.chrome.driver",
//						"C:\\Users\\Wenodo\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
//				WebDriver driver = new ChromeDriver();
//				driver.get("https://testing.wenodo.com/Hr/HRIndex#!/Assets?EMP_ID=199");
//				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//				driver.manage().window().maximize();
//				JavascriptExecutor js = (JavascriptExecutor) driver;
//				Actions act=new Actions(driver);
			    
			    Thread.sleep(1000);
			    WebElement ele31= driver.findElement(
						By.xpath("//*[@id=\"select_label\"]"));
			    js.executeScript("arguments[0].click()", ele31);
			    Thread.sleep(750);
			    WebElement ele32= driver.findElement(
						By.xpath("//*[@id=\"divNewNotifications\"]/li[2]"));//2-laptop,3-mobile
			    js.executeScript("arguments[0].click()", ele32);
		  
			    Thread.sleep(750);
//			    WebElement ele33= driver.findElement(
//						By.cssSelector("input[placeholder='Type here..'][name='ISSUE_DATE0']"));
//			    js.executeScript("arguments[0].click()", ele33);
				act.sendKeys(Keys.TAB).build().perform();
			    Thread.sleep(750);
				act.sendKeys(Keys.ENTER).build().perform();
				
			    
			    Thread.sleep(750);
//			    WebElement ele34= driver.findElement(
//						By.xpath("(//input[@name='RETURN_DATE0'])[1]"));
//			    js.executeScript("arguments[0].click()", ele34);
				act.sendKeys(Keys.TAB).build().perform();
			    Thread.sleep(750);
				//act.sendKeys(Keys.ENTER).build().perform();
			       //return date
				driver.findElement(By.xpath("//input[@name='RETURN_DATE0']")).sendKeys("Jan 5,2026");//
				Thread.sleep(500);
			    
			    driver.findElement(By.name("NOTES0")).sendKeys("Laptop and Adapter are provided");
			  
			    
		// NON MANDATORY FIELDS
			    //upload file
			    Thread.sleep(750);
			    driver.findElement(By.xpath("(//input[@id='Asset0'])")).sendKeys("C:\\\\Users\\\\Wenodo\\\\Downloads\\\\user image.jpg");
				   Thread.sleep(1000);
			    
			    //save
			    Thread.sleep(750);				
			    WebElement ele35= driver.findElement(
						By.xpath("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div[1]/div/div[2]/div[2]/button[3]"));
			    js.executeScript("arguments[0].click()", ele35);
	    
//// QUALIFICATION	
//		
//		System.setProperty("webdriver.chrome.driver",
//				"C:\\Users\\Wenodo\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
//		WebDriver driver = new ChromeDriver();
//		driver.get("https://testing.wenodo.com/Hr/HRIndex#!/Qualificaiton?EMP_ID=203");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		driver.manage().window().maximize();
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		Actions act=new Actions(driver);
		
		 Thread.sleep(1000);				
		    WebElement ele36= driver.findElement(
					By.xpath("(//span[@id='select_label'])[1]"));
		    js.executeScript("arguments[0].click()", ele36);
		    WebElement ele37= driver.findElement(
					By.xpath("//li[@class='ng-scope']"));
		    js.executeScript("arguments[0].click()", ele37);
	
			 Thread.sleep(750);				
		    WebElement ele38= driver.findElement(
					By.xpath("(//input[@placeholder='Type here..'])[1]"));
		   // js.executeScript("arguments[0].value='Institution001243'", ele38);
		    //send keys using action class.
		    act.sendKeys(ele38, "Institution").build().perform();
		   
//		    WebElement ele39= driver.findElement(
//					By.xpath("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div[1]/div/div[2]/form/div[2]/div[3]/input"));
//		    js.executeScript("arguments[0].click()", ele39);    
		    Thread.sleep(750);
		 //   act.sendKeys(Keys.TAB).build().perform();
		    act.sendKeys(Keys.TAB).build().perform();
		    Thread.sleep(750);
			act.sendKeys(Keys.ENTER).build().perform();//date when achieved ,present or future date.
		   
		    
			
//		    WebElement ele40= driver.findElement(
//					By.xpath("//*[@id=\"pageWrapper\"]/div[2]/div[2]/ng-view/div[1]/div/div[2]/form/div[2]/div[5]/input"));
//		    js.executeScript("arguments[0].click()", ele40);	
			  Thread.sleep(750);
			    act.sendKeys(Keys.TAB).build().perform();
			    act.sendKeys(Keys.TAB).build().perform();
			    act.sendKeys(Keys.TAB).build().perform();
			    Thread.sleep(750);
			//	act.sendKeys(Keys.ENTER).build().perform();
			    //valid upto date
			    driver.findElement(By.xpath("(//input[@name='VALID_UPTO_DATE0'])")).sendKeys("Jan 5,2026");//
				Thread.sleep(500);
		
		// NON MANDATORY FIELDS
				// upload file
				 Thread.sleep(750);
				  driver.findElement(By.xpath("(//input[@id='certificate0'])")).sendKeys("C:\\\\Users\\\\Wenodo\\\\Downloads\\\\user image.jpg");
				  Thread.sleep(1000);
				
				
				//save
    		WebElement ele40= driver.findElement(
					  By.xpath("//button[normalize-space()='Save & Continue']"));
		    js.executeScript("arguments[0].click()", ele40);	

////   NOTES
		   
		    Thread.sleep(500);
			
    		WebElement ele41= driver.findElement(
					  By.xpath("//div[@class='btn btn-light']"));
		    js.executeScript("arguments[0].click()", ele41);	
			
		    Thread.sleep(1000);
//    		WebElement ele42= driver.findElement(
//					  By.xpath("(//textarea[@placeholder='Type here..'])[1]"));
//			 js.executeScript("arguments[0].value='Employee profile(mandatory fields) file has been completed'", ele42);
		    driver.findElement(By.xpath("(//textarea[@placeholder='Type here..'])[1]")).sendKeys("Employee profile(mandatory fields) file has been completed");
		    
		    
    		WebElement ele43= driver.findElement(
					  By.xpath("(//button[@ng-click='HRM_INS_UPD_EMPLOYEE_NOTES()'])[1]"));
		    js.executeScript("arguments[0].click()", ele43);	
		    Thread.sleep(500);

			WebElement ele44= driver.findElement(
					  By.xpath("(//button[normalize-space()='Save & Continue'])[1]"));
		    js.executeScript("arguments[0].click()", ele44);	

		  
			//System.out.println();
		}
		    
		    
	}
}
