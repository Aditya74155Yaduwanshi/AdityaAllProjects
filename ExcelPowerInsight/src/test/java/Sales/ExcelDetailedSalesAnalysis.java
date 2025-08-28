package Sales;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;

import testingDashboard.UtilityComponentCOVERS;

public class ExcelDetailedSalesAnalysis extends UtilityComponentCOVERS {

	public ExcelDetailedSalesAnalysis(WebDriver driver) {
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
	    
		String path="C:\\Users\\Wenodo\\Downloads\\CompleteExcelDetailedSalesAnalysis.xlsx";
		String SheetName="Detailed Sales Analysis";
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
	
	
	ExcelDetailedSalesAnalysis dr=new ExcelDetailedSalesAnalysis(driver);
	dr.performClickOnWebelement("//li[@class=\"has-sub ng-scope\"]//a[normalize-space()='Sales']");
	Thread.sleep(3000);
	dr.performClickOnWebelement("(//li[contains(@ng-click,'PAGE_MENU_CLICK_Fn(LINE_MENU,HEADER_MENU)')])[2]//a[normalize-space()='Detailed Sales Analysis']");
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
			String year="2025";//2025
			dr.waitForElementToAppear(1000);
			dr.performClickOnWebelement("//td[@colspan=\"7\"]//span[normalize-space()='"+year+"']");
			String month="May";//Apr
			dr.waitForElementToAppear(1000);
			dr.performClickOnWebelement("//td[@colspan=\"7\"]//span[normalize-space()='"+month+"']");
			dr.waitForElementToAppear(1000);
			String datee ="21";//11
			// driver.findElement(By.xpath("//input[@id='username'] | //input[@id='email']"));  
			//input[@id='username' or @id='email']        example of OR in xpath

			dr.performClickOnWebelement("//td[@class='day'][normalize-space()='"+datee+"'] | //td[@class='today day'][normalize-space()='"+datee+"']");
			// but for today date its class='today date'
			//     //td[@class='cw'][normalize-space()='9']  for a week in selected month and year.
			dr.waitForElementToAppear(3500);
	
	
	//driver.manage().window().setSize(originalSize);///(1050, 660)
	driver.manage().window().setSize(new Dimension(1050, 660));
	//Thread.sleep(4000);
	Thread.sleep(3000);
	
	//or    // Set window size to 1024x768
	//Dimension size = new Dimension(1024, 768);
	// driver.manage().window().setSize(size);
	
//	//to change the date for the  "" Weekly Sales by Payment Method "".
	Thread.sleep(1200);
//	Thread.sleep(3000);
//	Thread.sleep(3000);

	
	
	


				System.out.println("*********  Food  *********");

				String headerYTDandpercent1 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"]//span)[1]")).getText();
				//System.out.println(headerYTDandpercent1);
				String ytd1=valueOfYTDfromGraph(headerYTDandpercent1);
				ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,9 , 4, ytd1);
				String percent1=valueOfYTDpercentfromGraph(headerYTDandpercent1);
				ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,10 , 4, percent1);
				//	System.out.println(ytd1);System.out.println(percent1);
				
				WebElement element1 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[1]"));
				 Thread.sleep(1000);
				   actions.moveToElement(element1).click().build().perform();
				
				   Thread.sleep(1000);     
				   actions.moveByOffset(-420, 10).click().build().perform();//370,y->348
				   Thread.sleep(1000);     
		   
				   int a=11;
				   for(int i=1;i<8;i++) {
						//date
						Thread.sleep(350);
						//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
						String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[1]")).getText();
						System.out.println(date);
						//cp
						Thread.sleep(350);
						String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[1]")).getText();
						System.out.println(cp);
						String cplast=dr.lastSpaceOneWord(cp);
						ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,a , 4, cplast);
						//lp
						Thread.sleep(350);
						String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[2]")).getText();
						System.out.println(lp);
						String lplast=dr.lastSpaceOneWord(lp);
						ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,a , 5, lplast);
						//ly
						Thread.sleep(350);
						String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[3]")).getText();
						System.out.println(ly);
						String lylast=dr.lastSpaceOneWord(ly);
						ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,a , 6, lylast);
						a++;
						
						if(i!=7) {
						 Thread.sleep(1000);
						 actions.moveByOffset(137, 0).click().build().perform();	
						 System.out.println(i+"adi");
						}
						
				   }			   
				   
				   
						   

					System.out.println("*********  Drinks  *********");

					String headerYTDandpercent2 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"]//span)[2]")).getText();
					//System.out.println(headerYTDandpercent2);
					String ytd2=valueOfYTDfromGraph(headerYTDandpercent2);
					ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,20 , 4, ytd2);
					String percent2=valueOfYTDpercentfromGraph(headerYTDandpercent2);
					ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,21 , 4, percent2);
					//System.out.println(ytd2);System.out.println(percent2);

					
					 WebElement element2 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[2]"));
					 Thread.sleep(1000);
					   actions.moveToElement(element2).click().build().perform();
					
					   Thread.sleep(1000);     
					   actions.moveByOffset(-420, 10).click().build().perform();//370,y->348
					   Thread.sleep(1000);     
			   
					   int b=22;
					   for(int i=1;i<8;i++) {
							//date
							Thread.sleep(350);
							//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
							String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[2]")).getText();
							System.out.println(date);
							//cp
							Thread.sleep(350);
							String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[4]")).getText();
							System.out.println(cp);
							String cplast=dr.lastSpaceOneWord(cp);
							ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,b , 4, cplast);
							//lp
							Thread.sleep(350);
							String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[5]")).getText();
							System.out.println(lp);
							String lplast=dr.lastSpaceOneWord(lp);
							ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,b , 5, lplast);
							//ly
							Thread.sleep(350);
							String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[6]")).getText();
							System.out.println(ly);
							String lylast=dr.lastSpaceOneWord(ly);
							ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,b , 6, lylast);
							b++;
							
							if(i!=7) {
							 Thread.sleep(1000);
							 actions.moveByOffset(137, 0).click().build().perform();	
							 System.out.println(i+"adi");
							}
							
					   }	
				   
					   
							   
							   

				System.out.println("*********  Wine  *********");

				String headerYTDandpercent3 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"]//span)[3]")).getText();
				//System.out.println(headerYTDandpercent3);
				String ytd3=valueOfYTDfromGraph(headerYTDandpercent3);
				ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,31 , 4, ytd3);
				String percent3=valueOfYTDpercentfromGraph(headerYTDandpercent3);
				ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,32 , 4, percent3);
				//System.out.println(ytd3);System.out.println(percent3);

				
				 WebElement element3 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[3]"));
				 Thread.sleep(1000);
				   actions.moveToElement(element3).click().build().perform();
				
				   Thread.sleep(1000);     
				   actions.moveByOffset(-420, 10).click().build().perform();//370,y->348
				   Thread.sleep(1000);     
				   
				   int c=33;
				   for(int i=1;i<8;i++) {
						//date
						Thread.sleep(350);
						//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
						String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[3]")).getText();
						System.out.println(date);
						//cp
						Thread.sleep(350);
						String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[7]")).getText();
						System.out.println(cp);
						String cplast=dr.lastSpaceOneWord(cp);
						ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,c , 4, cplast);
						//lp
						Thread.sleep(350);
						String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[8]")).getText();
						System.out.println(lp);
						String lplast=dr.lastSpaceOneWord(lp);
						ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,c , 5, lplast);
						//ly
						Thread.sleep(350);
						String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[9]")).getText();
						System.out.println(ly);
						String lylast=dr.lastSpaceOneWord(ly);
						ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,c , 6, lylast);
						c++;
						
						if(i!=7) {
						 Thread.sleep(1000);
						 actions.moveByOffset(137, 0).click().build().perform();	
						 System.out.println(i+"adi");
						}
						
				   }	
				   
				   

					System.out.println("*********  others  *********");

					String headerYTDandpercent4 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"]//span)[4]")).getText();
					//	System.out.println(headerYTDandpercent4);
					String ytd4=valueOfYTDfromGraph(headerYTDandpercent4);
					ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,42 , 4, ytd4);
					String percent4=valueOfYTDpercentfromGraph(headerYTDandpercent4);
					ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,43 , 4, percent4);
					//	System.out.println(ytd4);System.out.println(percent4);

					
					 WebElement element4 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[4]"));
					 Thread.sleep(1000);
					   actions.moveToElement(element4).click().build().perform();
					
					   Thread.sleep(1000);     
					   actions.moveByOffset(-420, 10).click().build().perform();//370,y->348
					   Thread.sleep(1000);     
					   
					   int d=44;
					   for(int i=1;i<8;i++) {
							//date
							Thread.sleep(350);
							//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
							String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[4]")).getText();
							System.out.println(date);
							//cp
							Thread.sleep(350);
							String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[10]")).getText();
							System.out.println(cp);
							String cplast=dr.lastSpaceOneWord(cp);
							ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,d , 4, cplast);
							//lp
							Thread.sleep(350);
							String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[11]")).getText();
							System.out.println(lp);
							String lplast=dr.lastSpaceOneWord(lp);
							ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,d , 5, lplast);
							//ly
							Thread.sleep(350);
							String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[12]")).getText();
							System.out.println(ly);
							String lylast=dr.lastSpaceOneWord(ly);
							ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,d , 6, lylast);
							d++;
							
							if(i!=7) {
							 Thread.sleep(1000);
							 actions.moveByOffset(137, 0).click().build().perform();	
							 System.out.println(i+"adi");
							}
							
					   }	
									   

					System.out.println("*********  Lunch  *********");

					
					String headerYTDandpercent5 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"]//span)[5]")).getText();
					//	System.out.println(headerYTDandpercent5);
					String ytd5=valueOfYTDfromGraph(headerYTDandpercent5);
					ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,53 , 4, ytd5);
					String percent5=valueOfYTDpercentfromGraph(headerYTDandpercent5);
					ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,54 , 4, percent5);
					//	System.out.println(ytd5);System.out.println(percent5);

					
					WebElement element5 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[5]"));
					 Thread.sleep(1000);
					   actions.moveToElement(element5).click().build().perform();
					
					   Thread.sleep(1000);     
					   actions.moveByOffset(-420, 10).click().build().perform();//370,y->348
					   Thread.sleep(1000);     
			   
					   int e=55;
					   for(int i=1;i<8;i++) {
							//date
							Thread.sleep(350);
							//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
							String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[5]")).getText();
							System.out.println(date);
							//cp
							Thread.sleep(350);
							String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[13]")).getText();
							System.out.println(cp);
							String cplast=dr.lastSpaceOneWord(cp);
							ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,e , 4, cplast);
							//lp
							Thread.sleep(350);
							String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[14]")).getText();
							System.out.println(lp);
							String lplast=dr.lastSpaceOneWord(lp);
							ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,e , 5, lplast);
							//ly
							Thread.sleep(350);
							String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[15]")).getText();
							System.out.println(ly);
							String lylast=dr.lastSpaceOneWord(ly);
							ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,e , 6, lylast);
							e++;
							
							if(i!=7) {
							 Thread.sleep(1000);
							 actions.moveByOffset(137, 0).click().build().perform();	
							 System.out.println(i+"adi");
							}
							
					   }	
				   
					   
										   
										   
										   

					System.out.println("*********  Dinner  *********");

					String headerYTDandpercent6 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"]//span)[6]")).getText();
					//	System.out.println(headerYTDandpercent6);
					String ytd6=valueOfYTDfromGraph(headerYTDandpercent6);
					ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,64 , 4, ytd6);
					String percent6=valueOfYTDpercentfromGraph(headerYTDandpercent6);
					ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,65 , 4, percent6);
					//	System.out.println(ytd6);System.out.println(percent6);

					
					 WebElement element6 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[6]"));
					 Thread.sleep(1000);
					   actions.moveToElement(element6).click().build().perform();
					
					   Thread.sleep(1000);     
					   actions.moveByOffset(-420, 10).click().build().perform();//370,y->348
					   Thread.sleep(1000);     
					   
					   int f=66;
					   for(int i=1;i<8;i++) {
							//date
							Thread.sleep(350);
							//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
							String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[6]")).getText();
							System.out.println(date);
							//cp
							Thread.sleep(350);
							String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[16]")).getText();
							System.out.println(cp);
							String cplast=dr.lastSpaceOneWord(cp);
							ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,f , 4, cplast);
							//lp
							Thread.sleep(350);
							String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[17]")).getText();
							System.out.println(lp);
							String lplast=dr.lastSpaceOneWord(lp);
							ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,f , 5, lplast);
							//ly
							Thread.sleep(350);
							String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[18]")).getText();
							System.out.println(ly);
							String lylast=dr.lastSpaceOneWord(ly);
							ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,f , 6, lylast);
							f++;
							
							if(i!=7) {
							 Thread.sleep(1000);
							 actions.moveByOffset(137, 0).click().build().perform();	
							 System.out.println(i+"adi");
							}
							
					   }	
				   
					   
					   
					   
