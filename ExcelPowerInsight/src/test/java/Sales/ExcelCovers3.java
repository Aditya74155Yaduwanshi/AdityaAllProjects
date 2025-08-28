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

public class ExcelCovers3 extends UtilityComponentCOVERS{

	public ExcelCovers3(WebDriver driver) {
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
		
		String path="C:\\Users\\Wenodo\\Downloads\\CompleteExcelCovers.xlsx";
		String SheetName="Covers";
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
	
	
	ExcelCovers3 dr=new ExcelCovers3(driver);
dr.performClickOnWebelement("//li[@class=\"has-sub ng-scope\"]//a[normalize-space()='Sales']");
Thread.sleep(3000);
dr.performClickOnWebelement("//li[@ng-click=\"PAGE_MENU_CLICK_Fn(LINE_MENU,HEADER_MENU)\"][4]//a[normalize-space()='Covers']");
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
		String month="May";//Mar(12graphs) //May(14 graphs)
		dr.waitForElementToAppear(1000);
		dr.performClickOnWebelement("//td[@colspan=\"7\"]//span[normalize-space()='"+month+"']");
		dr.waitForElementToAppear(1000);
		String datee ="15";//9  //15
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
//	Thread.sleep(3000);	
	Thread.sleep(1200);	
//	Thread.sleep(3000);	
//	Thread.sleep(3000);	
//	
		
	
	
	
	int noOfGraphs=driver.findElements(By.xpath("//h6[@class='font-primary ng-binding']")).size();
	System.out.println(noOfGraphs);
	

	if (noOfGraphs==12)
	
	{
	
	System.out.println("*********  Private Dining Room  *********");

	String headerMTDandYTD1 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"])[1]")).getText();
	//System.out.println(headerYTDandpercent2);
	String mtd1=valueOfYTDfromGraph(headerMTDandYTD1);
	ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,18 , 4, mtd1);
	String ytd1=valueOfYTDpercentfromGraph(headerMTDandYTD1);
	ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,19 , 4, ytd1);
	
	
	
	
	 WebElement element1 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[1]"));
	 Thread.sleep(1000);
	   actions.moveToElement(element1).click().build().perform();
	
	   Thread.sleep(1000);     
	   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
	   Thread.sleep(1000);     

	   int b=20;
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
			ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,b , 4, cplast);
			//lp
			Thread.sleep(350);
			String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[2]")).getText();
			System.out.println(lp);
			String lplast=dr.lastSpaceOneWord(lp);
			ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,b , 5, lplast);
			//ly
			Thread.sleep(350);
			String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[3]")).getText();
			System.out.println(ly);
			String lylast=dr.lastSpaceOneWord(ly);
			ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,b , 6, lylast);
			b++;
			
			if(i!=7) {
			 Thread.sleep(1000);
			 actions.moveByOffset(134, 0).click().build().perform();	
			 System.out.println(i+"adi");
			}
			
	   }	
   
		
	   System.out.println("********* Terrace  *********");
	  
	   String headerMTDandYTD2 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"])[2]")).getText();
		//System.out.println(headerYTDandpercent2);
		String mtd2=valueOfYTDfromGraph(headerMTDandYTD2);
		ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,29 , 4, mtd2);
		String ytd2=valueOfYTDpercentfromGraph(headerMTDandYTD2);
		ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,30 , 4, ytd2);
	      
	   
	   WebElement element2 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[2]"));
		 Thread.sleep(1000);
		   actions.moveToElement(element2).click().build().perform();
		
		   Thread.sleep(1000);     
		   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
		   Thread.sleep(1000);     

		   int c=31;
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
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,c , 4, cplast);
					//lp
				Thread.sleep(350);
				String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[5]")).getText();
				System.out.println(lp);
				String lplast=dr.lastSpaceOneWord(lp);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,c , 5, lplast);
				//ly
				Thread.sleep(350);
				String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[6]")).getText();
				System.out.println(ly);
				String lylast=dr.lastSpaceOneWord(ly);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,c , 6, lylast);
				c++;
				
				if(i!=7) {
				 Thread.sleep(1000);
				 actions.moveByOffset(134, 0).click().build().perform();	
				 System.out.println(i+"adi");
				}
				
		   }	
				   
		   System.out.println("*********  The Bar  *********");
		
		   String headerMTDandYTD3 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"])[3]")).getText();
			//System.out.println(headerYTDandpercent2);
			String mtd3=valueOfYTDfromGraph(headerMTDandYTD3);
			ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,40 , 4, mtd3);
			String ytd3=valueOfYTDpercentfromGraph(headerMTDandYTD3);
			ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,41 , 4, ytd3);
			
		   
		   
		   
		   WebElement element3 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[3]"));
			 Thread.sleep(1000);
			   actions.moveToElement(element3).click().build().perform();
			
			   Thread.sleep(1000);     
			   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
			   Thread.sleep(1000);     

			   int d=42;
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
					ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,d , 4, cplast);
					//lp
					Thread.sleep(350);
					String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[8]")).getText();
					System.out.println(lp);
					String lplast=dr.lastSpaceOneWord(lp);
					ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,d , 5, lplast);
					//ly
					Thread.sleep(350);
					String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[9]")).getText();
					System.out.println(ly);
					String lylast=dr.lastSpaceOneWord(ly);
					ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,d , 6, lylast);
					d++;
					
					if(i!=7) {
					 Thread.sleep(1000);
					 actions.moveByOffset(134, 0).click().build().perform();	
					 System.out.println(i+"adi");
					}
					
			   }	
			
			   System.out.println("*********  The Dining Room  *********");
			 
			   String headerMTDandYTD4 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"])[4]")).getText();
				//System.out.println(headerYTDandpercent2);
				String mtd4=valueOfYTDfromGraph(headerMTDandYTD4);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,51 , 4, mtd4);
				String ytd4=valueOfYTDpercentfromGraph(headerMTDandYTD4);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,52 , 4, ytd4);
				
			   
			   
			   WebElement element4 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[4]"));
				 Thread.sleep(1000);
				   actions.moveToElement(element4).click().build().perform();
				
				   Thread.sleep(1000);     
				   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
				   Thread.sleep(1000);     

				   int e=53;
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
						ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,e , 4, cplast);
						//lp
						Thread.sleep(350);
						String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[11]")).getText();
						System.out.println(lp);
						String lplast=dr.lastSpaceOneWord(lp);
						ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,e , 5, lplast);
						//ly
						Thread.sleep(350);
						String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[12]")).getText();
						System.out.println(ly);
						String lylast=dr.lastSpaceOneWord(ly);
						ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,e , 6, lylast);
						e++;
						
						if(i!=7) {
						 Thread.sleep(1000);
						 actions.moveByOffset(134, 0).click().build().perform();	
						 System.out.println(i+"adi");
						}
						
				   }	
				
				   
				   
				   
				   System.out.println("*********  Lunch  *********");
				
				   
				   String headerMTDandYTD5= driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"])[5]")).getText();
					//System.out.println(headerYTDandpercent2);
					String mtd5=valueOfYTDfromGraph(headerMTDandYTD5);
					ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,64 , 4, mtd5);
					String ytd5=valueOfYTDpercentfromGraph(headerMTDandYTD5);
					ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,65 , 4, ytd5);
					
				   
				   
				   
				   WebElement element5 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[5]"));
					 Thread.sleep(1000);
					   actions.moveToElement(element5).click().build().perform();
					
					   Thread.sleep(1000);     
					   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
					   Thread.sleep(1000);     

					   int f=66;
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
							ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,f , 4, cplast);
							//lp
							Thread.sleep(350);
							String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[14]")).getText();
							System.out.println(lp);
							String lplast=dr.lastSpaceOneWord(lp);
							ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,f , 5, lplast);
							//ly
							Thread.sleep(350);
							String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[15]")).getText();
							System.out.println(ly);
							String lylast=dr.lastSpaceOneWord(ly);
							ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,f , 6, lylast);
							f++;
							
							if(i!=7) {
							 Thread.sleep(1000);
							 actions.moveByOffset(134, 0).click().build().perform();	
							 System.out.println(i+"adi");
							}
							
					   }	
					
					
					   
					   System.out.println("*********  Dinner  *********");
					 
					   String headerMTDandYTD6 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"])[6]")).getText();
						//System.out.println(headerYTDandpercent2);
						String mtd6=valueOfYTDfromGraph(headerMTDandYTD6);
						ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,75 , 4, mtd6);
						String ytd6=valueOfYTDpercentfromGraph(headerMTDandYTD6);
						ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,76 , 4, ytd6);
						
					   
					   
					   WebElement element6 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[6]"));
						 Thread.sleep(1000);
						   actions.moveToElement(element6).click().build().perform();
						
						   Thread.sleep(1000);     
						   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
						   Thread.sleep(1000);     

						   int g=77;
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
								ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,g , 4, cplast);
								//lp
								Thread.sleep(350);
								String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[17]")).getText();
								System.out.println(lp);
								String lplast=dr.lastSpaceOneWord(lp);
								ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,g , 5, lplast);
								//ly
								Thread.sleep(350);
								String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[18]")).getText();
								System.out.println(ly);
								String lylast=dr.lastSpaceOneWord(ly);
								ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,g , 6, lylast);
								g++;
								
								if(i!=7) {
								 Thread.sleep(1000);
								 actions.moveByOffset(134, 0).click().build().perform();	
								 System.out.println(i+"adi");
								}
								
						   }	
						
			
	  Thread.sleep(1500);
		  js.executeScript("window.scrollBy(0,500)");						
		  Thread.sleep(2000);

