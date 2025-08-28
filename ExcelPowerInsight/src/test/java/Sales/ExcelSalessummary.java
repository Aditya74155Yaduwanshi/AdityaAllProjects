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
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;

import testingDashboard.UtilityComponentCOVERS;

public class ExcelSalessummary extends UtilityComponentCOVERS{

public ExcelSalessummary(WebDriver driver) {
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
			
	String path="C:\\Users\\Wenodo\\Downloads\\CompleteExcelSalesSummary.xlsx";
	String SheetName="Sales Summary ";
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
			
			
			ExcelSalessummary dr=new ExcelSalessummary(driver);
		dr.performClickOnWebelement("//li[@class=\"has-sub ng-scope\"]//a[normalize-space()='Sales']");
		Thread.sleep(3000);
		dr.performClickOnWebelement("(//li[contains(@ng-click,'PAGE_MENU_CLICK_Fn(LINE_MENU,HEADER_MENU)')])[1]//a[normalize-space()='Sales Summary']");
		Thread.sleep(3000);	
		//dr.performClickOnWebelement("//li[@class=\"has-sub ng-scope\"]//a[normalize-space()='Sales']");
		Thread.sleep(1200);
				
		
		
		//Week   we done custom   *********************
		
		// dropdown
				//Date 
		
		String lastWeek= "NO";
		
		if (lastWeek.equalsIgnoreCase("NO")) {
			
			//******************* ONLY FOR WEEKEND as per application [[ mon TO sun ]] *****************
			
			      //************ checked all condition are 100% working fine.
			
				WebElement adi3=driver.findElement(By.xpath("//div[@id='reportrange']"));
				actions.click(adi3).build().perform();
					dr.waitForElementToAppear(1000);
					dr.performClickOnWebelement("(//li[@data-range-key='Custom Date'][normalize-space()='Custom Date'])[1]");
				dr.waitForElementToAppear(1000);
				//next arrow
				dr.performClickOnWebelement("//div[@class='drp-calendar left']//th[@class='next available']");
				dr.waitForElementToAppear(1000);
		
				
				String monthANDyear="April 2025";
				
				String startDate="21";
				String endDate="27";
				for(int i=0;i<=100;i++) {
					String validate=driver.findElement(By.xpath("//div[@class='drp-calendar left']//th[@class='month']")).getText();		
					if(monthANDyear.equalsIgnoreCase(validate))
					{
						System.out.println("logic");

						dr.waitForElementToAppear(1000);
						//dr.performClickOnWebelement("(//div[@class='drp-calendar left'])[1]//td[@class='available'][normalize-space()='"+startDate+"']");
						WebElement start=driver.findElement(By.xpath("(//div[@class='drp-calendar left'])[1]//td[@class='available'][normalize-space()='"+startDate+"']"));
						actions.click(start).build().perform();
						dr.waitForElementToAppear(1000);
						if(Integer.parseInt(startDate) > Integer.parseInt(endDate)) {
							System.out.println(Integer.parseInt(startDate) +"and"+ Integer.parseInt(endDate));
							
							//dr.performClickOnWebelement("((//div[@class='drp-calendar left'])[1]//td[@class='weekend off ends available'][normalize-space()='"+endDate+"'])");
							WebElement end1=driver.findElement(By.xpath("((//div[@class='drp-calendar left'])[1]//td[@class='weekend off ends available'][normalize-space()='"+endDate+"'])"));
							actions.click(end1).build().perform();
							break;
							}
						else {
							//dr.performClickOnWebelement("(//div[@class='drp-calendar left'])[1]//td[@class='weekend available'][normalize-space()='"+endDate+"']");
							WebElement end2=driver.findElement(By.xpath("(//div[@class='drp-calendar left'])[1]//td[@class='weekend available'][normalize-space()='"+endDate+"']"));
							actions.click(end2).build().perform();
							break;
							}
					}
					else {
						dr.waitForElementToAppear(1000);
						dr.performClickOnWebelement("//div[@class='drp-calendar left']//th[@class='prev available']");
					}
				   }
				// apply
				dr.waitForElementToAppear(1000);
				dr.performClickOnWebelement("(//div[@class='drp-buttons']//button[@type='button'][normalize-space()='Apply'])[1]");
				}	
				
		else {
			
		}
			
				dr.waitForElementToAppear(3500);
		
			
		
				
				//values
			
			//String Sales=driver.findElement(By.xpath("(//div[@class='sale-details text-nowrap mb-1'])[1]//h5")).getText();		
//			String Sales=driver.findElement(By.xpath("(//div[@class='widget-content d-block'])[1]")).getText();		
//			Thread.sleep(1000);
			
			
			
			/*
			
			String SalesFull=driver.findElement(By.xpath("(//div[@class='sale-details text-nowrap mb-1'])[1]")).getText();		
			Thread.sleep(1000);
			String Sales1=driver.findElement(By.xpath("(//div[@class='sale-details text-nowrap mb-1'])[1]//h5")).getText();		
			Thread.sleep(1000);
			String Sales2=driver.findElement(By.xpath("(//div[@class='sale-details text-nowrap mb-1'])[1]//span[1]")).getText();		
			Thread.sleep(1000);
			String Sales3=driver.findElement(By.xpath("(//div[@class='sale-details text-nowrap mb-1'])[1]//span[2]")).getText();		
			
			
			System.out.println("The SalesFull is "+SalesFull);
			System.out.println("The Sales1 is "+Sales1);
			System.out.println("The Sales2 is "+Sales2);
			System.out.println("The Sales3 is "+Sales3);
			Thread.sleep(1000);
			
			/*
			    The SalesFull is 0
				vs LW 0
				vs LY 79K
				The Sales1 is 0
				The Sales2 is vs LW 0
				The Sales3 is vs LY 79K
			 */
			
			
			String excelSales=driver.findElement(By.xpath("(//div[@class='widget-content d-block'])[1]//h4")).getText();		
			Thread.sleep(700);
			String excelSalesLw=driver.findElement(By.xpath("((//div[@class='widget-content d-block'])[1]//span)[1]")).getText();		
			Thread.sleep(700);
			String excelSalesLy=driver.findElement(By.xpath("((//div[@class='widget-content d-block'])[1]//span)[2]")).getText();		
			Thread.sleep(700);
			System.out.println(excelSales);
			System.out.println(excelSalesLw);
			System.out.println(excelSalesLy);
			ExcelEnterDataForSalesSummary(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 7, 4, excelSales);
			ExcelEnterDataForSalesSummary(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 8, 5, excelSalesLw);
			ExcelEnterDataForSalesSummary(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 8, 6, excelSalesLy);

			Thread.sleep(500);

			
			
			//String COGS=driver.findElement(By.xpath("//a[@href='#!/PI_COGS_Summary']//div[@class='card widget-hover mb-0 border-t-grey']//div[@class='card-body py-0 px-3 radial-progress-card']//div//div[@class='sale-details text-nowrap mb-1']//h5")).getText();			
//			String Covers=driver.findElement(By.xpath("(//div[@class='widget-content d-block'])[2]")).getText();			
//			Thread.sleep(500);
			
			String excelCovers=driver.findElement(By.xpath("(//div[@class='widget-content d-block'])[2]//h4")).getText();		
			Thread.sleep(700);
			String excelCoversLw=driver.findElement(By.xpath("((//div[@class='widget-content d-block'])[2]//span)[1]")).getText();		
			Thread.sleep(700);
			String excelCoversLy=driver.findElement(By.xpath("((//div[@class='widget-content d-block'])[2]//span)[2]")).getText();		
			Thread.sleep(700);
			
			
			System.out.println(excelCovers);
			System.out.println(excelCoversLw);
			System.out.println(excelCoversLy);
			ExcelEnterDataForSalesSummary(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 10, 4, excelCovers);
			ExcelEnterDataForSalesSummary(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 11, 5, excelCoversLw);
			ExcelEnterDataForSalesSummary(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 11, 6, excelCoversLy);

			Thread.sleep(500);
			
			
			//String StaffCost=driver.findElement(By.xpath("//a[@href='#!/PI_Staff_Summary']//div[@class='card widget-hover mb-0 border-t-grey']//div[@class='card-body py-0 px-3 radial-progress-card']//div//div[@class='sale-details text-nowrap mb-1']//h5")).getText();
//			String SPH=driver.findElement(By.xpath("(//div[@class='widget-content d-block'])[3]")).getText();
//			Thread.sleep(500);
		
			
			String excelSPH=driver.findElement(By.xpath("(//div[@class='widget-content d-block'])[3]//h4")).getText();		
			Thread.sleep(700);
			String excelSPHLw=driver.findElement(By.xpath("((//div[@class='widget-content d-block'])[3]//span)[1]")).getText();		
			Thread.sleep(700);
			String excelSPHLy=driver.findElement(By.xpath("((//div[@class='widget-content d-block'])[3]//span)[2]")).getText();		
			Thread.sleep(700);
			
			
			System.out.println(excelSPH);
			System.out.println(excelSPHLw);
			System.out.println(excelSPHLy);
			ExcelEnterDataForSalesSummary(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 13, 4, excelSPH);
			ExcelEnterDataForSalesSummary(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 14, 5, excelSPHLw);
			ExcelEnterDataForSalesSummary(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 14, 6, excelSPHLy);

			Thread.sleep(500);
			
			//String Profit=driver.findElement(By.xpath("//a[@href='#!/PI_Weekly_P_L']//div[@class='card widget-hover mb-0 border-t-grey']//div[@class='card-body py-0 px-3 radial-progress-card']//div//div[@class='sale-details text-nowrap mb-1']//h5")).getText();		
		//	String serviceChargeCollected=driver.findElement(By.xpath("(//div[@class='widget-content d-block'])[4]")).getText();		
			
			String excelService=driver.findElement(By.xpath("(//div[@class='widget-content d-block'])[4]//h4")).getText();		
			Thread.sleep(700);
			String excelServiceLw=driver.findElement(By.xpath("((//div[@class='widget-content d-block'])[4]//span)[1]")).getText();		
			Thread.sleep(700);
			String excelServiceLy=driver.findElement(By.xpath("((//div[@class='widget-content d-block'])[4]//span)[2]")).getText();		
			Thread.sleep(700);
			String percenrageservice=driver.findElement(By.xpath("((//div[@class='widget-content d-block'])[4]//span)[3]")).getText();		
			Thread.sleep(700);
			
			System.out.println(excelService);
			System.out.println(excelServiceLw);
			System.out.println(excelServiceLy);
			System.out.println(percenrageservice);
			
			ExcelEnterDataForSalesSummary(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 16, 4, excelService);
			ExcelEnterDataForSalesSummary(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 17, 5, excelServiceLw);
			ExcelEnterDataForSalesSummary(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 17, 6, excelServiceLy);
			ExcelEnterDataForSalesSummary(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 18, 4, percenrageservice);

			Thread.sleep(500);
			
			
//			String Discount=driver.findElement(By.xpath("(//div[@class='widget-content d-block'])[5]")).getText();		
			
			String excelDiscount=driver.findElement(By.xpath("(//div[@class='widget-content d-block'])[5]//h4")).getText();		
			Thread.sleep(700);
			String excelDiscountLw=driver.findElement(By.xpath("((//div[@class='widget-content d-block'])[5]//span)[1]")).getText();		
			Thread.sleep(700);
			String excelDiscountLy=driver.findElement(By.xpath("((//div[@class='widget-content d-block'])[5]//span)[2]")).getText();		
			Thread.sleep(700);
			String percentagediscount=driver.findElement(By.xpath("((//div[@class='widget-content d-block'])[5]//span)[3]")).getText();		
			Thread.sleep(700);
			
			System.out.println(excelDiscount);
			System.out.println(excelDiscountLw);
			System.out.println(excelDiscountLy);
			System.out.println(percentagediscount);
			
			ExcelEnterDataForSalesSummary(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 20, 4, excelDiscount);
			ExcelEnterDataForSalesSummary(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 21, 5, excelDiscountLw);
			ExcelEnterDataForSalesSummary(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 21, 6, excelDiscountLy);
			ExcelEnterDataForSalesSummary(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 22, 4, percentagediscount);

			Thread.sleep(500);
			
			
//			String Voids=driver.findElement(By.xpath("(//div[@class='widget-content d-block'])[6]")).getText();		
//			Thread.sleep(500);
			
			String excelVoids=driver.findElement(By.xpath("(//div[@class='widget-content d-block'])[6]//h4")).getText();		
			Thread.sleep(700);
			String excelVoidsLw=driver.findElement(By.xpath("((//div[@class='widget-content d-block'])[6]//span)[1]")).getText();		
			Thread.sleep(700);
			String excelVoidsLy=driver.findElement(By.xpath("((//div[@class='widget-content d-block'])[6]//span)[2]")).getText();		
			Thread.sleep(700);
			String percentagevoids=driver.findElement(By.xpath("((//div[@class='widget-content d-block'])[6]//span)[3]")).getText();		
			Thread.sleep(700);
			
			System.out.println(excelVoids);
			System.out.println(excelVoidsLw);
			System.out.println(excelVoidsLy);
			System.out.println(percentagevoids);
			
			ExcelEnterDataForSalesSummary(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 24, 4, excelVoids);
			ExcelEnterDataForSalesSummary(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 25, 5, excelVoidsLw);
			ExcelEnterDataForSalesSummary(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 25, 6, excelVoidsLy);
			ExcelEnterDataForSalesSummary(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 26, 4, percentagevoids);

			Thread.sleep(1000);
		
//			System.out.println("The Sales is "+Sales);
//			System.out.println("The Covers is "+Covers);
//			System.out.println("The SPH is "+SPH);
//			System.out.println("The serviceChargeCollected is "+serviceChargeCollected);
//			System.out.println("The Discount is "+Discount);
//			System.out.println("The Voids is "+Voids);
			
	
			
//			Thread.sleep(2000);
			
			
			
			//driver.manage().window().setSize(originalSize);///(1050, 660)
			driver.manage().window().setSize(new Dimension(1050, 660));
			//Thread.sleep(4000);
			Thread.sleep(3000);
			
			//or    // Set window size to 1024x768
			//Dimension size = new Dimension(1024, 768);
			// driver.manage().window().setSize(size);
			
			
			
			
		
			System.out.println("*********  Sales Trend  *********");
			
		
			
			 WebElement element9 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[1]"));
			 Thread.sleep(1000);
			   actions.moveToElement(element9).click().build().perform();
			
			   Thread.sleep(1000);     
			   actions.moveByOffset(-420, 10).click().build().perform();//370,y->348
			   Thread.sleep(1000);     

			   
			  // Thread.sleep(2000);	
	     	  // actions.moveByOffset(130, 10).contextClick().build().perform();//370,y->348

			   int a=29;
			   for(int i=1;i<8;i++) {
				
			//   	 Thread.sleep(1000);
			//	     actions.moveByOffset(20, 0).click().build().perform();//370,y->348
					//date
					Thread.sleep(350);
					//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
					String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[1]")).getText();
					System.out.println(date);
					//current
					Thread.sleep(350);
					String current=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[1]")).getText();
					System.out.println(current);
					String currentlast=dr.lastSpaceOneWord(current);
					ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,a , 4, currentlast);
		   		//budget
					Thread.sleep(350);
					String budget=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[2]")).getText();
					System.out.println(budget);
					String budgetlast=dr.lastSpaceOneWord(budget);
					ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,a , 5, budgetlast);
					//ly
					Thread.sleep(350);
					String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[3]")).getText();
					System.out.println(ly);
					String lylast=dr.lastSpaceOneWord(ly);
					ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,a , 6, lylast);
					a++;
					//System.out.println("adi");
			//		
					if(i!=7) {
					 Thread.sleep(1000);
					 actions.moveByOffset(137, 0).click().build().perform();	
					// System.out.println(i+"adi");
					}
					
					// if(i==6) {
					// Thread.sleep(1000);
					// actions.moveByOffset(0, 0).click().build().perform();
					// System.out.println("7777");}
			   }	
			   
			   
			
			
			
			
			System.out.println("*********  covers Trend  *********");
			
			
			
			 WebElement element10 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[2]"));
			 Thread.sleep(1000);
			   actions.moveToElement(element10).click().build().perform();
			
			   Thread.sleep(1000);     
			   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
				 Thread.sleep(1000);

			  // Thread.sleep(2000);	
	     	  // actions.moveByOffset(130, 10).contextClick().build().perform();//370,y->348

			   int b=38;
			   for(int i=1;i<8;i++) {
				
			//   	 Thread.sleep(1000);
			//	     actions.moveByOffset(20, 0).click().build().perform();//370,y->348
					//date
					Thread.sleep(350);
					//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
					String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[2]")).getText();
					System.out.println(date);
					//current
					Thread.sleep(350);
					String covers=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[4]")).getText();
					System.out.println(covers);
					String coverslast=dr.lastSpaceOneWord(covers);
					ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,b , 4, coverslast);
					//budget
					Thread.sleep(350);
					String SPH=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[5]")).getText();
					System.out.println(SPH);
					String SPHlast=dr.lastSpaceOneWord(SPH);
					ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,b , 5, SPHlast);
					//ly
					Thread.sleep(350);
					String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[6]")).getText();
					System.out.println(ly);
					String lylast=dr.lastSpaceOneWord(ly);
					ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,b , 6, lylast);
					b++;
					//System.out.println("adi");
			//		
					
					if(i!=7) {
					 Thread.sleep(1000);
					 actions.moveByOffset(134, 0).click().build().perform();	
					 //System.out.println(i+"adi");
					}
					
					// if(i==6) {
					// Thread.sleep(1000);
					// actions.moveByOffset(0, 0).click().build().perform();
					// System.out.println("7777");}
			   }	
			   
			   
			   System.out.println("*********  Category Breakdown  *********");
				
				
				
				 WebElement element11 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[3]"));
				 Thread.sleep(1000);
				   actions.moveToElement(element11).click().build().perform();
				