System.out.println("*********   Weekly Sales by Payment Method  *********");



// by Flip view
JavascriptExecutor js1 = (JavascriptExecutor) driver;
js1.executeScript("window.scrollTo(0, document.body.scrollHeight);");   
Thread.sleep(1000);
Thread.sleep(1000);
Thread.sleep(1000);
System.out.println("click");
WebElement FlipView=driver.findElement(By.xpath("//div[@class='col-xxl-12 col-ed-12 col-xl-12 box-col-4']//button[@type='button']//i"));
Actions act=new Actions(driver);
act.click(FlipView);
Thread.sleep(3000);
js.executeScript("arguments[0].click();", FlipView);

Thread.sleep(1000);
System.out.println("click");

//table[@class='table table-hover consolidated-table']//tbody//tr
int Paymentsize=driver.findElements(By.xpath("//table[@class='table table-hover consolidated-table']//tbody//tr")).size();

//for(int i=1;i<=8;i++) {
//System.out.println(driver.findElement(By.xpath("//table[@class='table table-hover consolidated-table']//thead//tr//th["+i+1+"]")).getText());	
//Thread.sleep(1000);

System.out.println(Paymentsize);

	int ex1=132;

for(int j=1;j<=Paymentsize;j++) {

	int ex2=0;
for(int k=1;k<=8;k++) {
Thread.sleep(500);


//System.out.println(driver.findElement(By.xpath("//table[@class='table table-hover consolidated-table']//tbody//tr["+j+"]//td["+k+"]")).getText());	
String paymentvalue=driver.findElement(By.xpath("//table[@class='table table-hover consolidated-table']//tbody//tr["+j+"]//td["+k+"]")).getText();
System.out.println(paymentvalue);
ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,ex1 , ex2, paymentvalue);
//.out.println("loop");
	ex2++;
	
}
	ex1++;
}	