//				****************************************************<<<<<<<<<<<<<<<<.
				
				//           RESERVATIUON BY SOURCE       
																//(100% Working correctly fetching all details)

					
				//indexing change according to data loads.	
				//////// WebElement elementTTT = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[8]"));
					Thread.sleep(1000);				   
				   int ReservationbysourceBOOKING = driver.findElements(By.xpath("//*[name()='g'][@class=\"apexcharts-series\"][@seriesName=\"Booking\"]//*[name()='path']")).size();
				  // int ReservationbysourceBOOKING = driver.findElements(By.xpath("((//*[name()='g'][@class=\"apexcharts-series\"])[19]//*[name()='path'])")).size();

				   
				   System.out.println(ReservationbysourceBOOKING);//however this always come 7 we hardcode it.
					   
				   int h=169;
					for(int i=1;i<=ReservationbysourceBOOKING;i++)		{
						Thread.sleep(1000);
						WebElement adi4=driver.findElement(By.xpath("//*[name()='g'][@class=\"apexcharts-series\"][@seriesName=\"Booking\"]//*[name()='path']["+i+"]"));
						//WebElement adi4=driver.findElement(By.xpath("((//*[name()='g'][@class=\"apexcharts-series\"])[19]//*[name()='path'])["+i+"]"));
						actions.moveToElement(adi4).build().perform();
						
						//dr.performClickOnWebelement("//*[name()='g'][@class=\"apexcharts-series\"][@seriesName=\"Booking\"]//*[name()='path']["+i+"]");
						Thread.sleep(1000);
						String text=driver.findElement(By.xpath("(//div[@class=\"apexcharts-tooltip-y-group\"])[19]")).getText();
//						WebElement textclick=driver.findElement(By.xpath("(//div[@class=\"apexcharts-tooltip-y-group\"])[22]"));
//						String text = (String) js.executeScript("return arguments[0].textContent;", textclick);
						System.out.println(text);
						
						String textlast=dr.lastSpaceOneWord(text);
						ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,h , 4, textlast);
						h++;
					}		   
									   
					Thread.sleep(1000);				   
					  // int ReservationbysourceRESERVATION = driver.findElements(By.xpath("//*[name()='g'][@class=\"apexcharts-series\"][@seriesName=\"Booking\"]//*[name()='path']")).size();
					  //	System.out.println(ReservationbysourceRESERVATION);//however this always come 7 we hardcode it.
						   
					   
						int ij=178;
						for(int i=1;i<=7;i++)		{
							Thread.sleep(1000);
							driver.findElement(By.xpath("//*[name()='g'][@class=\"apexcharts-series\"][@seriesName=\"Reservation\"]//*[name()='path']["+i+"]")).click();
							Thread.sleep(1000);
							//String text=driver.findElement(By.xpath("(//div[@class=\"apexcharts-tooltip-y-group\"])[22]")).getText();
							String text=driver.findElement(By.xpath("(//div[@class=\"apexcharts-tooltip-y-group\"])[19]")).getText();
							System.out.println(text);
						
							String textlast=dr.lastSpaceOneWord(text);
							ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,ij , 4, textlast);
							ij++;
							}				   
						
						Thread.sleep(1000);				   
						//   int ReservationbysourceWALKIN = driver.findElements(By.xpath("//*[name()='g'][@class=\"apexcharts-series\"][@seriesName=\"Booking\"]//*[name()='path']")).size();
						//	System.out.println(ReservationbysourceWALKIN);// however this always come 7 we hardcode it.
						   
							int k=187;
							for(int i=1;i<=7;i++)		{
								Thread.sleep(1000);
								driver.findElement(By.xpath("//*[name()='g'][@class=\"apexcharts-series\"][@seriesName=\"WalkxIn\"]//*[name()='path']["+i+"]")).click();
								Thread.sleep(1000);
								//String text=driver.findElement(By.xpath("(//div[@class=\"apexcharts-tooltip-y-group\"])[22]")).getText();
								String text=driver.findElement(By.xpath("(//div[@class=\"apexcharts-tooltip-y-group\"])[19]")).getText();
								System.out.println(text);
						
								String textlast=dr.lastSpaceOneWord(text);
								ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,k , 4, textlast);
								k++;
								}
							
				
						
						
		
			//	int k=1;    //(difference b/w k++ and ++k I KNOW.....thats why k=1 not k=0)		   
						   

				System.out.println("*********  2nd Private Dining Room  *********");

				
				String headerMTDandYTD7 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"])[7]")).getText();
				//System.out.println(headerYTDandpercent2);
				String mtd7=valueOfYTDfromGraph(headerMTDandYTD7);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,99 , 4, mtd7);
				String ytd7=valueOfYTDpercentfromGraph(headerMTDandYTD7);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,100 , 4, ytd7);
				
				
				 WebElement element8 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[8]"));
				 Thread.sleep(1000);
				   actions.moveToElement(element8).click().build().perform();
				
				   Thread.sleep(1000);     
				   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
				   Thread.sleep(1000);     

				   int m=101;
				   for(int i=1;i<8;i++) {
						//date
						Thread.sleep(350);
						//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
						String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText();
						//String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[7]")).getText();
						System.out.println(date);
						//cp
						Thread.sleep(350);
						//String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])["+ k++ +"]")).getText();
						String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[20]")).getText();
						System.out.println(cp);
						String cplast=dr.lastSpaceOneWord(cp);
						ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,m , 4, cplast);
						//lp
						Thread.sleep(350);
						String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[21]")).getText();
						System.out.println(lp);
						String lplast=dr.lastSpaceOneWord(lp);
						ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,m , 5, lplast);
						//ly
						Thread.sleep(350);
						String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[22]")).getText();
						System.out.println(ly);
						String lylast=dr.lastSpaceOneWord(ly);
						ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,m , 6, lylast);
						m++;
						
						if(i!=7) {
						 Thread.sleep(1000);
						 actions.moveByOffset(134, 0).click().build().perform();	
						 System.out.println(i+"adi");
						}
						
				   }	
			   
					
				   System.out.println("********* 2nd Terrace  *********");
				  
				   String headerMTDandYTD8 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"])[8]")).getText();
					//System.out.println(headerYTDandpercent2);
					String mtd8=valueOfYTDfromGraph(headerMTDandYTD8);
					ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,110 , 4, mtd8);
					String ytd8=valueOfYTDpercentfromGraph(headerMTDandYTD8);
					ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,111 , 4, ytd8);
					
				   
				   
				   WebElement element9 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[9]"));
					 Thread.sleep(1000);
					   actions.moveToElement(element9).click().build().perform();
					
					   Thread.sleep(1000);     
					   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
					   Thread.sleep(1000);     

					   int n=112;
					   for(int i=1;i<8;i++) {
							//date
							Thread.sleep(350);
							//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
							String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[9]")).getText();
							//String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText();
							System.out.println(date);
							//cp
							Thread.sleep(350);
							String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[23]")).getText();
							System.out.println(cp);
							String cplast=dr.lastSpaceOneWord(cp);
							ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,n , 4, cplast);
							//lp
							Thread.sleep(350);
							String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[24]")).getText();
							System.out.println(lp);
							String lplast=dr.lastSpaceOneWord(lp);
							ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,n , 5, lplast);
							//ly
							Thread.sleep(350);
							String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[25]")).getText();
							System.out.println(ly);
							String lylast=dr.lastSpaceOneWord(ly);
							ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,n , 6, lylast);
							n++;
							
							if(i!=7) {
							 Thread.sleep(1000);
							 actions.moveByOffset(134, 0).click().build().perform();	
							 System.out.println(i+"adi");
							}
							
					   }	
					
					   
					   
					   System.out.println("*********  2nd The Bar  *********");
					
					   String headerMTDandYTD9 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"])[9]")).getText();
						//System.out.println(headerYTDandpercent2);
						String mtd9=valueOfYTDfromGraph(headerMTDandYTD9);
						ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,121 , 4, mtd9);
						String ytd9=valueOfYTDpercentfromGraph(headerMTDandYTD9);
						ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,122 , 4, ytd9);
						
					   
					   
					   
					   WebElement element10 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[10]"));
						 Thread.sleep(1000);
						   actions.moveToElement(element10).click().build().perform();
						
						   Thread.sleep(1000);     
						   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
						   Thread.sleep(1000);     

						   int o=123;
						   for(int i=1;i<8;i++) {
								//date
								Thread.sleep(350);
								//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
								String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[10]")).getText();
								//String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[9]")).getText();
								System.out.println(date);
								//cp
								Thread.sleep(350);
								String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[26]")).getText();
								System.out.println(cp);
								String cplast=dr.lastSpaceOneWord(cp);
								ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,o , 4, cplast);
								//lp
								Thread.sleep(350);
								String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[27]")).getText();
								System.out.println(lp);
								String lplast=dr.lastSpaceOneWord(lp);
								ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,o , 5, lplast);
								//ly
								Thread.sleep(350);
								String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[28]")).getText();
								System.out.println(ly);
								String lylast=dr.lastSpaceOneWord(ly);
								ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,o , 6, lylast);
								o++;
								
								if(i!=7) {
								 Thread.sleep(1000);
								 actions.moveByOffset(134, 0).click().build().perform();	
								 System.out.println(i+"adi");
								}
								
						   }	
							
						 
						   
						   System.out.println("*********  2nd The Dining Room  *********");
						 
						   String headerMTDandYTD10 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"])[10]")).getText();
							//System.out.println(headerYTDandpercent2);
							String mtd10=valueOfYTDfromGraph(headerMTDandYTD10);
							ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,132 , 4, mtd10);
							String ytd10=valueOfYTDpercentfromGraph(headerMTDandYTD10);
							ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,133 , 4, ytd10);
							
						   
						   
							 WebElement element11 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[11]"));
							 Thread.sleep(1000);
							   actions.moveToElement(element11).click().build().perform();
							
							   Thread.sleep(1000);     
							   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
							   Thread.sleep(1000);     

							   int p=134;
							   for(int i=1;i<8;i++) {
									//date
									Thread.sleep(350);
									System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
									String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[11]")).getText();
									System.out.println(date);
									//cp
									Thread.sleep(350);
									String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[29]")).getText();
									System.out.println(cp);
									String cplast=dr.lastSpaceOneWord(cp);
									ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,p , 4, cplast);
									//lp
									Thread.sleep(350);
									String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[30]")).getText();
									System.out.println(lp);
									String lplast=dr.lastSpaceOneWord(lp);
									ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,p , 5, lplast);
									//ly
									Thread.sleep(350);
									String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[31]")).getText();
									System.out.println(ly);
									String lylast=dr.lastSpaceOneWord(ly);
									ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,p , 6, lylast);
									p++;
									
									 if(i!=7) {
									 Thread.sleep(1000);
									 actions.moveByOffset(134, 0).click().build().perform();	
									 System.out.println(i+"adi");
									}
									
							   }	
							
							
							   
							   
							   
							   System.out.println("********* 2nd Lunch  *********");
							
							   String headerMTDandYTD11 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"])[11]")).getText();
								//System.out.println(headerYTDandpercent2);
								String mtd11=valueOfYTDfromGraph(headerMTDandYTD11);
								ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,145 , 4, mtd11);
								String ytd11=valueOfYTDpercentfromGraph(headerMTDandYTD11);
								ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,146 , 4, ytd11);
								
							   
							   
							   WebElement element12 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[12]"));
								 Thread.sleep(1000);
								   actions.moveToElement(element12).click().build().perform();
								
								   Thread.sleep(1000);     
								   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
								   Thread.sleep(1000);     

								   int q=147;
								   for(int i=1;i<8;i++) {
										//date
										Thread.sleep(350);
										//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
										String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[12]")).getText();
										System.out.println(date);
										//cp
										Thread.sleep(350);
										String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[32]")).getText();
										System.out.println(cp);
										String cplast=dr.lastSpaceOneWord(cp);
										ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,q , 4, cplast);
										//lp
										Thread.sleep(350);
										String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[33]")).getText();
										System.out.println(lp);
										String lplast=dr.lastSpaceOneWord(lp);
										ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,q , 5, lplast);
										//ly
										Thread.sleep(350);
										String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[34]")).getText();
										System.out.println(ly);
										String lylast=dr.lastSpaceOneWord(ly);
										ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,q , 6, lylast);
										q++;
										
										if(i!=7) {
										 Thread.sleep(1000);
										 actions.moveByOffset(134, 0).click().build().perform();	
										 System.out.println(i+"adi");
										}
										
								   }	
								
								   
								   System.out.println("********* 2nd Dinner  *********");
								
								   String headerMTDandYTD12 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"])[12]")).getText();
									//System.out.println(headerYTDandpercent2);
									String mtd12=valueOfYTDfromGraph(headerMTDandYTD12);
									ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,156 , 4, mtd12);
									String ytd12=valueOfYTDpercentfromGraph(headerMTDandYTD12);
									ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,157 , 4, ytd12);
									
								   
								   
								   WebElement element13 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[13]"));
									 Thread.sleep(1000);
									   actions.moveToElement(element13).click().build().perform();
									
									   Thread.sleep(1000);     
									   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
									   Thread.sleep(1000);     

									   int r=158;
									   for(int i=1;i<8;i++) {
											//date
											Thread.sleep(350);
											//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
											String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[13]")).getText();
											System.out.println(date);
											//cp
											Thread.sleep(350);
											String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[35]")).getText();
											System.out.println(cp);
											String cplast=dr.lastSpaceOneWord(cp);
											ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,r , 4, cplast);
											//lp
											Thread.sleep(350);
											String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[36]")).getText();
											System.out.println(lp);
											String lplast=dr.lastSpaceOneWord(lp);
											ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,r , 5, lplast);
											//ly
											Thread.sleep(350);
											String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[37]")).getText();
											System.out.println(ly);
											String lylast=dr.lastSpaceOneWord(ly);
											ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,r , 6, lylast);
											r++;
											
											if(i!=7) {
											 Thread.sleep(1000);
											 actions.moveByOffset(134, 0).click().build().perform();	
											 System.out.println(i+"adi");
											}
											
									   }	
													   
									   
									   
									   
		
	}
	
	
	else {
		
		

		
		System.out.println("*********  Others  *********");

		String headerMTDandYTD1 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"])[1]")).getText();
		//System.out.println(headerYTDandpercent2);
		String mtd1=valueOfYTDfromGraph(headerMTDandYTD1);
		ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,7 , 4, mtd1);
		String ytd1=valueOfYTDpercentfromGraph(headerMTDandYTD1);
		ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,8 , 4, ytd1);
		
		
		
		 WebElement element1 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[1]"));
		 Thread.sleep(1000);
		   actions.moveToElement(element1).click().build().perform();
		
		   Thread.sleep(1000);     
		   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
		   Thread.sleep(1000);     

		   int a=9;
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
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,a , 4, cplast);
				//lp
				Thread.sleep(350);
				String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[2]")).getText();
				System.out.println(lp);
				String lplast=dr.lastSpaceOneWord(lp);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,a , 5, lplast);
				//ly
				Thread.sleep(350);
				String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[3]")).getText();
				System.out.println(ly);
				String lylast=dr.lastSpaceOneWord(ly);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,a , 6, lylast);
				a++;
				
				if(i!=7) {
				 Thread.sleep(1000);
				 actions.moveByOffset(134, 0).click().build().perform();	
				 System.out.println(i+"adi");
				}
				
		   }	
	   
			
		   System.out.println("********* Private Dining Room  *********");
		 
		   String headerMTDandYTD2 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"])[2]")).getText();
			//System.out.println(headerYTDandpercent2);
			String mtd2=valueOfYTDfromGraph(headerMTDandYTD2);
			ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,18 , 4, mtd2);
			String ytd2=valueOfYTDpercentfromGraph(headerMTDandYTD2);
			ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,19 , 4, ytd2);
			
		   
		   
		   WebElement element2 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[2]"));
			 Thread.sleep(1000);
			   actions.moveToElement(element2).click().build().perform();
			
			   Thread.sleep(1000);     
			   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
			   Thread.sleep(1000);     

			   int b=20;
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
					ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,b , 4, cplast);
					//lp
					Thread.sleep(350);
					String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[5]")).getText();
					System.out.println(lp);
					String lplast=dr.lastSpaceOneWord(lp);
					ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,b , 5, lplast);
						//ly
					Thread.sleep(350);
					String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[6]")).getText();
					System.out.println(ly);
					String lylast=dr.lastSpaceOneWord(ly);
					ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,b , 6, lylast);
					b++;
					
					if(i!=7) {
					 Thread.sleep(1000);
					 actions.moveByOffset(134, 0).click().build().perform();	
					 System.out.println(i+"adi");
					}
					
			   }	
					   
			   System.out.println("*********  Terrace  *********");
			
			   String headerMTDandYTD3 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"])[3]")).getText();
				//System.out.println(headerYTDandpercent2);
				String mtd3=valueOfYTDfromGraph(headerMTDandYTD3);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,29 , 4, mtd3);
				String ytd3=valueOfYTDpercentfromGraph(headerMTDandYTD3);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,30 , 4, ytd3);
			   
			   
			   
			   WebElement element3 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[3]"));
				 Thread.sleep(1000);
				   actions.moveToElement(element3).click().build().perform();
				
				   Thread.sleep(1000);     
				   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
				   Thread.sleep(1000);     
				  
				   int c=31;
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
						ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,c , 4, cplast);
						//lp
						Thread.sleep(350);
						String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[8]")).getText();
						System.out.println(lp);
						String lplast=dr.lastSpaceOneWord(lp);
						ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,c , 5, lplast);
						//ly
						Thread.sleep(350);
						String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[9]")).getText();
						System.out.println(ly);
						String lylast=dr.lastSpaceOneWord(ly);
						ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,c , 6, lylast);
						c++;
								
						if(i!=7) {
						 Thread.sleep(1000);
						 actions.moveByOffset(134, 0).click().build().perform();	
						 System.out.println(i+"adi");
						}
						
				   }	
				
				   System.out.println("*********  The Bar  *********");
				
				   String headerMTDandYTD4 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"])[4]")).getText();
					//System.out.println(headerYTDandpercent2);
					String mtd4=valueOfYTDfromGraph(headerMTDandYTD4);
					ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,40 , 4, mtd4);
					String ytd4=valueOfYTDpercentfromGraph(headerMTDandYTD4);
					ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,41 , 4, ytd4);
					
				   
				   
				   
				   WebElement element4 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[4]"));
					 Thread.sleep(1000);
					   actions.moveToElement(element4).click().build().perform();
					
					   Thread.sleep(1000);     
					   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
					   Thread.sleep(1000);     

					   int d=42;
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
							ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,d , 4, cplast);
							//lp
							Thread.sleep(350);
							String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[11]")).getText();
							System.out.println(lp);
							String lplast=dr.lastSpaceOneWord(lp);
							ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,d , 5, lplast);
							//ly
							Thread.sleep(350);
							String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[12]")).getText();
							System.out.println(ly);
							String lylast=dr.lastSpaceOneWord(ly);
							ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,d , 6, lylast);
							d++;
							
							if(i!=7) {
							 Thread.sleep(1000);
							 actions.moveByOffset(134, 0).click().build().perform();	
							 System.out.println(i+"adi");
							}
							
					   }	
					
					   
					   
					   
					   System.out.println("*********  The Dining Room  *********");
					
					   String headerMTDandYTD5 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"])[5]")).getText();
						//System.out.println(headerYTDandpercent2);
						String mtd5=valueOfYTDfromGraph(headerMTDandYTD5);
						ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,51 , 4, mtd5);
						String ytd5=valueOfYTDpercentfromGraph(headerMTDandYTD5);
						ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,52 , 4, ytd5);
						
					   
					   
					   WebElement element5 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[5]"));
						 Thread.sleep(1000);
						   actions.moveToElement(element5).click().build().perform();
						
						   Thread.sleep(1000);     
						   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
						   Thread.sleep(1000);     

						   int e=53;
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
								ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,e , 4, cplast);
									//lp
								Thread.sleep(350);
								String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[14]")).getText();
								System.out.println(lp);
								String lplast=dr.lastSpaceOneWord(lp);
								ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,e , 5, lplast);
								//ly
								Thread.sleep(350);
								String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[15]")).getText();
								System.out.println(ly);
								String lylast=dr.lastSpaceOneWord(ly);
								ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,e , 6, lylast);
								e++;
										
								if(i!=7) {
								 Thread.sleep(1000);
								 actions.moveByOffset(134, 0).click().build().perform();	
								 System.out.println(i+"adi");
								}
								
						   }	
						
						
						   
						   System.out.println("*********  Lunch  *********");
						
						   String headerMTDandYTD6 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"])[6]")).getText();
							//System.out.println(headerYTDandpercent2);
							String mtd6=valueOfYTDfromGraph(headerMTDandYTD6);
							ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,64 , 4, mtd6);
							String ytd6=valueOfYTDpercentfromGraph(headerMTDandYTD6);
							ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,65 , 4, ytd6);
							
						   
						   
						   
						   WebElement element6 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[6]"));
							 Thread.sleep(1000);
							   actions.moveToElement(element6).click().build().perform();
							
							   Thread.sleep(1000);     
							   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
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
									ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,f , 4, cplast);
										//lp
									Thread.sleep(350);
									String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[17]")).getText();
									System.out.println(lp);
									String lplast=dr.lastSpaceOneWord(lp);
									ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,f , 5, lplast);
										//ly
									Thread.sleep(350);
									String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[18]")).getText();
									System.out.println(ly);
									String lylast=dr.lastSpaceOneWord(ly);
									ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,f , 6, lylast);
									f++;
								
									if(i!=7) {
									 Thread.sleep(1000);
									 actions.moveByOffset(134, 0).click().build().perform();	
									 System.out.println(i+"adi");
									}
									
							   }	
							
							   System.out.println("*********  Dinner  *********");

							   String headerMTDandYTD7 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"])[7]")).getText();
								//System.out.println(headerYTDandpercent2);
								String mtd7=valueOfYTDfromGraph(headerMTDandYTD7);
								ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,75 , 4, mtd7);
								String ytd7=valueOfYTDpercentfromGraph(headerMTDandYTD7);
								ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,76 , 4, ytd7);
								
							   
							   
								 WebElement element8 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[7]"));
								 Thread.sleep(1000);
								   actions.moveToElement(element8).click().build().perform();
								
								   Thread.sleep(1000);     
								   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
								   Thread.sleep(1000);     

								   int g=77;
								   for(int i=1;i<8;i++) {
										//date
										Thread.sleep(350);
										//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
										String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[7]")).getText();
										//String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[7]")).getText();
										System.out.println(date);
										//cp
										Thread.sleep(350);
										//String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])["+ k++ +"]")).getText();
										String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[19]")).getText();
										System.out.println(cp);
										String cplast=dr.lastSpaceOneWord(cp);
										ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,g , 4, cplast);
										//lp
										Thread.sleep(350);
										String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[20]")).getText();
										System.out.println(lp);
										String lplast=dr.lastSpaceOneWord(lp);
										ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,g , 5, lplast);
										//ly
										Thread.sleep(350);
										String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[21]")).getText();
										System.out.println(ly);
										String lylast=dr.lastSpaceOneWord(ly);
										ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,g , 6, lylast);
										g++;
										
										if(i!=7) {
										 Thread.sleep(1000);
										 actions.moveByOffset(134, 0).click().build().perform();	
										 System.out.println(i+"adi");
										}
										
								   }				   
							   
							   
							   
							   
				
		  Thread.sleep(1500);
			  js.executeScript("window.scrollBy(0,500)");						
			  Thread.sleep(2000);

