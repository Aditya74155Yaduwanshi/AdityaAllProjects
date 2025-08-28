package Sales;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;

import testingDashboard.UtilityComponentCOVERS;

public class ExcelDailyAndWeeklyFlash extends UtilityComponentCOVERS {

	public ExcelDailyAndWeeklyFlash(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

public static FileInputStream fi;
public static FileOutputStream fo;
public static XSSFWorkbook workbook;
public static XSSFSheet sheet;
public static XSSFRow row;
public static XSSFCell cell;
public static CellStyle style;  
	
		public static void main(String[] args) throws InterruptedException, IOException {
			String path="C:\\Users\\Wenodo\\Downloads\\CompleteExcelDailyAndWeeklyFlash.xlsx";
			String SheetName="Daily and Weekly Flash";
			int rownum;//        just to
			int colnum;//			show names
			String data;//				while calling method.
			
		    System.setProperty("webdriver.chrome.driver",
					"C:\\\\Users\\\\Wenodo\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");	
		   
		    
		//    ChromeOptions options = new ChromeOptions();
		//	   options.addArguments("--headless"); // Run in headless mode
		//       // options.addArguments("--disable-gpu"); // Recommended for Windows
		//			WebDriver driver = new ChromeDriver(options);
		    
		    
		    
		     WebDriver driver=new ChromeDriver();
		driver.get("https://app.wenodo.com");//https://testing.wenodo.com  //https://testing.wenodo.com
		//driver.manage().window().maximize();
		
		//Thread.sleep(1000);
		//
		//Dimension originalSize = driver.manage().window().getSize();
		//driver.manage().window().maximize();
		//System.out.println(originalSize);
		
		
		
		driver.findElement(By.xpath("(//input[@placeholder='E-mail Address'])[1]"))
		.sendKeys("dashboard@stvibes.com");//dashboard@BVCGroup.com  //dashboard@farmgirl.com //dashboard@stvibes.com
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("demo123"); //Demo@123//demo123
		Thread.sleep(500);
		driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
		Thread.sleep(5000);
		
		Dimension originalSize = driver.manage().window().getSize();
		driver.manage().window().maximize();
		System.out.println(originalSize);
		
		
		JavascriptExecutor js =(JavascriptExecutor)driver;
		WebElement ele451 =driver.findElement(By.xpath("(//div[@id='25']//div[1])[1]"));
		js.executeScript("arguments[0].click()", ele451);
		
		
		Thread.sleep(5000);
		try {
		driver.findElement(By.xpath("//i[@class='fa-regular fa-expand-wide']")).click(); //Demo@123//demo123
		}
		catch (Exception e) {
		
		}
			
		System.out.println();
		Thread.sleep(3000);
		Actions actions = new Actions(driver);
		
		
		ExcelDailyAndWeeklyFlash dr=new ExcelDailyAndWeeklyFlash(driver);
		dr.performClickOnWebelement("//li[@class=\"has-sub ng-scope\"]//a[normalize-space()='Sales']");
		Thread.sleep(3000);
		dr.performClickOnWebelement("(//li[contains(@ng-click,'PAGE_MENU_CLICK_Fn(LINE_MENU,HEADER_MENU)')])[3]//a[normalize-space()='Daily & Weekly Flash']");
		Thread.sleep(3000);	
		Thread.sleep(1200);
				
		
	
		//Week      ***********WORKING FINE  value is correct updatring ************
		
		// by default week selected so for now comment it.
		//dr.performClickOnWebelement("(//div[@class='col-auto mobile-none'])//label[1]");
		dr.performClickOnWebelement("(//div[@class='col-auto mobile-none print_pdf_doc'])//label[1]");
		//  1->week  2->month  3->period  4->quarter
				//Date 
				WebElement adi3=driver.findElement(By.xpath("//input[@class='week-picker week-picker-disabled']"));
				actions.click(adi3).build().perform();
					dr.waitForElementToAppear(1500);
					dr.performClickOnWebelement("//th[@class='datepicker-switch' and @colspan='6']");
				dr.waitForElementToAppear(1000);
				dr.performClickOnWebelement("(//th[@class='datepicker-switch' and @colspan='5'])[1]");
				dr.waitForElementToAppear(1000);
				String year="2025";
				dr.waitForElementToAppear(1000);
				dr.performClickOnWebelement("//td[@colspan=\"7\"]//span[normalize-space()='"+year+"']");
				String month="May";
				dr.waitForElementToAppear(1000);
				dr.performClickOnWebelement("//td[@colspan=\"7\"]//span[normalize-space()='"+month+"']");
				dr.waitForElementToAppear(1000);
				String datee ="21";
				// driver.findElement(By.xpath("//input[@id='username'] | //input[@id='email']"));  
				//input[@id='username' or @id='email']        example of OR in xpath

				dr.performClickOnWebelement("//td[@class='day'][normalize-space()='"+datee+"'] | //td[@class='today day'][normalize-space()='"+datee+"']");
				// but for today date its class='today date'
				//     //td[@class='cw'][normalize-space()='9']  for a week in selected month and year.
				dr.waitForElementToAppear(1000);
				actions.sendKeys(Keys.ENTER).perform();
				dr.waitForElementToAppear(1000);
				WebElement adinouse=driver.findElement(By.xpath("(//thead[@class='table-header-fixed'])[1]"));
				actions.moveToElement(adinouse).click().build().perform();
				dr.waitForElementToAppear(2500);		
				
		//    HERE NO NEED
		//		driver.manage().window().setSize(new Dimension(1050, 660));
		//		//Thread.sleep(4000);
		//		Thread.sleep(3500);
		
		
		
		//************************* B A R **************		
			// BAR morning
				
				System.out.println("******************* B A R ************");
				System.out.println();
				
				int r1=12;
				for(int i=3;i<=9;i++) {
					 
					 Thread.sleep(1000);
					 dr.performClickOnWebelement("((//tbody)[1]//tr)["+i+"]");
					 
					 int c1=2;
					 for(int j=1;j<=14;j++) {
							 
							 Thread.sleep(250);
							 String heading=driver.findElement(By.xpath("((//tbody)[1]//tr)["+i+"]//td["+j+"]")).getText();
							System.out.print(heading+"  "); 
							ExcelEnterDataForDailyAndWeeklyFlash(fi, fo, workbook, sheet, row, cell, style, path, SheetName, r1, c1, heading);
							c1++;
					 }
					 	r1++;
						System.out.println();

					  }
			
			
			
					
					// BAR night
					
					int r2=21;
					for(int i=12;i<=18;i++) {
					 
					 Thread.sleep(1000);
					 dr.performClickOnWebelement("((//tbody)[1]//tr)["+i+"]");
					 
					 int c2=2;
					 for(int j=1;j<=14;j++) {
							 
							 Thread.sleep(250);
							 String heading=driver.findElement(By.xpath("((//tbody)[1]//tr)["+i+"]//td["+j+"]")).getText();
							System.out.print(heading+"  "); 		
							ExcelEnterDataForDailyAndWeeklyFlash(fi, fo, workbook, sheet, row, cell, style, path, SheetName, r2, c2, heading);
							c2++;
					 }
					 	r2++;
						System.out.println();

					  }
					
					
					
					
					
					
			//************************* DINING ROOM **************		
					System.out.println("************** DINING ROOM ************");
					System.out.println();
					// DINING ROOM morning
				
					int r3=31;
					for(int i=3;i<=9;i++) {
					 
					 Thread.sleep(1000);
					 dr.performClickOnWebelement("((//tbody)[2]//tr)["+i+"]");

					 int c3=2;
					 for(int j=1;j<=14;j++) {
							 
							 Thread.sleep(250);
							 String heading=driver.findElement(By.xpath("((//tbody)[2]//tr)["+i+"]//td["+j+"]")).getText();
							System.out.print(heading+"  "); 		
							ExcelEnterDataForDailyAndWeeklyFlash(fi, fo, workbook, sheet, row, cell, style, path, SheetName, r3, c3, heading);
							c3++;				
						}
					 	r3++;
						System.out.println();

					  }
			
			
			
					
					// DINING ROOM night
					
					int r4=40;
					for(int i=12;i<=18;i++) {
					 
					 Thread.sleep(1000);
					 dr.performClickOnWebelement("((//tbody)[2]//tr)["+i+"]");
					 
					 int c4=2;
					 for(int j=1;j<=14;j++) {
							 
							 Thread.sleep(250);
							 String heading=driver.findElement(By.xpath("((//tbody)[2]//tr)["+i+"]//td["+j+"]")).getText();
							System.out.print(heading+"  "); 		
							ExcelEnterDataForDailyAndWeeklyFlash(fi, fo, workbook, sheet, row, cell, style, path, SheetName, r4, c4, heading);
							c4++;
					 }
					 	r4++;
						System.out.println();

					  }
					
			
					
					
					
					/////////////************************* PDR **************		
					//************************* Events **************		
					System.out.println("************** Events ************");
					System.out.println();
					// Events  morning
				
					int r5=50;
					for(int i=3;i<=9;i++) {
					 
					 Thread.sleep(1000);
					 dr.performClickOnWebelement("((//tbody)[3]//tr)["+i+"]");

					 int c5=2;
					 for(int j=1;j<=14;j++) {
							 
							 Thread.sleep(250);
							 String heading=driver.findElement(By.xpath("((//tbody)[3]//tr)["+i+"]//td["+j+"]")).getText();
							System.out.print(heading+"  "); 		
							ExcelEnterDataForDailyAndWeeklyFlash(fi, fo, workbook, sheet, row, cell, style, path, SheetName, r5, c5, heading);
							c5++;
						}
					 r5++;	
					 System.out.println();

					  }
			
			
			
					
					// Events  night
					
					int r6=59;
					for(int i=12;i<=18;i++) {
					 
					 Thread.sleep(1000);
					 dr.performClickOnWebelement("((//tbody)[3]//tr)["+i+"]");
					 
					 int c6=2;
					 for(int j=1;j<=14;j++) {
							 
							 Thread.sleep(250);
							 String heading=driver.findElement(By.xpath("((//tbody)[3]//tr)["+i+"]//td["+j+"]")).getText();
							System.out.print(heading+"  "); 		
							ExcelEnterDataForDailyAndWeeklyFlash(fi, fo, workbook, sheet, row, cell, style, path, SheetName, r6, c6, heading);
							c6++;
							}
						r6++;
					 	System.out.println();

					  }
					
					
					///////************************* EVENTS  **************		
					//************************* PDR  **************		
					System.out.println("************** PDR  ************");
					System.out.println();
					// PDR  morning
				
					int r7=69;
					for(int i=3;i<=9;i++) {
					 
					 Thread.sleep(1000);
					 dr.performClickOnWebelement("((//tbody)[4]//tr)["+i+"]");

					 int c7=2;
					 for(int j=1;j<=14;j++) {
							 
							 Thread.sleep(250);
							 String heading=driver.findElement(By.xpath("((//tbody)[4]//tr)["+i+"]//td["+j+"]")).getText();
							System.out.print(heading+"  "); 		
							ExcelEnterDataForDailyAndWeeklyFlash(fi, fo, workbook, sheet, row, cell, style, path, SheetName, r7, c7, heading);
							c7++;
						}
					 	r7++;
						System.out.println();

					  }
			
			
			
					
					// PDR  night
					
					int r8=78;
					for(int i=12;i<=18;i++) {
					 
					 Thread.sleep(1000);
					 dr.performClickOnWebelement("((//tbody)[4]//tr)["+i+"]");
					 
					 int c8=2;
					 for(int j=1;j<=14;j++) {
							 
							 Thread.sleep(250);
							 String heading=driver.findElement(By.xpath("((//tbody)[4]//tr)["+i+"]//td["+j+"]")).getText();
							System.out.print(heading+"  "); 		
							ExcelEnterDataForDailyAndWeeklyFlash(fi, fo, workbook, sheet, row, cell, style, path, SheetName, r8, c8, heading);
							c8++;
						}
					 	r8++;
						System.out.println();

					  }
						
					
			
					
					
					
					
					
					
					dr.waitForElementToAppear(1000);
					WebElement adinouse2=driver.findElement(By.xpath("(//tbody)[5]"));
					actions.moveToElement(adinouse2).click().build().perform();
					dr.waitForElementToAppear(750);
					
					
				// Total food/drinks/wine/others
				System.out.println("Total food/drinks/wine/others");
				System.out.println();
				
				int r9=88;
				for(int i=2;i<=5;i++) {
					 
					 Thread.sleep(1000);
					 dr.performClickOnWebelement("((//tbody)[5]//tr)["+i+"]");
					 
					 int c9=2;
					 for(int j=3;j<=11;j++) {
							 
							 Thread.sleep(250);
							 String heading=driver.findElement(By.xpath("((//tbody)[5]//tr)["+i+"]//td["+j+"]")).getText();
							System.out.print(heading+"  "); 		
							ExcelEnterDataForDailyAndWeeklyFlash(fi, fo, workbook, sheet, row, cell, style, path, SheetName, r9, c9, heading);
							c9++;
						}
					 r9++;	
					 System.out.println();

					  }
				
					
					
			// Total Sales/salesLP/SalesLY		
				System.out.println("Total Sales/salesLP/SalesLY");
				System.out.println();
				
				int r10=93;
				for(int i=2;i<=4;i++) {
					 
					 Thread.sleep(1000);
					 dr.performClickOnWebelement("((//tbody)[6]//tr)["+i+"]");

					 int c10=2;
					 for(int j=3;j<=11;j++) {
							 
							 Thread.sleep(250);
							 String heading=driver.findElement(By.xpath("((//tbody)[6]//tr)["+i+"]//td["+j+"]")).getText();
							System.out.print(heading+"  "); 		
							ExcelEnterDataForDailyAndWeeklyFlash(fi, fo, workbook, sheet, row, cell, style, path, SheetName, r10, c10, heading);
							c10++;
						}
					 r10++;	
					 System.out.println();

					  }
			
			
						
						
						
				// serviceCharge and tips	
				System.out.println("serviceCharge and tips");
				System.out.println();
			
				int r11=96;
				for(int i=2;i<=2;i++) {
						 
						 Thread.sleep(1000);
						 dr.performClickOnWebelement("((//tbody)[7]//tr)["+i+"]");
						 int c11=2;
						 for(int j=3;j<=11;j++) {
								 
								 Thread.sleep(250);
								 String heading=driver.findElement(By.xpath("((//tbody)[7]//tr)["+i+"]//td["+j+"]")).getText();
								System.out.print(heading+"  "); 		
								ExcelEnterDataForDailyAndWeeklyFlash(fi, fo, workbook, sheet, row, cell, style, path, SheetName, r11, c11, heading);
								c11++;
							}
							r11++;
							System.out.println();

						  }
			
							
							
							
				// SPH /Covers(CW)/Covers(LP)/Covers(LY)			
					System.out.println("SPH /Covers(CW)/Covers(LP)/Covers(LY)");
					System.out.println();
					
					int r12=99;
					for(int i=3;i<=6;i++) {  //2 one is blank here
						 
						 Thread.sleep(1000);
						 dr.performClickOnWebelement("((//tbody)[8]//tr)["+i+"]");

						 int c12=2;
						 for(int j=3;j<=11;j++) {
								 
								 Thread.sleep(250);
								 String heading=driver.findElement(By.xpath("((//tbody)[8]//tr)["+i+"]//td["+j+"]")).getText();
								System.out.print(heading+"  "); 		
								ExcelEnterDataForDailyAndWeeklyFlash(fi, fo, workbook, sheet, row, cell, style, path, SheetName, r12, c12, heading);
								c12++;
							}
						 	r12++;
							System.out.println();

						  }
		
		//9April2025
					
					/*
					 (1050, 660)

******************* B A R ************

Food  554  483  426  374  379  0  0  2,216  369  1,847  77.9%  2,468  0  
Drinks  98  67  43  113  62  0  0  384  64  320  13.5%  327  0  
Wine  26  20  64  74  59  0  0  243  40  203  8.5%  785  0  
Others  0  0  0  0  0  0  0  0  0  0  0%  0  0  
Sales  679  570  533  561  500  0  0  2,844  474  2,370  -  4,296  0  
Covers  15  12  12  14  15  0  0  68  0  0  -  92  79  
Spend  45  48  44  40  33  0  0  42  0  0  -  47  0  
Food  709  696  1,435  1,421  1,898  750  0  6,910  1,151  5,758  62.9%  6,123  0  
Drinks  64  190  228  248  303  174  0  1,208  201  1,006  11.0%  775  0  
Wine  450  196  349  529  1,116  235  0  2,875  479  2,396  26.2%  2,417  0  
Others  0  0  0  0  0  0  0  0  0  0  0%  0  0  
Sales  1,224  1,082  2,012  2,198  3,317  1,158  0  10,992  1,832  9,160  -  11,178  0  
Covers  12  13  21  20  18  20  0  104  0  0  -  97  92  
Spend  102  83  96  110  184  58  0  106  0  0  -  115  0  
************** DINING ROOM ************

Food  1,400  4,295  4,516  3,647  2,778  0  0  16,636  2,773  13,863  67.1%  17,187  0  
Drinks  128  510  597  658  286  0  0  2,180  363  1,816  8.8%  1,781  0  
Wine  436  725  1,735  1,397  1,676  0  0  5,969  995  4,974  24.1%  5,053  0  
Others  0  0  0  0  0  0  0  0  0  0  0%  0  0  
Sales  1,964  5,530  6,848  5,702  4,740  0  0  24,784  4,131  20,654  -  28,826  0  
Covers  28  54  65  51  36  0  0  234  0  0  -  308  222  
Spend  70  102  105  112  132  0  0  106  0  0  -  94  0  
Food  5,651  4,966  6,284  6,386  7,207  5,186  0  35,680  5,946  29,734  64.7%  31,909  0  
Drinks  603  1,103  878  612  910  810  0  4,916  819  4,096  8.9%  4,143  0  
Wine  2,044  2,629  2,306  2,722  3,446  1,371  0  14,518  2,420  12,098  26.3%  12,316  0  
Others  0  0  0  0  0  0  0  0  0  0  0%  0  0  
Sales  8,298  8,698  9,467  9,720  11,563  7,367  0  55,114  9,185  45,929  -  58,040  0  
Covers  68  67  88  83  101  83  0  490  0  0  -  514  495  
Spend  122  130  108  117  115  89  0  113  0  0  -  113  0  
************** PDR ************

Food  0  0  0  471  0  0  0  471  78  393  66.1%  712  0  
Drinks  0  0  0  137  0  0  0  137  23  114  19.2%  8  0  
Wine  0  0  0  105  0  0  0  105  18  88  14.7%  362  0  
Others  0  0  0  0  0  0  0  0  0  0  0%  0  0  
Sales  0  0  0  713  0  0  0  713  119  594  -  1,299  0  
Covers  0  0  0  12  0  68  0  80  0  0  -  14  30  
Spend  0  0  0  59  0  0  0  9  0  0  -  93  0  
Food  960  1,440  950  2,200  345  1,385  0  7,280  1,213  6,067  64.4%  5,046  0  
Drinks  118  81  172  134  64  114  0  683  114  569  6.0%  820  0  
Wine  280  773  990  660  102  539  0  3,344  557  2,787  29.6%  2,538  0  
Others  0  0  0  0  0  0  0  0  0  0  0%  0  0  
Sales  1,358  2,294  2,112  2,994  511  2,038  0  11,307  1,884  9,423  -  10,085  0  
Covers  8  12  10  19  5  17  0  71  0  0  -  67  69  
Spend  170  191  211  158  102  120  0  159  0  0  -  151  0  
************** EVENTS  ************

Food  0  0  0  0  0  12,410  0  12,410  2,068  10,342  47.4%  2,200  0  
Drinks  0  0  0  0  0  13,770  0  13,770  2,295  11,475  52.6%  0  0  
Wine  0  0  0  0  0  0  0  0  0  0  0%  1,733  0  
Others  0  0  0  0  0  0  0  0  0  0  0%  0  0  
Sales  0  0  0  0  0  26,180  0  26,180  4,363  21,817  -  4,720  0  
Covers  0  0  0  0  0  0  0  0  0  0  -  0  0  
Spend  0  0  0  0  0  0  0  0  0  0  -  0  0  
Food  0  0  2,040  1,680  0  2,280  0  6,000  1,000  5,000  40.0%  5,600  0  
Drinks  0  0  0  0  0  0  0  0  0  0  0%  51  0  
Wine  0  0  3,060  2,520  0  3,420  0  9,000  1,500  7,500  60.0%  5,100  0  
Others  0  0  0  0  0  0  0  0  0  0  0%  1,967  0  
Sales  0  0  5,100  4,200  0  5,700  0  15,000  2,500  12,500  -  15,261  0  
Covers  0  0  0  0  0  0  0  0  0  0  -  0  0  
Spend  0  0  0  0  0  0  0  0  0  0  -  0  0  
Total food/drinks/wine/others

Total Food  9,274  11,881  15,650  16,179  12,607  22,011  0  87,603  
Total Drinks  1,012  1,952  1,918  1,902  1,625  14,867  0  23,277  
Total Wine  3,236  4,343  8,504  8,007  6,399  5,565  0  36,054  
Total Others  0  0  0  0  0  0  0  0  
Total Sales/salesLP/SalesLY

Total Sales  13,523  18,176  26,072  26,088  20,631  42,443  0  146,934  
Total Sales LP  15,684  21,413  22,029  28,798  18,362  27,419  0  133,704  
Total Sales LY  0  0  0  0  0  0  0  0  
serviceCharge and tips

Service Charge & Tips  2,028  2,726  3,911  3,913  3,095  2,439  0  18,113  
SPH /Covers(CW)/Covers(LP)/Covers(LY)

SPH  103  115  133  131  118  226  0  140  
Covers (CW)  131  158  196  199  175  188  0  1,047  
Covers(LP)  158  183  182  216  162  191  0  1,092  
Covers(LY)  0  123  205  222  209  228  0  987  

					 */
			
		}
}