// for total value of Weekly Sales by Payment Method.


//// by Flip view    if omly wants total.
//JavascriptExecutor js1 = (JavascriptExecutor) driver;
//js1.executeScript("window.scrollTo(0, document.body.scrollHeight);");   
//Thread.sleep(1000);
//Thread.sleep(1000);
//WebElement FlipView=driver.findElement(By.xpath("//div[@class='col-xxl-12 col-ed-12 col-xl-12 box-col-4']//button[@type='button']//i"));
//Actions act=new Actions(driver);
//act.click(FlipView);
//Thread.sleep(3000);
//js.executeScript("arguments[0].click();", FlipView);

System.out.println();
int ex3=0;
for(int l=1;l<=8;l++) {
Thread.sleep(500);
//System.out.println(driver.findElement(By.xpath("(//tfoot[@class='t-footer']//td)["+l+"]")).getText());	
String totalvalue=driver.findElement(By.xpath("(//tfoot[@class='t-footer']//td)["+l+"]")).getText();
System.out.println(totalvalue);
ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,ex1 , ex3, totalvalue);
//.out.println("loop");
ex3++;
}

			   
					   
					   
					   
					   
					   
					   
					   
					   
					   
					   
					   
					   
					   
					System.out.println("*********  2nd Others(or may be Bar)  *********");

					String headerYTDandpercent7 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"]//span)[7]")).getText();
					//	System.out.println(headerYTDandpercent7);
					String ytd7=valueOfYTDfromGraph(headerYTDandpercent7);
					ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,77 , 4, ytd7);
					String percent7=valueOfYTDpercentfromGraph(headerYTDandpercent7);
					ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,78 , 4, percent7);
					//	System.out.println(ytd7);System.out.println(percent7);

	 WebElement element67 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[7]"));
	 Thread.sleep(1000);
	   actions.moveToElement(element67).click().build().perform();
	
	   Thread.sleep(1000);     
	   actions.moveByOffset(-420, 10).click().build().perform();//370,y->348
	   Thread.sleep(1000);     

	   int g=79;
	   for(int i=1;i<8;i++) {
			//date
			Thread.sleep(350);
			//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
			String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[7]")).getText();
			System.out.println(date);
			//cp
			Thread.sleep(350);
			String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[19]")).getText();
			System.out.println(cp);
			String cplast=dr.lastSpaceOneWord(cp);
			ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,g , 4, cplast);
			//lp
			Thread.sleep(350);
			String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[20]")).getText();
			System.out.println(lp);
			String lplast=dr.lastSpaceOneWord(lp);
			ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,g , 5, lplast);
			//ly
			Thread.sleep(350);
			String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[21]")).getText();
			System.out.println(ly);
			String lylast=dr.lastSpaceOneWord(ly);
			ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,g , 6, lylast);
			g++;
			
			if(i!=7) {
			 Thread.sleep(1000);
			 actions.moveByOffset(137, 0).click().build().perform();	
			 System.out.println(i+"adi");
			}
			
	   }	
   							   
				   
				   

					System.out.println("*********  Bar(or may be Dining room)  *********");

					String headerYTDandpercent8 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"]//span)[8]")).getText();
					//	System.out.println(headerYTDandpercent8);
					String ytd8=valueOfYTDfromGraph(headerYTDandpercent8);
					ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,88 , 4, ytd8);
					String percent8=valueOfYTDpercentfromGraph(headerYTDandpercent8);
					ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,89 , 4, percent8);
					//	System.out.println(ytd8);System.out.println(percent8);
					
					
					 WebElement element7 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[8]"));
					 Thread.sleep(1000);
					   actions.moveToElement(element7).click().build().perform();
					
					   Thread.sleep(1000);     
					   actions.moveByOffset(-420, 10).click().build().perform();//370,y->348
					   Thread.sleep(1000);     
			   
					   int h=90;
					   for(int i=1;i<8;i++) {
							//date
							Thread.sleep(350);
							//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
							String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText();
							System.out.println(date);
							//cp
							Thread.sleep(350);
							String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[22]")).getText();
							System.out.println(cp);
							String cplast=dr.lastSpaceOneWord(cp);
							ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,h , 4, cplast);
							//lp
							Thread.sleep(350);
							String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[23]")).getText();
							System.out.println(lp);
							String lplast=dr.lastSpaceOneWord(lp);
							ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,h , 5, lplast);
							//ly
							Thread.sleep(350);
							String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[24]")).getText();
							System.out.println(ly);
							String lylast=dr.lastSpaceOneWord(ly);
							ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,h , 6, lylast);
							h++;
							
							if(i!=7) {
							 Thread.sleep(1000);
							 actions.moveByOffset(137, 0).click().build().perform();	
							 System.out.println(i+"adi");
							}
							
					   }	
					   
					   
												   
												   

					System.out.println("*********  Dining Room (or may be events) *********");

					
					String headerYTDandpercent9 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"]//span)[9]")).getText();
					//	System.out.println(headerYTDandpercent9);
					String ytd9=valueOfYTDfromGraph(headerYTDandpercent9);
					ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,99 , 4, ytd9);
					String percent9=valueOfYTDpercentfromGraph(headerYTDandpercent9);
					ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,100 , 4, percent9);
					//	System.out.println(ytd9);System.out.println(percent9);
					
					
					 WebElement element8 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[9]"));
					 Thread.sleep(1000);
					   actions.moveToElement(element8).click().build().perform();
					
					   Thread.sleep(1000);     
					   actions.moveByOffset(-420, 10).click().build().perform();//370,y->348
					   Thread.sleep(1000);     
			   
					   int m=101;
					   for(int i=1;i<8;i++) {
							//date
							Thread.sleep(350);
							//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
							String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[9]")).getText();
							System.out.println(date);
							//cp
							Thread.sleep(350);
							String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[25]")).getText();
							System.out.println(cp);
							String cplast=dr.lastSpaceOneWord(cp);
							ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,m , 4, cplast);
							//lp
							Thread.sleep(350);
							String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[26]")).getText();
							System.out.println(lp);
							String lplast=dr.lastSpaceOneWord(lp);
							ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,m , 5, lplast);
							//ly
							Thread.sleep(350);
							String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[27]")).getText();
							System.out.println(ly);
							String lylast=dr.lastSpaceOneWord(ly);
							ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,m , 6, lylast);
							m++;
							
							if(i!=7) {
							 Thread.sleep(1000);
							 actions.moveByOffset(137, 0).click().build().perform();	
							 System.out.println(i+"adi");
							}
							
					   }													   