//					****************************************************<<<<<<<<<<<<<<<<.
					
					//           RESERVATIUON BY SOURCE       
																	//(100% Working correctly fetching all details)

						
					//indexing change according to data loads.	
					//////// WebElement elementTTT = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[8]"));
						Thread.sleep(1000);				   
					   int ReservationbysourceBOOKING = driver.findElements(By.xpath("//*[name()='g'][@class=\"apexcharts-series\"][@seriesName=\"Booking\"]//*[name()='path']")).size();
					  // int ReservationbysourceBOOKING = driver.findElements(By.xpath("((//*[name()='g'][@class=\"apexcharts-series\"])[19]//*[name()='path'])")).size();

					   
					   System.out.println(ReservationbysourceBOOKING);//however this always come 7 we hardcode it.
						   
					   int h=169;
						for(int i=1;i<=ReservationbysourceBOOKING;i++)		{
							Thread.sleep(1000);
							WebElement adi4=driver.findElement(By.xpath("//*[name()='g'][@class=\"apexcharts-series\"][@seriesName=\"Booking\"]//*[name()='path']["+i+"]"));
							//WebElement adi4=driver.findElement(By.xpath("((//*[name()='g'][@class=\"apexcharts-series\"])[19]//*[name()='path'])["+i+"]"));
							actions.moveToElement(adi4).build().perform();
							
							//dr.performClickOnWebelement("//*[name()='g'][@class=\"apexcharts-series\"][@seriesName=\"Booking\"]//*[name()='path']["+i+"]");
							Thread.sleep(1000);
							String text=driver.findElement(By.xpath("(//div[@class=\"apexcharts-tooltip-y-group\"])[22]")).getText();
							//String text=driver.findElement(By.xpath("(//div[@class=\"apexcharts-tooltip-y-group\"])[22]")).getText();
//							WebElement textclick=driver.findElement(By.xpath("(//div[@class=\"apexcharts-tooltip-y-group\"])[22]"));
//							String text = (String) js.executeScript("return arguments[0].textContent;", textclick);
							System.out.println(text);

							String textlast=dr.lastSpaceOneWord(text);
							ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,h , 4, textlast);
							h++;
						}		   
										   
						Thread.sleep(1000);				   
						  // int ReservationbysourceRESERVATION = driver.findElements(By.xpath("//*[name()='g'][@class=\"apexcharts-series\"][@seriesName=\"Booking\"]//*[name()='path']")).size();
						  //	System.out.println(ReservationbysourceRESERVATION);//however this always come 7 we hardcode it.
							   
							
							int ij=178;
							for(int i=1;i<=7;i++)		{
								Thread.sleep(1000);
								driver.findElement(By.xpath("//*[name()='g'][@class=\"apexcharts-series\"][@seriesName=\"Reservation\"]//*[name()='path']["+i+"]")).click();
								Thread.sleep(1000);
								String text=driver.findElement(By.xpath("(//div[@class=\"apexcharts-tooltip-y-group\"])[22]")).getText();
								//String text=driver.findElement(By.xpath("(//div[@class=\"apexcharts-tooltip-y-group\"])[19]")).getText();
								System.out.println(text);
							
								String textlast=dr.lastSpaceOneWord(text);
								ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,ij , 4, textlast);
								ij++;
								}				   
							
							Thread.sleep(1000);				   
							//   int ReservationbysourceWALKIN = driver.findElements(By.xpath("//*[name()='g'][@class=\"apexcharts-series\"][@seriesName=\"Booking\"]//*[name()='path']")).size();
							//	System.out.println(ReservationbysourceWALKIN);// however this always come 7 we hardcode it.
							   
							
								int k=187;
								for(int i=1;i<=7;i++)		{
									Thread.sleep(1000);
									driver.findElement(By.xpath("//*[name()='g'][@class=\"apexcharts-series\"][@seriesName=\"WalkxIn\"]//*[name()='path']["+i+"]")).click();
									Thread.sleep(1000);
									String text=driver.findElement(By.xpath("(//div[@class=\"apexcharts-tooltip-y-group\"])[22]")).getText();
									//String text=driver.findElement(By.xpath("(//div[@class=\"apexcharts-tooltip-y-group\"])[19]")).getText();
									System.out.println(text);
								
									String textlast=dr.lastSpaceOneWord(text);
									ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,k , 4, textlast);
									k++;
								}
								
					
							
							
			
				//	int k=1;    //(difference b/w k++ and ++k I KNOW.....thats why k=1 not k=0)		   
							   

					
						
					   System.out.println("********* 2nd Others  *********");
					 
					   String headerMTDandYTD8 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"])[8]")).getText();
						//System.out.println(headerYTDandpercent2);
						String mtd8=valueOfYTDfromGraph(headerMTDandYTD8);
						ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,88 , 4, mtd8);
						String ytd8=valueOfYTDpercentfromGraph(headerMTDandYTD8);
						ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,89 , 4, ytd8);
						
					   
					   
					   
					   WebElement element9 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[9]"));
						 Thread.sleep(1000);
						   actions.moveToElement(element9).click().build().perform();
						
						   Thread.sleep(1000);     
						   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
						   Thread.sleep(1000);     

						   int l=90;
						   for(int i=1;i<8;i++) {
								//date
								Thread.sleep(350);
								//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
								String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[9]")).getText();
								//String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText();
								System.out.println(date);
								//cp
								Thread.sleep(350);
								String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[23]")).getText();
								System.out.println(cp);
								String cplast=dr.lastSpaceOneWord(cp);
								ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,l , 4, cplast);
								//lp
								Thread.sleep(350);
								String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[24]")).getText();
								System.out.println(lp);
								String lplast=dr.lastSpaceOneWord(lp);
								ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,l , 5, lplast);
								//ly
								Thread.sleep(350);
								String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[25]")).getText();
								System.out.println(ly);
								String lylast=dr.lastSpaceOneWord(ly);
								ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,l , 6, lylast);
								l++;
								
								if(i!=7) {
								 Thread.sleep(1000);
								 actions.moveByOffset(134, 0).click().build().perform();	
								 System.out.println(i+"adi");
								}
								
						   }	
						
						   
						   
						   System.out.println("*********  2nd Private Dining Room  *********");
						   
						   String headerMTDandYTD9 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"])[9]")).getText();
							//System.out.println(headerYTDandpercent2);
							String mtd9=valueOfYTDfromGraph(headerMTDandYTD9);
							ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,99 , 4, mtd9);
							String ytd9=valueOfYTDpercentfromGraph(headerMTDandYTD9);
							ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,100 , 4, ytd9);
							
						   
						   
						   WebElement element10 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[10]"));
							 Thread.sleep(1000);
							   actions.moveToElement(element10).click().build().perform();
							
							   Thread.sleep(1000);     
							   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
							   Thread.sleep(1000);     

							   int m=101;
							   for(int i=1;i<8;i++) {
									//date
									Thread.sleep(350);
									//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
									String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[10]")).getText();
									//String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[9]")).getText();
									System.out.println(date);
									//cp
									Thread.sleep(350);
									String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[26]")).getText();
									System.out.println(cp);
									String cplast=dr.lastSpaceOneWord(cp);
									ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,m , 4, cplast);
									//lp
									Thread.sleep(350);
									String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[27]")).getText();
									System.out.println(lp);
									String lplast=dr.lastSpaceOneWord(lp);
									ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,m , 5, lplast);
									//ly
									Thread.sleep(350);
									String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[28]")).getText();
									System.out.println(ly);
									String lylast=dr.lastSpaceOneWord(ly);
									ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,m , 6, lylast);
									m++;
									
									if(i!=7) {
									 Thread.sleep(1000);
									 actions.moveByOffset(134, 0).click().build().perform();	
									 System.out.println(i+"adi");
									}
									
							   }	
								
							 
							   
							   System.out.println("*********  2nd Terrace  *********");
							  
							   String headerMTDandYTD10 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"])[10]")).getText();
								//System.out.println(headerYTDandpercent2);
								String mtd10=valueOfYTDfromGraph(headerMTDandYTD10);
								ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,110 , 4, mtd10);
								String ytd10=valueOfYTDpercentfromGraph(headerMTDandYTD10);
								ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,111 , 4, ytd10);
								
							   
							   
							   
							   WebElement element11 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[11]"));
								 Thread.sleep(1000);
								   actions.moveToElement(element11).click().build().perform();
								
								   Thread.sleep(1000);     
								   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
								   Thread.sleep(1000);     

								   int n=112;
								   for(int i=1;i<8;i++) {
										//date
										Thread.sleep(350);
										System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
										String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[11]")).getText();
										System.out.println(date);
										//cp
										Thread.sleep(350);
										String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[29]")).getText();
										System.out.println(cp);
										String cplast=dr.lastSpaceOneWord(cp);
										ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,n , 4, cplast);
										//lp
										Thread.sleep(350);
										String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[30]")).getText();
										System.out.println(lp);
										String lplast=dr.lastSpaceOneWord(lp);
										ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,n , 5, lplast);
										//ly
										Thread.sleep(350);
										String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[31]")).getText();
										System.out.println(ly);
										String lylast=dr.lastSpaceOneWord(ly);
										ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,n , 6, lylast);
										n++;
										
										if(i!=7) {
										 Thread.sleep(1000);
										 actions.moveByOffset(134, 0).click().build().perform();	
										 System.out.println(i+"adi");
										}
										
								   }	
								
								
								   
								   
								   
								   System.out.println("********* 2nd The Bar  *********");
								 
								   String headerMTDandYTD11 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"])[11]")).getText();
									//System.out.println(headerYTDandpercent2);
									String mtd11=valueOfYTDfromGraph(headerMTDandYTD11);
									ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,121 , 4, mtd11);
									String ytd11=valueOfYTDpercentfromGraph(headerMTDandYTD11);
									ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,122 , 4, ytd11);
									
								   
								   
								   
								   
								   WebElement element12 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[12]"));
									 Thread.sleep(1000);
									   actions.moveToElement(element12).click().build().perform();
									
									   Thread.sleep(1000);     
									   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
									   Thread.sleep(1000);     

									   int o=123;
									   for(int i=1;i<8;i++) {
											//date
											Thread.sleep(350);
											//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
											String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[12]")).getText();
											System.out.println(date);
											//cp
											Thread.sleep(350);
											String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[32]")).getText();
											System.out.println(cp);
											String cplast=dr.lastSpaceOneWord(cp);
											ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,o , 4, cplast);
											//lp
											Thread.sleep(350);
											String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[33]")).getText();
											System.out.println(lp);
											String lplast=dr.lastSpaceOneWord(lp);
											ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,o , 5, lplast);
											//ly
											Thread.sleep(350);
											String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[34]")).getText();
											System.out.println(ly);
											String lylast=dr.lastSpaceOneWord(ly);
											ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,o , 6, lylast);
											o++;
											
											if(i!=7) {
											 Thread.sleep(1000);
											 actions.moveByOffset(134, 0).click().build().perform();	
											 System.out.println(i+"adi");
											}
											
									   }	
									
									   
									   System.out.println("********* 2nd The Dining Room  *********");
									 
									   String headerMTDandYTD12 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"])[12]")).getText();
										//System.out.println(headerYTDandpercent2);
										String mtd12=valueOfYTDfromGraph(headerMTDandYTD12);
										ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,132 , 4, mtd12);
										String ytd12=valueOfYTDpercentfromGraph(headerMTDandYTD12);
										ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,133 , 4, ytd12);
										
									   
									   
									   
									   WebElement element13 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[13]"));
										 Thread.sleep(1000);
										   actions.moveToElement(element13).click().build().perform();
										
										   Thread.sleep(1000);     
										   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
										   Thread.sleep(1000);     

										   int p=134;
										   for(int i=1;i<8;i++) {
												//date
												Thread.sleep(350);
												//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
												String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[13]")).getText();
												System.out.println(date);
												//cp
												Thread.sleep(350);
												String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[35]")).getText();
												System.out.println(cp);
												String cplast=dr.lastSpaceOneWord(cp);
												ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,p , 4, cplast);
												//lp
												Thread.sleep(350);
												String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[36]")).getText();
												System.out.println(lp);
												String lplast=dr.lastSpaceOneWord(lp);
												ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,p , 5, lplast);
												//ly
												Thread.sleep(350);
												String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[37]")).getText();
												System.out.println(ly);
												String lylast=dr.lastSpaceOneWord(ly);
												ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,p , 6, lylast);
												p++;
												
												if(i!=7) {
												 Thread.sleep(1000);
												 actions.moveByOffset(134, 0).click().build().perform();	
												 System.out.println(i+"adi");
												}
												
										   }	
														   
					
										   System.out.println("********* 2nd Lunch  *********");
										 
										   String headerMTDandYTD13 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"])[13]")).getText();
											//System.out.println(headerYTDandpercent2);
											String mtd13=valueOfYTDfromGraph(headerMTDandYTD13);
											ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,145 , 4, mtd13);
											String ytd13=valueOfYTDpercentfromGraph(headerMTDandYTD13);
											ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,146 , 4, ytd13);
											
										   
										   
										   WebElement element14 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[14]"));
											 Thread.sleep(1000);
											   actions.moveToElement(element14).click().build().perform();
											
											   Thread.sleep(1000);     
											   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
											   Thread.sleep(1000);     

											   int q=147;
											   for(int i=1;i<8;i++) {
													//date
													Thread.sleep(350);
													//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
													String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[14]")).getText();
													System.out.println(date);
													//cp
													Thread.sleep(350);
													String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[38]")).getText();
													System.out.println(cp);
													String cplast=dr.lastSpaceOneWord(cp);
													ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,q , 4, cplast);
													//lp
													Thread.sleep(350);
													String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[39]")).getText();
													System.out.println(lp);
													String lplast=dr.lastSpaceOneWord(lp);
													ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,q , 5, lplast);
													//ly
													Thread.sleep(350);
													String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[40]")).getText();
													System.out.println(ly);
													String lylast=dr.lastSpaceOneWord(ly);
													ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,q , 6, lylast);
													q++;
													
													if(i!=7) {
													 Thread.sleep(1000);
													 actions.moveByOffset(134, 0).click().build().perform();	
													 System.out.println(i+"adi");
													}
													
											   }							   
										   
										   
											   System.out.println("********* 2nd Dinner  *********");
											
											   String headerMTDandYTD14 = driver.findElement(By.xpath("((//div[@class='header-top'])//div[@class=\"card-header-right-icon\"])[14]")).getText();
												//System.out.println(headerYTDandpercent2);
												String mtd14=valueOfYTDfromGraph(headerMTDandYTD14);
												ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,156 , 4, mtd14);
												String ytd14=valueOfYTDpercentfromGraph(headerMTDandYTD14);
												ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,157 , 4, ytd14);
												
											   
											   
											   
											   
											   WebElement element15 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[15]"));
												 Thread.sleep(1000);
												   actions.moveToElement(element15).click().build().perform();
												
												   Thread.sleep(1000);     
												   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
												   Thread.sleep(1000);     

												   int r=158;
												   for(int i=1;i<8;i++) {
														//date
														Thread.sleep(350);
														//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
														String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[15]")).getText();
														System.out.println(date);
														//cp
														Thread.sleep(350);
														String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[41]")).getText();
														System.out.println(cp);
														String cplast=dr.lastSpaceOneWord(cp);
														ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,r , 4, cplast);
														//lp
														Thread.sleep(350);
														String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[42]")).getText();
														System.out.println(lp);
														String lplast=dr.lastSpaceOneWord(lp);
														ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,r , 5, lplast);
														//ly
														Thread.sleep(350);
														String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[43]")).getText();
														System.out.println(ly);
														String lylast=dr.lastSpaceOneWord(ly);
														ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,r , 6, lylast);
														r++;
														
														if(i!=7) {
														 Thread.sleep(1000);
														 actions.moveByOffset(134, 0).click().build().perform();	
														 System.out.println(i+"adi");
														}
														
												   }							   
											   				   
										   
			
		
		
     	}
	
					
					
					//	           RESERVATIUON STATUS      
					//indexing change according to data loads.(for now)
				
				//(100% Working correctly fetching all details)
				
				
				System.out.println("********* RESERVATIUON STATUS  *********");
				WebElement adi=driver.findElement(By.xpath("(//div[@class='table-responsive scrollbar-wrapper'])[1]"));
				Thread.sleep(500);
				actions.moveToElement(adi).click().build().perform();
				Thread.sleep(500);
				
				
				//Status
						
				for(int i=1;i<=11;i++)		{

				Thread.sleep(500);
				String text=	driver.findElement(By.xpath("(//thead[@class='table-header-fixed'])[1]//th["+i+"]")).getText();
				System.out.println(text);
				Thread.sleep(500);
				}
				
				
				//Canceled
				
				//for(int i=1;i<=11;i++)		{ to not print in excel 1st i value i.e Canceled.
				System.out.println("CanceledAdi");
				int a1=11;
				for(int i=2;i<=11;i++)		{
		
				Thread.sleep(500);
				String text=	driver.findElement(By.xpath("(//tr[@class='ng-scope'])[1]//td["+i+"]")).getText();
				System.out.println(text);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,197 , a1, text);
				Thread.sleep(500);
				a1++;
				}
			
				//Complete
				
				//for(int i=1;i<=11;i++)		{ to not print in excel 1st i value i.e Complete.
				System.out.println("CompleteAdi");
				int a2=11;
				for(int i=2;i<=11;i++)		{
			
				Thread.sleep(500);
				String text=	driver.findElement(By.xpath("(//tr[@class='ng-scope'])[2]//td["+i+"]")).getText();
				System.out.println(text);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,198 , a2, text);
				Thread.sleep(500);
				a2++;
				}
			
				//No Shows
				
				//for(int i=1;i<=11;i++)		{ to not print in excel 1st i value i.e No Shows.
				System.out.println("No ShowsAdi");
				int a3=11;
				for(int i=2;i<=11;i++)		{
			
				Thread.sleep(500);
				String text=	driver.findElement(By.xpath("(//tr[@class='ng-scope'])[3]//td["+i+"]")).getText();
				System.out.println(text);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,199 , a3, text);
				Thread.sleep(500);
				a3++;
				}
				
				
				//Total
			
				//for(int i=1;i<=11;i++)		{ to not print in excel 1st i value i.e Total.
				System.out.println("TotalAdi");
				int a4=11;
				for(int i=2;i<=11;i++)		{
				Thread.sleep(500);
				String text=	driver.findElement(By.xpath("(//tr[@class='ng-scope t-footer'])//td["+i+"]")).getText();
				System.out.println(text);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,200 , a4, text);
				Thread.sleep(500);
				a4++;
				}
				
				
				
				
				
				//<<<<<<<<<<<<<****************************************************.
				Thread.sleep(1000);
				
				js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
				Thread.sleep(1000);
				Thread.sleep(1000);
				Thread.sleep(1000);
				
				
				
				//           RESERVATIUON BY Party Size      
					//(100% Working correctly fetching all details)
				
				System.out.println("********* RESERVATIUON BY Party Size  *********");
				
				WebElement adii=driver.findElement(By.xpath("(//div[@class='table-responsive scrollbar-wrapper'])[2]"));
				Thread.sleep(1000);
				actions.moveToElement(adii).click().build().perform();
				Thread.sleep(1000);
				
				
				//party size
				for(int i=1;i<=9;i++)		{
				Thread.sleep(500);
				String text=	driver.findElement(By.xpath("(//thead[@class='table-header-fixed'])[2]//th["+i+"]")).getText();
				System.out.println(text);
				Thread.sleep(500);
				}
				
				
				
			//   "<=2"
			//	for(int i=1;i<=9;i++)		{ start i from 2,because we dont want to print <=2(sub heading) into excel.
				int d1=17;	
				for(int i=2;i<=9;i++)		{
			
				Thread.sleep(500);
				String count=	driver.findElement(By.xpath("((//tr[@class='ng-scope'])[4]//td["+i+"]//span)[2]")).getText();
				Thread.sleep(250);
				String sph=		driver.findElement(By.xpath("((//tr[@class='ng-scope'])[4]//td["+i+"]//span)[3]")).getText();
				System.out.println("the count is: "+count);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,205 , d1, count);
				System.out.println("the sph is: "+sph);
				d1++;
				Thread.sleep(150);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,205 , d1, sph);
				Thread.sleep(200);
				d1++;
				}
				
				
			//   "3"
				int d2=17;	
				for(int i=2;i<=9;i++)		{
			
				Thread.sleep(500);
				String count=	driver.findElement(By.xpath("((//tr[@class='ng-scope'])[5]//td["+i+"]//span)[2]")).getText();
				Thread.sleep(250);
				String sph=		driver.findElement(By.xpath("((//tr[@class='ng-scope'])[5]//td["+i+"]//span)[3]")).getText();
				System.out.println("the count is: "+count);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,206 , d2, count);
				System.out.println("the sph is: "+sph);
				d2++;
				Thread.sleep(150);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,206 , d2, sph);
				Thread.sleep(200);
				d2++;
				}
				
				
				
				
				
				//"4"  
				int d3=17;	
				for(int i=2;i<=9;i++)		{
			
				Thread.sleep(500);
				String count=	driver.findElement(By.xpath("((//tr[@class='ng-scope'])[6]//td["+i+"]//span)[2]")).getText();
				Thread.sleep(250);
				String sph=		driver.findElement(By.xpath("((//tr[@class='ng-scope'])[6]//td["+i+"]//span)[3]")).getText();
				System.out.println("the count is: "+count);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,207 , d3, count);
				System.out.println("the sph is: "+sph);
				d3++;
				Thread.sleep(150);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,207 , d3, sph);
				Thread.sleep(200);
				d3++;
				}
				
				
				
				//"5"  
				int d4=17;	
				for(int i=2;i<=9;i++)		{
			
				Thread.sleep(500);
				String count=	driver.findElement(By.xpath("((//tr[@class='ng-scope'])[7]//td["+i+"]//span)[2]")).getText();
				Thread.sleep(250);
				String sph=		driver.findElement(By.xpath("((//tr[@class='ng-scope'])[7]//td["+i+"]//span)[3]")).getText();
				System.out.println("the count is: "+count);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,208 , d4, count);
				System.out.println("the sph is: "+sph);
				d4++;
				Thread.sleep(150);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,208 , d4, sph);
				Thread.sleep(200);
				d4++;
				}
				
				
				//"6"  
				int d5=17;	
				for(int i=2;i<=9;i++)		{
			
				Thread.sleep(500);
				String count=	driver.findElement(By.xpath("((//tr[@class='ng-scope'])[8]//td["+i+"]//span)[2]")).getText();
				Thread.sleep(250);
				String sph=		driver.findElement(By.xpath("((//tr[@class='ng-scope'])[8]//td["+i+"]//span)[3]")).getText();
				System.out.println("the count is: "+count);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,209 , d5, count);
				System.out.println("the sph is: "+sph);
				d5++;
				Thread.sleep(150);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,209 , d5, sph);
				Thread.sleep(200);
				d5++;
				}
				
				
				
				//"7"  
				int d6=17;	
				for(int i=2;i<=9;i++)		{
			
				Thread.sleep(500);
				String count=	driver.findElement(By.xpath("((//tr[@class='ng-scope'])[9]//td["+i+"]//span)[2]")).getText();
				Thread.sleep(250);
				String sph=		driver.findElement(By.xpath("((//tr[@class='ng-scope'])[9]//td["+i+"]//span)[3]")).getText();
				System.out.println("the count is: "+count);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,210 , d6, count);
				System.out.println("the sph is: "+sph);
				d6++;
				Thread.sleep(150);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,210 , d6, sph);
				Thread.sleep(200);
				d6++;
				}
				
				
				
				//"7+"  
				int d7=17;	
				for(int i=2;i<=9;i++)		{
			
				Thread.sleep(500);
				String count=	driver.findElement(By.xpath("((//tr[@class='ng-scope'])[10]//td["+i+"]//span)[2]")).getText();
				Thread.sleep(250);
				String sph=		driver.findElement(By.xpath("((//tr[@class='ng-scope'])[10]//td["+i+"]//span)[3]")).getText();
				System.out.println("the count is: "+count);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,211 , d7, count);
				System.out.println("the sph is: "+sph);
				d7++;
				Thread.sleep(150);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,211 , d7, sph);
				Thread.sleep(200);
				d7++;
				}
				
		
				
				
				
				
				//<<<<<<<<<<<<<****************************************************.
				
				
				
				//           RESERVATIUON BY Timeslot      
					//(100% Working correctly fetching all details)
				
				//because					WebElement adiii=driver.findElement(By.xpath("(//*[name()='g'][@class=\"apexcharts-inner apexcharts-graphical\"])[16]"));
				//indexing change				Thread.sleep(1000);
				//as per data for now,	 actions.moveToElement(adiii).click().build().perform();
				Thread.sleep(1000);   					
				
				
				System.out.println("********* RESERVATIUON BY Timeslot  *********");
				
				
				
				int c1=24;
				System.out.println("the Timeslot for monday is : ");		
				List<WebElement> mon=driver.findElements(By.xpath("//*[name()='g'][@class=\"apexcharts-series apexcharts-heatmap-series\"][@seriesName=\"Mon\"]//*[name()='g']"));	
				for(WebElement monvalue:mon) {
				Thread.sleep(550);
				String text=monvalue.getText();
				System.out.println(text);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,214 , c1, text);

				c1++;
				}		
				
				int c2=24;
				System.out.println("the Timeslot for Tuesday is : ");				
				List<WebElement> Tue=driver.findElements(By.xpath("//*[name()='g'][@class=\"apexcharts-series apexcharts-heatmap-series\"][@seriesName=\"Tue\"]//*[name()='g']"));	
				for(WebElement monvalue:Tue) {
				Thread.sleep(550);
				String text=monvalue.getText();
				System.out.println(text);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,215 , c2, text);

				c2++;				
				}		
				
				int c3=24;
				System.out.println("the Timeslot for Wednesday is : ");		
				List<WebElement> Wed=driver.findElements(By.xpath("//*[name()='g'][@class=\"apexcharts-series apexcharts-heatmap-series\"][@seriesName=\"Wed\"]//*[name()='g']"));	
				for(WebElement monvalue:Wed) {
				Thread.sleep(550);
				String text=monvalue.getText();
				System.out.println(text);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,216 , c3, text);

				c3++;				}		
				
				
				int c4=24;
				System.out.println("the Timeslot for Thursday is : ");		
				List<WebElement> Thu=driver.findElements(By.xpath("//*[name()='g'][@class=\"apexcharts-series apexcharts-heatmap-series\"][@seriesName=\"Thu\"]//*[name()='g']"));	
				for(WebElement monvalue:Thu) {
				Thread.sleep(550);
				String text=monvalue.getText();
				System.out.println(text);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,217 , c4, text);

				c4++;				}		
				
				
				int c5=24;
				System.out.println("the Timeslot for Friday is : ");		
				List<WebElement> Fri=driver.findElements(By.xpath("//*[name()='g'][@class=\"apexcharts-series apexcharts-heatmap-series\"][@seriesName=\"Fri\"]//*[name()='g']"));	
				for(WebElement monvalue:Fri) {
				Thread.sleep(550);
				String text=monvalue.getText();
				System.out.println(text);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,218 , c5, text);

				c5++;				}		
				
				
				int c6 =24;
				System.out.println("the Timeslot for Saturday is : ");		
				List<WebElement> Sat=driver.findElements(By.xpath("//*[name()='g'][@class=\"apexcharts-series apexcharts-heatmap-series\"][@seriesName=\"Sat\"]//*[name()='g']"));	
				for(WebElement monvalue:Sat) {
				Thread.sleep(550);
				String text=monvalue.getText();
				System.out.println(text);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,219 , c6, text);

				c6++;				
				}		
				
				
				int c7=24;
				System.out.println("the Timeslot for Sunday is : ");		
				List<WebElement> Sun=driver.findElements(By.xpath("//*[name()='g'][@class=\"apexcharts-series apexcharts-heatmap-series\"][@seriesName=\"Sun\"]//*[name()='g']"));	
				for(WebElement monvalue:Sun) {
				Thread.sleep(550);
				String text=monvalue.getText();
				System.out.println(text);
				ExcelEnterDataForCovers(fi, fo, workbook, sheet, row, cell, style, path, SheetName,220 , c7, text);

				c7++;				
				}	
				
				
				
				

	
	
	
				
	}
	

}