//				   Thread.sleep(1000);     
//				   actions.moveByOffset(-400, 10).contextClick().build().perform();//370,y->348
					 Thread.sleep(1000);

				 String data2=driver.findElement(By.xpath("((//*[name()='g' and @class=\"apexcharts-series\"])[8]//*[name()='path'])[1]")).getAttribute("val");
				System.out.println(data2);
				js.executeScript("window.scrollBy(0, 80);");
				
				 Thread.sleep(1000);
				 Thread.sleep(1000);// Red one strip.
				 
				 int c=47;
				 
				 System.out.println("********* Red one rect *********");
				 
				 for(int i=1;i<=4;i++) {
					 c++;

				 try {
				 driver.findElement(By.xpath("((//*[name()='g' and @class=\"apexcharts-series\"])[8]//*[name()='path'])["+i+"]")).click();
				 Thread.sleep(1000);
				// try {
				 String current=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active']//span[@class='apexcharts-tooltip-text-y-value'])[7]")).getText();
				// String current=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active']//span[@class='apexcharts-tooltip-text-y-value'])")).getText();
				 System.out.println(current);
				 String currentValue=dr.valueFromCategoryBreakdown(current);
				 ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,c , 6, currentValue);
				 
				 }
				 catch (Exception e) {
					 System.out.println("0");
					 //String currentValue=dr.valueFromCategoryBreakdown(current);
					 ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,c , 6, "0");
					}
				 }	
					
				 Thread.sleep(1000);
				 Thread.sleep(1000);// blue one strip.
				System.out.println("********* blue one rect *********");
				int d=47;
				for(int k=1;k<=4;k++) {
					d++;
					 try {
				 driver.findElement(By.xpath("((//*[name()='g' and @class=\"apexcharts-series\"])[7]//*[name()='path'])["+k+"]")).click();
				 Thread.sleep(1000);
				// try {
				// String current2=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active']//span[@class='apexcharts-tooltip-text-y-value'])[7]")).getText();
				 String current2=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active']//span[@class='apexcharts-tooltip-text-y-value'])[7]")).getText();
				 System.out.println(current2);
				 String current2Value=dr.valueFromCategoryBreakdown(current2);
				 ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,d , 4, current2Value);
				 
				 }
				 catch (Exception e) {
						System.out.println("0");
						//String currentValue=dr.valueFromCategoryBreakdown(current);
					    ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,d , 4, "0");
						
						}
				
				 }
			 			
					
//				   
//				   for(int i=1;i<8;i++) {
//					
//				//   	 Thread.sleep(1000);
//				//	     actions.moveByOffset(20, 0).click().build().perform();//370,y->348
//						//date
//						Thread.sleep(350);
//						//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
//						String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[2]")).getText();
//						System.out.println(date);
//						test3.pass(date);
//						//current
//						Thread.sleep(350);
//						String current=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[4]")).getText();
//						System.out.println(current);
//						test3.info(current);
//						//budget
//						Thread.sleep(350);
//						String budget=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[5]")).getText();
//						System.out.println(budget);
//						test3.info(budget);
//						//ly
//						Thread.sleep(350);
//						String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[6]")).getText();
//						System.out.println(ly);
//						test3.info(ly);	
//						//System.out.println("adi");
//				//		
//						
//						if(i!=7) {
//						 Thread.sleep(1000);
//						 actions.moveByOffset(134, 0).click().build().perform();	
//						 System.out.println(i+"adi");
//						}
//						
//						// if(i==6) {
//						// Thread.sleep(1000);
//						// actions.moveByOffset(0, 0).click().build().perform();
//						// System.out.println("7777");}
//				   }	extent.flush();
//				
//			
			

			
		
	
	
		}
	
	
}