//													   
						// on 26May2025							   
					   System.out.println("*********  Events(or may be pdr)  *********");

					   String headerYTDandpercent10 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"]//span)[10]")).getText();
						System.out.println(headerYTDandpercent10);
						String ytd10=valueOfYTDfromGraph(headerYTDandpercent10);
						ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,110 , 4, ytd10);
						String percent10=valueOfYTDpercentfromGraph(headerYTDandpercent10);
						ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,111 , 4, percent10);
						//	System.out.println(ytd10);System.out.println(percent10);

						 WebElement element9 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[10]"));
						 Thread.sleep(1000);
						   actions.moveToElement(element9).click().build().perform();
						
						   Thread.sleep(1000);     
						   actions.moveByOffset(-420, 10).click().build().perform();//370,y->348
						   Thread.sleep(1000);     
				   
						   int o=112;
						   for(int i=1;i<8;i++) {
								//date
								Thread.sleep(350);
								String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[10]")).getText();
								System.out.println(date);
								//cp
								Thread.sleep(350);
								String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[28]")).getText();
								System.out.println(cp);
								String cplast=dr.lastSpaceOneWord(cp);
								ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,o , 4, cplast);
								//lp
								Thread.sleep(350);
								String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[29]")).getText();
								System.out.println(lp);
								String lplast=dr.lastSpaceOneWord(lp);
								ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,o , 5, lplast);
								//ly
								Thread.sleep(350);
								String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[30]")).getText();
								System.out.println(ly);
								String lylast=dr.lastSpaceOneWord(ly);
								ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,o , 6, lylast);
								o++;
								
								if(i!=7) {
								 Thread.sleep(1000);
								 actions.moveByOffset(137, 0).click().build().perform();	
								 System.out.println(i+"adi");
								}
								
						   }							   

			try{			   
					// on 26May2025							   
				   System.out.println("*********  pdr(or may be 2nd others)  *********");

				   String headerYTDandpercent11 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"]//span)[11]")).getText();
				   //	System.out.println(headerYTDandpercent11);
					String ytd11=valueOfYTDfromGraph(headerYTDandpercent11);
					ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,121 , 4, ytd11);
					String percent11=valueOfYTDpercentfromGraph(headerYTDandpercent11);
					ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,122 , 4, percent11);
					//	System.out.println(ytd11);System.out.println(percent11);

					 WebElement element10 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[11]"));
					 Thread.sleep(1000);
					   actions.moveToElement(element10).click().build().perform();
					
					   Thread.sleep(1000);     
					   actions.moveByOffset(-420, 10).click().build().perform();//370,y->348
					   Thread.sleep(1000);     
			   
					   int p=123;
					   for(int i=1;i<8;i++) {
							//date
							Thread.sleep(350);
							String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[11]")).getText();
							System.out.println(date);
							//cp
							Thread.sleep(350);
							String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[31]")).getText();
							System.out.println(cp);
							String cplast=dr.lastSpaceOneWord(cp);
							ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,p , 4, cplast);
							//lp
							Thread.sleep(350);
							String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[32]")).getText();
							System.out.println(lp);
							String lplast=dr.lastSpaceOneWord(lp);
							ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,p , 5, lplast);
							//ly
							Thread.sleep(350);
							String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[33]")).getText();
							System.out.println(ly);
							String lylast=dr.lastSpaceOneWord(ly);
							ExcelEnterDataForDetailedSalesAnalysis(fi, fo, workbook, sheet, row, cell, style, path, SheetName,p , 6, lylast);
							p++;
							
							if(i!=7) {
							 Thread.sleep(1000);
							 actions.moveByOffset(137, 0).click().build().perform();	
							 System.out.println(i+"adi");
							}
							
					   }							   
			}
		
			catch (Exception e2) {
				// TODO: handle exception
				System.out.println("In the current date we dont have graph ***2nd others***");
			}
				
			
						   
						   
	
		
//		}
		
	}
	
	
}
