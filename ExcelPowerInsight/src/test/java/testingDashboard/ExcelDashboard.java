package testingDashboard;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CellType;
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
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.utils.DateUtil;

public class ExcelDashboard extends UtilityComponentCOVERS {

	public ExcelDashboard(WebDriver driver) {
		super(driver);
}

	
	public static FileInputStream fi;
	public static FileOutputStream fo;
	public static XSSFWorkbook workbook;
	public static XSSFSheet sheet;
	public static XSSFRow row;
	public static XSSFCell cell;
	public static CellStyle style;   
	
	
	public static void main(String[] args) throws InterruptedException, IOException {
		
		String path="C:\\Users\\Wenodo\\Downloads\\CompleteExcelDashboard.xlsx";//CompleteExcelDashboard
		String SheetName="Dashboard";// =="Sales Summary "  != "Sales Summary" Exception in thread "main" java.lang.NullPointerException: Cannot invoke "org.apache.poi.xssf.usermodel.XSSFCell.getCellType()" because "testingDashboard.ExcelDashboard.cell" is null

		int rownum;//        just to
		int colnum;//			show names
		String data;//				while calling method.

		
		
		//     Adi to fetch the value of date from excel.....23Aug2025
		
		
		////////////////////////////////////////////////////////////////////////////////////////////
		
	
        FileInputStream fisi = new FileInputStream(path);
        XSSFWorkbook workbooki = new XSSFWorkbook(fisi);
        XSSFSheet sheeti = workbooki.getSheet(SheetName); // or workbook.getSheetAt(0)
        row=sheeti.getRow(5);
		cell =row.getCell(4);
        
        
		String formattedDate = null ;
        if (cell.getCellType() == CellType.NUMERIC) {					//🧪 Examples of Format Strings
            Date date = cell.getDateCellValue();						//Pattern	Result
         // SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");	//dd-MM-yyyy	25-05-2025
            SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy");
            formattedDate = sdf.format(date);							//yyyy/MM/dd	2025/05/25
            System.out.println("Date from Excel: " + formattedDate);	//dd MMM yyyy	25 May 2025
        } else {														//EEEE, dd MMMM yyyy	Sunday, 25 May 2025
            System.out.println("Cell is not a date.");					//yyyy-MM-dd HH:mm:ss	2025-05-25 15:30:45
        }																//hh:mm a	03:30 PM
//					row=sheet.getRow(5);								//'Today is' EEEE	Today is Sunday
//					cell =row.getCell(4);
//					String cellData=cell.getStringCellValue();
		
		
        
        
        
        String [] a=formattedDate.toString().split(" ");
		String datei=a[0].trim();
		String monthi=a[1].trim();
		String yeari=a[2].trim();
		//System.out.println(datei+monthi+ "        "+yeari);
		
		/////////////////////////////////////////////////////////////////////////////////////////////
		
		
		
		
	    System.setProperty("webdriver.chrome.driver",
				"C:\\\\Users\\\\Wenodo\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");	
	   
	    
//	    ChromeOptions options = new ChromeOptions();
//		   options.addArguments("--headless"); // Run in headless mode
//	       // options.addArguments("--disable-gpu"); // Recommended for Windows
//				WebDriver driver = new ChromeDriver(options);
	    
	    
	    
	     WebDriver driver=new ChromeDriver();
	driver.get("https://app.wenodo.com");//https://testing.wenodo.com  //https://testing.wenodo.com
	//driver.manage().window().maximize();
	
//	Thread.sleep(1000);
//
//	Dimension originalSize = driver.manage().window().getSize();
//	driver.manage().window().maximize();
//	System.out.println(originalSize);

	
	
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
	Thread.sleep(2000);
	Actions actions = new Actions(driver);
	
	
	ExcelDashboard dr=new ExcelDashboard(driver);
//	//month select
//	dr.performClickOnWebelement("(//div[@class='col-auto mobile-none'])//label[2]");
//	//  1->week  2->month  3->period  4->quarter
//	dr.waitForElementToAppear(1600);
//	dr.performClickOnWebelement("(//input[@name='START_DATE'])[1]");
//	WebElement adi=driver.findElement(By.xpath("(//input[@name='START_DATE'])[1]"));
//	actions.click(adi).build().perform();
//	dr.waitForElementToAppear(1200);
//	// select year
//	dr.performClickOnWebelement("(//th[@class='datepicker-switch'])[2]");
//	String year="2024";
//	dr.waitForElementToAppear(1200);
//	dr.performClickOnWebelement("//span[@class='year'][normalize-space()='"+year+"']");
//	String month="Jan";
//	dr.waitForElementToAppear(1200);
//	dr.performClickOnWebelement("//td[@colspan=\"7\"]//span[normalize-space()='"+month+"']");
//	dr.waitForElementToAppear(3500);

	
	//Week      ***********WORKING FINE  value is correct updatring ************
	
	// by default week selected so for now comment it.
	dr.performClickOnWebelement("(//div[@class='col-auto mobile-none'])//label[1]");
	//  1->week  2->month  3->period  4->quarter
			//Date 
			WebElement adi3=driver.findElement(By.xpath("//input[@class='week-picker week-picker-disabled']"));
			actions.click(adi3).build().perform();
				dr.waitForElementToAppear(1500);
				dr.performClickOnWebelement("//th[@class='datepicker-switch' and @colspan='6']");
			dr.waitForElementToAppear(1000);
			dr.performClickOnWebelement("(//th[@class='datepicker-switch' and @colspan='5'])[1]");
			dr.waitForElementToAppear(1000);
			//String year="2025";
			String year=yeari;
			dr.waitForElementToAppear(1000);
			dr.performClickOnWebelement("//td[@colspan=\"7\"]//span[normalize-space()='"+year+"']");
			//String month="May";
			String month=monthi;
			dr.waitForElementToAppear(1000);
			dr.performClickOnWebelement("//td[@colspan=\"7\"]//span[normalize-space()='"+month+"']");
			dr.waitForElementToAppear(1000);
			//String datee ="12";
			String datee =datei;
			// driver.findElement(By.xpath("//input[@id='username'] | //input[@id='email']"));  
			//input[@id='username' or @id='email']        example of OR in xpath

			//dr.performClickOnWebelement("//td[@class='day'][normalize-space()='"+datee+"'] | //td[@class='today day'][normalize-space()='"+datee+"']");
			dr.performClickOnWebelement("//td[@class='day'][normalize-space()='"+datee+"'] | //td[@class='today day'][normalize-space()='"+datee+"']  | //td[@class='active day'][normalize-space()='"+datee+"']");
			
			// but for today date its class='today date'
			//     //td[@class='cw'][normalize-space()='9']  for a week in selected month and year.
			dr.waitForElementToAppear(3500);
			

	
//			Thread.sleep(70000);
//			Thread.sleep(70000);
	
	 
//	try {
		
	
	
	    //values

	//String Sales=driver.findElement(By.xpath("(//div[@class='sale-details text-nowrap mb-1'])[1]//h5")).getText();		
//	String Sales=driver.findElement(By.xpath("(//div[@class='sale-details text-nowrap mb-1'])[1]")).getText();		
//	Thread.sleep(2000);
	
	String excelSales = driver.findElement(By.xpath("(//div[@class='sale-details text-nowrap mb-1'])[1]//h5")).getText();		
	Thread.sleep(700);
	String excelSalesLw=driver.findElement(By.xpath("((//div[@class='sale-details text-nowrap mb-1'])[1]//span)[1]")).getText();		
	Thread.sleep(700);
	String excelSalesLy=driver.findElement(By.xpath("((//div[@class='sale-details text-nowrap mb-1'])[1]//span)[2]")).getText();		
	Thread.sleep(700);
	
	String excelSalesLwlast=dr.lastSpaceOneWord(excelSalesLw);
	String excelSalesLylast=dr.lastSpaceOneWord(excelSalesLy);

//	System.out.println(excelSales);
//	System.out.println(excelSalesLw);
//	System.out.println(excelSalesLy);
	System.out.println(excelSales);
	System.out.println(excelSalesLwlast);
	System.out.println(excelSalesLylast);

	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 8, 4, excelSales);
	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 8, 5, excelSalesLwlast);
	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 8, 6, excelSalesLylast);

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
	
	
	
	
	
	//String COGS=driver.findElement(By.xpath("//a[@href='#!/PI_COGS_Summary']//div[@class='card widget-hover mb-0 border-t-grey']//div[@class='card-body py-0 px-3 radial-progress-card']//div//div[@class='sale-details text-nowrap mb-1']//h5")).getText();			
//	String COGS=driver.findElement(By.xpath("//a[@href='#!/PI_COGS_Summary']//div[@class='card widget-hover mb-0 border-t-grey']//div[@class='card-body py-0 px-3 radial-progress-card']//div//div[@class='sale-details text-nowrap mb-1']")).getText();			
//	Thread.sleep(2000);
    
	String excelCOGS=driver.findElement(By.xpath("//a[@href='#!/PI_COGS_Summary']//div[@class='card widget-hover mb-0 border-t-grey']//div[@class='card-body py-0 px-3 radial-progress-card']//div//div[@class='sale-details text-nowrap mb-1']//h5")).getText();		
	Thread.sleep(700);
	String excelCOGSLw=driver.findElement(By.xpath("(//a[@href='#!/PI_COGS_Summary']//div[@class='card widget-hover mb-0 border-t-grey']//div[@class='card-body py-0 px-3 radial-progress-card']//div//div[@class='sale-details text-nowrap mb-1']//span)[1]")).getText();		
	Thread.sleep(700);
	String excelCOGSLy=driver.findElement(By.xpath("(//a[@href='#!/PI_COGS_Summary']//div[@class='card widget-hover mb-0 border-t-grey']//div[@class='card-body py-0 px-3 radial-progress-card']//div//div[@class='sale-details text-nowrap mb-1']//span)[2]")).getText();		
	Thread.sleep(700);

	String excelCOGSLwlast=dr.lastSpaceOneWord(excelCOGSLw);
	String excelCOGSLylast=dr.lastSpaceOneWord(excelCOGSLy);


	
//	System.out.println(excelCOGS);
//	System.out.println(excelCOGSLw);
//	System.out.println(excelCOGSLy);

	System.out.println(excelCOGS);
	System.out.println(excelCOGSLwlast);
	System.out.println(excelCOGSLylast);
    ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 9, 4, excelCOGS);
	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 9, 5, excelCOGSLwlast);
	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 9, 6, excelCOGSLylast);

    
	
	//String StaffCost=driver.findElement(By.xpath("//a[@href='#!/PI_Staff_Summary']//div[@class='card widget-hover mb-0 border-t-grey']//div[@class='card-body py-0 px-3 radial-progress-card']//div//div[@class='sale-details text-nowrap mb-1']//h5")).getText();
//	String StaffCost=driver.findElement(By.xpath("//a[@href='#!/PI_Staff_Summary']//div[@class='card widget-hover mb-0 border-t-grey']//div[@class='card-body py-0 px-3 radial-progress-card']//div//div[@class='sale-details text-nowrap mb-1']")).getText();
//	Thread.sleep(2000);
	
	String excelStaffCost=driver.findElement(By.xpath("//a[@href='#!/PI_Staff_Summary']//div[@class='card widget-hover mb-0 border-t-grey']//div[@class='card-body py-0 px-3 radial-progress-card']//div//div[@class='sale-details text-nowrap mb-1']//h5")).getText();		
	Thread.sleep(700);
	String excelStaffCostLw=driver.findElement(By.xpath("(//a[@href='#!/PI_Staff_Summary']//div[@class='card widget-hover mb-0 border-t-grey']//div[@class='card-body py-0 px-3 radial-progress-card']//div//div[@class='sale-details text-nowrap mb-1']//span)[1]")).getText();		
	Thread.sleep(700);
	String excelStaffCostLy=driver.findElement(By.xpath("(//a[@href='#!/PI_Staff_Summary']//div[@class='card widget-hover mb-0 border-t-grey']//div[@class='card-body py-0 px-3 radial-progress-card']//div//div[@class='sale-details text-nowrap mb-1']//span)[2]")).getText();		
	Thread.sleep(700);
    	
	String excelStaffCostLwlast=dr.lastSpaceOneWord(excelStaffCostLw);
	String excelStaffCostLylast=dr.lastSpaceOneWord(excelStaffCostLy);

//	System.out.println(excelStaffCost);
//	System.out.println(excelStaffCostLw);
//	System.out.println(excelStaffCostLy);

	System.out.println(excelStaffCost);
	System.out.println(excelStaffCostLwlast);
	System.out.println(excelStaffCostLylast);
    ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 10, 4, excelStaffCost);
	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 10, 5, excelStaffCostLwlast);
	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 10, 6, excelStaffCostLylast);

	//String Profit=driver.findElement(By.xpath("//a[@href='#!/PI_Weekly_P_L']//div[@class='card widget-hover mb-0 border-t-grey']//div[@class='card-body py-0 px-3 radial-progress-card']//div//div[@class='sale-details text-nowrap mb-1']//h5")).getText();		
//	String Profit=driver.findElement(By.xpath("//a[@href='#!/PI_Weekly_P_L']//div[@class='card widget-hover mb-0 border-t-grey']//div[@class='card-body py-0 px-3 radial-progress-card']//div//div[@class='sale-details text-nowrap mb-1']")).getText();		
//	Thread.sleep(2000);
	
	String excelProfit=driver.findElement(By.xpath("//a[@href='#!/PI_Weekly_P_L']//div[@class='card widget-hover mb-0 border-t-grey']//div[@class='card-body py-0 px-3 radial-progress-card']//div//div[@class='sale-details text-nowrap mb-1']//h5")).getText();		
	Thread.sleep(700);
	String excelProfitLw=driver.findElement(By.xpath("(//a[@href='#!/PI_Weekly_P_L']//div[@class='card widget-hover mb-0 border-t-grey']//div[@class='card-body py-0 px-3 radial-progress-card']//div//div[@class='sale-details text-nowrap mb-1']//span)[1]")).getText();		
	Thread.sleep(700);
	String excelProfitLy=driver.findElement(By.xpath("(//a[@href='#!/PI_Weekly_P_L']//div[@class='card widget-hover mb-0 border-t-grey']//div[@class='card-body py-0 px-3 radial-progress-card']//div//div[@class='sale-details text-nowrap mb-1']//span)[2]")).getText();		
	Thread.sleep(700);
	
	String excelProfitLwlast=dr.lastSpaceOneWord(excelProfitLw);
	String excelProfitLylast=dr.lastSpaceOneWord(excelProfitLy);

//	System.out.println(excelProfit);
//	System.out.println(excelProfitLw);
//	System.out.println(excelProfitLy);
	                                    
	System.out.println(excelProfit);
	System.out.println(excelProfitLwlast);
	System.out.println(excelProfitLylast);
	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 11, 4, excelProfit);
	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 11, 5, excelProfitLwlast);
	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 11, 6, excelProfitLylast);

	
	
	
	
//	System.out.println("The Sales is "+Sales);
//    System.out.println("The COGS is "+COGS);
//    System.out.println("The StaffCost is "+StaffCost);
//    System.out.println("The Profit is "+Profit);
//
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 8, 4, Sales);
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 9, 4, COGS);
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 10, 4, StaffCost);
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 11, 4, Profit);

	System.out.println("finish excel adi");
//	}
//	catch (Exception e) {
//	}
  
    
	

    
    
//    
//    
//						/*
//						System.out.println("*********  Small sales Graph  *********");
//						
//						
//						 WebElement elementSmallSales = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[1]"));
//						 Thread.sleep(3000);
//					      actions.moveToElement(elementSmallSales).build().perform();
//					  
//					      Thread.sleep(3000);     
//					      actions.moveByOffset(-30, 10).build().perform();//370,y->348
//					      Thread.sleep(2000);
//					
//					      for(int i=1;i<5;i++) {
//							
//					      	 
//								//date
//								Thread.sleep(500);
//								System.out.println(driver.findElement(By.xpath("((//div[@class='apexcharts-tooltip apexcharts-theme-light'])[1]//div[1])[1]")).getText());
//								Thread.sleep(500);
//								System.out.println(driver.findElement(By.xpath("((((//div[@class='apexcharts-tooltip apexcharts-theme-light'])[1]//div[1])[2]//div)[1]//span)[2]")).getText());
//								Thread.sleep(1000);
//							     actions.moveByOffset(25, 0).build().perform();//370,y->348
//					      }
//						*/
//	
//	
//	
//    
//   // try {
//
//	// Yesterday's Snapshot
////	String Ysales=driver.findElement(By.xpath("(//div[@class='card CUSTOM_HTH p-0 m-0'])[1]")).getText();			
////	Thread.sleep(1000);
//	
//	
//	String YsalesStrip=driver.findElement(By.xpath("(//div[@class='card CUSTOM_HTH p-0 m-0'])[1]//div//div//h6")).getText();			
//	Thread.sleep(350);
//	String YsalesLW=driver.findElement(By.xpath("((//div[@class='card CUSTOM_HTH p-0 m-0'])[1]//div[2]//span)[2]")).getText();			
//	Thread.sleep(350);
//	String YsalesWTD=driver.findElement(By.xpath("((//div[@class='card CUSTOM_HTH p-0 m-0'])[1]//div[2]//span)[3]")).getText();			
//	Thread.sleep(350);
//	String YsalesLY=driver.findElement(By.xpath("((//div[@class='card CUSTOM_HTH p-0 m-0'])[1]//div[2]//span)[5]")).getText();			
//	Thread.sleep(350);
//	String YsalesMTD=driver.findElement(By.xpath("((//div[@class='card CUSTOM_HTH p-0 m-0'])[1]//div[2]//span)[6]")).getText();			
//	Thread.sleep(350);
//	 
//
//	String YsalesLWlast=dr.lastSpaceOneWord(YsalesLW);
//	String YsalesWTDlast=dr.lastSpaceOneWord(YsalesWTD);
//	String YsalesLYlast=dr.lastSpaceOneWord(YsalesLY);
//	String YsalesMTDlast=dr.lastSpaceOneWord(YsalesMTD);
//
//
//	
//	System.out.println("The YsalesStrip is "+YsalesStrip);
//	System.out.println("The YsalesLW is "+YsalesLWlast);
//	System.out.println("The YsalesWTD is "+YsalesWTDlast);
//	System.out.println("The YsalesLY is "+YsalesLYlast);
//	System.out.println("The YsalesMTD is "+YsalesMTDlast);
//	
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 14, 4, YsalesStrip);
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 15, 4, YsalesLWlast);
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 16, 4, YsalesLYlast);
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 17, 4, YsalesWTDlast);
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 18, 4, YsalesMTDlast);
//	
//	
//	
//	/*
//	
//	 String YsalesStrip=driver.findElement(By.xpath("(//div[@class='card p-0 m-0'])[1]//div//div//h6")).getText();			
//	Thread.sleep(1000);
//	String YsalesLW=driver.findElement(By.xpath("((//div[@class='card p-0 m-0'])[1]//div[2]//span)[2]")).getText();			
//	Thread.sleep(1000);
//	String YsalesWTD=driver.findElement(By.xpath("((//div[@class='card p-0 m-0'])[1]//div[2]//span)[3]")).getText();			
//	Thread.sleep(1000);
//	String YsalesLY=driver.findElement(By.xpath("((//div[@class='card p-0 m-0'])[1]//div[2]//span)[5]")).getText();			
//	Thread.sleep(1000);
//	String YsalesMTD=driver.findElement(By.xpath("((//div[@class='card p-0 m-0'])[1]//div[2]//span)[6]")).getText();			
//	Thread.sleep(1000);
//	 
//	System.out.println("The YsalesStrip is "+YsalesStrip);
//	System.out.println("The YsalesLW is "+YsalesLW);
//	System.out.println("The YsalesWTD is "+YsalesWTD);
//	System.out.println("The YsalesLY is "+YsalesLY);
//	System.out.println("The YsalesMTD is "+YsalesMTD);
//	
//	
//			The Ysales is Sales
//			0
//			LW 0%
//			WTD 0
//			LY 100%
//			MTD 0
//	
//			The YsalesStrip is 0
//			The YsalesLW is 0%
//			The YsalesWTD is WTD 0
//			The YsalesLY is 100%
//			The YsalesMTD is MTD 0
//	 * 
//	 */
//	
//	
//	
//	
//	
////	String Ycovers=driver.findElement(By.xpath("(//div[@class='card CUSTOM_HTH p-0 m-0'])[2]")).getText();
////	Thread.sleep(1000);
//
//	String YcoversStrip=driver.findElement(By.xpath("(//div[@class='card CUSTOM_HTH p-0 m-0'])[2]//div//div//h6")).getText();			
//	Thread.sleep(350);
//	String YcoversLW=driver.findElement(By.xpath("((//div[@class='card CUSTOM_HTH p-0 m-0'])[2]//div[2]//span)[2]")).getText();			
//	Thread.sleep(350);
//	String YcoversWTD=driver.findElement(By.xpath("((//div[@class='card CUSTOM_HTH p-0 m-0'])[2]//div[2]//span)[3]")).getText();			
//	Thread.sleep(350);
//	String YcoversLY=driver.findElement(By.xpath("((//div[@class='card CUSTOM_HTH p-0 m-0'])[2]//div[2]//span)[5]")).getText();			
//	Thread.sleep(350);
//	String YcoversMTD=driver.findElement(By.xpath("((//div[@class='card CUSTOM_HTH p-0 m-0'])[2]//div[2]//span)[6]")).getText();			
//	Thread.sleep(350);
//	 
//	String YcoversLWlast=dr.lastSpaceOneWord(YcoversLW);
//	String YcoversWTDlast=dr.lastSpaceOneWord(YcoversWTD);
//	String YcoversLYlast=dr.lastSpaceOneWord(YcoversLY);
//	String YcoversMTDlast=dr.lastSpaceOneWord(YcoversMTD);
//
//	
//	
//	System.out.println("The YcoversStrip is "+YcoversStrip);
//	System.out.println("The YsalesLW is "+YcoversLWlast);
//	System.out.println("The YcoversLY is "+YcoversLYlast);
//	System.out.println("The YcoversWTD is "+YcoversWTDlast);
//	System.out.println("The YcoversMTD is "+YcoversMTDlast);
//	
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 21, 4, YcoversStrip);
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 22, 4, YcoversLWlast);
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 23, 4, YcoversLYlast);
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 24, 4, YcoversWTDlast);
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 25, 4, YcoversMTDlast);
//	
//	
//	
//	
//	
//	
//	
////	String Yspend=driver.findElement(By.xpath("(//div[@class='card CUSTOM_HTH p-0 m-0'])[3]")).getText();		
////	Thread.sleep(1000);
//	
//
//	String YspendStrip=driver.findElement(By.xpath("(//div[@class='card CUSTOM_HTH p-0 m-0'])[3]//div//div//h6")).getText();			
//	Thread.sleep(350);
//	String YspendLW=driver.findElement(By.xpath("(((//div[@class='card CUSTOM_HTH p-0 m-0'])[3]//div)[4]//span)[2]")).getText();			
//	Thread.sleep(350);
//	String YspendLY=driver.findElement(By.xpath("(((//div[@class='card CUSTOM_HTH p-0 m-0'])[3]//div)[5]//span)[2]")).getText();			
//	Thread.sleep(350);
//	String YdiscountBreakfast=driver.findElement(By.xpath("//li[@data-bs-original-title='Breakfast']//span[@class='ng-binding']")).getText();			
//	Thread.sleep(350);
//	String YdiscountLunch=driver.findElement(By.xpath("//li[@data-bs-original-title='Lunch']//span[@class='ng-binding']")).getText();			
//	Thread.sleep(350);
//	String YdiscountDinner=driver.findElement(By.xpath("//li[@data-bs-original-title='Dinner']//span[@class='ng-binding']")).getText();			
//	Thread.sleep(350);
//	
//	String YspendLWlast=dr.lastSpaceOneWord(YspendLW);
//	String YspendLYlast=dr.lastSpaceOneWord(YspendLY);
//	
//	
//	System.out.println("The YspendStrip is "+YspendStrip);
//	System.out.println("The YspendLW is "+YspendLWlast);
//	System.out.println("The YdiscountLY is "+YspendLYlast);
//	System.out.println("The YdiscountBreakfast is "+YdiscountBreakfast);
//	System.out.println("The YdiscountLunch is "+YdiscountLunch);
//	System.out.println("The YdiscountDinner is "+YdiscountDinner);
//
//	
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 27, 4, YspendStrip);
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 28, 4, YspendLW);
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 29, 4, YspendLY);
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 30, 4, YdiscountBreakfast);
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 31, 4, YdiscountLunch);
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 32, 4, YdiscountDinner);
//	
//	
//	
////	String Yservice=driver.findElement(By.xpath("(//div[@class='card CUSTOM_HTH p-0 m-0'])[4]")).getText();			
////	Thread.sleep(1000);
//	
//	String YserviceStrip=driver.findElement(By.xpath("(//div[@class='card CUSTOM_HTH p-0 m-0'])[4]//div//div//h6")).getText();			
//	Thread.sleep(350);
//	String YserviceLW=driver.findElement(By.xpath("((//div[@class='card CUSTOM_HTH p-0 m-0'])[4]//div[2]//span)[2]")).getText();			
//	Thread.sleep(350);
//	String YserviceWTD=driver.findElement(By.xpath("((//div[@class='card CUSTOM_HTH p-0 m-0'])[4]//div[2]//span)[3]")).getText();			
//	Thread.sleep(350);
//	String YserviceLY=driver.findElement(By.xpath("((//div[@class='card CUSTOM_HTH p-0 m-0'])[4]//div[2]//span)[5]")).getText();			
//	Thread.sleep(350);
//	String YserviceMTD=driver.findElement(By.xpath("((//div[@class='card CUSTOM_HTH p-0 m-0'])[4]//div[2]//span)[6]")).getText();			
//	Thread.sleep(350);
//	 
//
//	String YserviceWTDlast=dr.lastSpaceOneWord(YserviceWTD);
//	String YserviceMTDlast=dr.lastSpaceOneWord(YserviceMTD);
//	
//	
//	System.out.println("The YserviceStrip is "+YserviceStrip);
//	System.out.println("The YserviceLW is "+YserviceLW);
//	System.out.println("The YserviceLY is "+YserviceLY);
//	System.out.println("The YserviceWTD is "+YserviceWTDlast);
//	System.out.println("The YserviceMTD is "+YserviceMTDlast);
//	
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 35, 4, YserviceStrip);
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 36, 4, YserviceLW);
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 37, 4, YserviceLY);
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 38, 4, YserviceWTDlast);
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 39, 4, YserviceMTDlast);
//	
//	
//	
//	
//	
//	
//	
//	
////	String Ydiscount=driver.findElement(By.xpath("(//div[@class='card CUSTOM_HTH p-0 m-0'])[5]")).getText();
////	Thread.sleep(1000);
//	
//	String YdiscountStrip=driver.findElement(By.xpath("(//div[@class='card CUSTOM_HTH p-0 m-0'])[5]//div//div//h6")).getText();			
//	Thread.sleep(350);
//	String YdiscountLW=driver.findElement(By.xpath("((//div[@class='card CUSTOM_HTH p-0 m-0'])[5]//div[2]//span)[2]")).getText();			
//	Thread.sleep(350);
//	String YdiscountWTD=driver.findElement(By.xpath("((//div[@class='card CUSTOM_HTH p-0 m-0'])[5]//div[2]//span)[3]")).getText();			
//	Thread.sleep(350);
//	String YdiscountLY=driver.findElement(By.xpath("((//div[@class='card CUSTOM_HTH p-0 m-0'])[5]//div[2]//span)[5]")).getText();			
//	Thread.sleep(350);
//	String YdiscountMTD=driver.findElement(By.xpath("((//div[@class='card CUSTOM_HTH p-0 m-0'])[5]//div[2]//span)[6]")).getText();			
//	Thread.sleep(350);
//	 
//
//	String YdiscountWTDlast=dr.lastSpaceOneWord(YdiscountWTD);
//	String YdiscountMTDlast=dr.lastSpaceOneWord(YdiscountMTD);
//
//	
//	System.out.println("The YdiscountStrip is "+YdiscountStrip);
//	System.out.println("The YdiscountLW is "+YdiscountLW);
//	System.out.println("The YdiscountLY is "+YdiscountLY);
//	System.out.println("The YdiscountWTD is "+YdiscountWTDlast);
//	System.out.println("The YdiscountMTD is "+YdiscountMTDlast);
//	
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 42, 4, YdiscountStrip);
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 43, 4, YdiscountLW);
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 44, 4, YdiscountLY);
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 45, 4, YdiscountWTDlast);
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 46, 4, YdiscountMTDlast);
//	
//	
//	
//	
//	
//	
//	
////	String Yvoids=driver.findElement(By.xpath("(//div[@class='card CUSTOM_HTH p-0 m-0'])[6]")).getText();		
////	Thread.sleep(1000);
//	
//	String YvoidsStrip=driver.findElement(By.xpath("(//div[@class='card CUSTOM_HTH p-0 m-0'])[6]//div//div//h6")).getText();			
//	Thread.sleep(350);
//	String YvoidsLW=driver.findElement(By.xpath("((//div[@class='card CUSTOM_HTH p-0 m-0'])[6]//div[2]//span)[2]")).getText();			
//	Thread.sleep(350);
//	String YvoidsWTD=driver.findElement(By.xpath("((//div[@class='card CUSTOM_HTH p-0 m-0'])[6]//div[2]//span)[3]")).getText();			
//	Thread.sleep(350);
//	String YvoidsLY=driver.findElement(By.xpath("((//div[@class='card CUSTOM_HTH p-0 m-0'])[6]//div[2]//span)[5]")).getText();			
//	Thread.sleep(350);
//	String YvoidsMTD=driver.findElement(By.xpath("((//div[@class='card CUSTOM_HTH p-0 m-0'])[6]//div[2]//span)[6]")).getText();			
//	Thread.sleep(350);
//	 
//	
//	String YvoidsWTDlast=dr.lastSpaceOneWord(YvoidsWTD);
//	String YvoidsMTDlast=dr.lastSpaceOneWord(YvoidsMTD);
//	
//	System.out.println("The YvoidsStrip is "+YvoidsStrip);
//	System.out.println("The YvoidsLW is "+YvoidsLW);
//	System.out.println("The YvoidsLY is "+YvoidsLY);
//	System.out.println("The YvoidsWTD is "+YvoidsWTDlast);
//	System.out.println("The YvoidsMTD is "+YvoidsMTDlast);
//	
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 49, 4, YvoidsStrip);
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 50, 4, YvoidsLW);
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 51, 4, YvoidsLY);
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 52, 4, YvoidsWTDlast);
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 53, 4, YvoidsMTDlast);
//	
//	
//	
//	
//	
//	
//	
////	System.out.println("The Ysales is "   +Ysales);
////	System.out.println("The Ycovers is "  +Ycovers);
////	System.out.println("The Yspend is "   +Yspend);
////	System.out.println("The Yservice is " +Yservice);
////	System.out.println("The Ydiscount is "+Ydiscount);
////	System.out.println("The Yvoids is "   +Yvoids);
////	
////	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 14, 4, Ysales);
////	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 21, 4, Ycovers);
////	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 27, 4, Yspend);
////	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 35, 4, Yservice);
////	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 42, 4, Ydiscount);
////	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 49, 4, Yvoids);
//
//	System.out.println("adi yesterday shots done.");
//
//	
//   // }
//   // catch (Exception e) {
//   // 	extent.flush();
//   //	}
//    
//			 Thread.sleep(3000);
//
//			driver.manage().window().setSize(new Dimension(900, 660));
//			 Thread.sleep(3000);
//
//			
//    
//			
//			System.out.println("*********  Small sales Graph  *********");
//			
//			
//			 WebElement elementSmallSales = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[1]"));
//			 Thread.sleep(3000);
//		      actions.moveToElement(elementSmallSales).build().perform();
//		  
//		      Thread.sleep(3000);     
//		      actions.moveByOffset(-125, 10).build().perform();//370,y->348
//		      Thread.sleep(2000);
//		      int aa=181;
//		      for(int i=1;i<6;i++) {
//				
//		      	 
//					//date
//					Thread.sleep(500);
//					//System.out.println(driver.findElement(By.xpath("((//div[@class='apexcharts-tooltip apexcharts-theme-light'])[1]//div[1])[1]")).getText());
//					System.out.println(driver.findElement(By.xpath("(//div[@class=\"apexcharts-tooltip-title\"])[1]")).getText());
//					Thread.sleep(500);
//					//System.out.println(driver.findElement(By.xpath("((((//div[@class='apexcharts-tooltip apexcharts-theme-light'])[1]//div[1])[2]//div)[1]//span)[2]")).getText());
//					
//					//System.out.println(driver.findElement(By.xpath("(//div[@class=\"apexcharts-tooltip-y-group\"])[1]")).getText());
//					String value=driver.findElement(By.xpath("(//div[@class=\"apexcharts-tooltip-y-group\"])[1]")).getText();
//					String week5values=dr.lastSpaceOneWord(value);
//					ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, aa, 1, week5values);
//					aa++;
//					Thread.sleep(1000);
//				     actions.moveByOffset(60, 0).build().perform();//370,y->348
//		      }
//		      Thread.sleep(2000);
//
//
//				System.out.println("*********  Small COGS Graph  *********");
//
//				 WebElement elementSmallCOGS = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[2]"));
//				 Thread.sleep(3000);
//			      actions.moveToElement(elementSmallCOGS).build().perform();
//			  
//			      Thread.sleep(3000);     
//			      actions.moveByOffset(-125, 10).build().perform();//370,y->348
//			      Thread.sleep(2000);
//			      int ab=181;
//			      for(int i=1;i<6;i++) {
//					
//			      	 
//						//date
//						Thread.sleep(500);
//						//System.out.println(driver.findElement(By.xpath("((//div[@class='apexcharts-tooltip apexcharts-theme-light'])[1]//div[1])[1]")).getText());
//						System.out.println(driver.findElement(By.xpath("(//div[@class=\"apexcharts-tooltip-title\"])[2]")).getText());
//						Thread.sleep(500);
//						//System.out.println(driver.findElement(By.xpath("((((//div[@class='apexcharts-tooltip apexcharts-theme-light'])[1]//div[1])[2]//div)[1]//span)[2]")).getText());
//						
//						//System.out.println(driver.findElement(By.xpath("(//div[@class=\"apexcharts-tooltip-y-group\"])[2]")).getText());
//						String value=driver.findElement(By.xpath("(//div[@class=\"apexcharts-tooltip-y-group\"])[2]")).getText();
//						String week5values=dr.lastSpaceOneWord(value);
//						ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, ab, 2, week5values);
//						ab++;
//						Thread.sleep(1000);
//					     actions.moveByOffset(60, 0).build().perform();//370,y->348
//			      }
////			      Thread.sleep(2000);
////			      js.executeScript("window.scrollBy(0,200)");    no need
////			      Thread.sleep(2000);
//
//
//					System.out.println("*********  Small StaffCost Graph  *********");
//
//					 WebElement elementSmallStaff = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[3]"));
//					 Thread.sleep(3000);
//				      actions.moveToElement(elementSmallStaff).build().perform();
//				  
//				      Thread.sleep(3000);     
//				      actions.moveByOffset(-125, 0).build().perform();//370,y->348
//				      Thread.sleep(2000);
//				      int ac=181;
//				      for(int i=1;i<6;i++) {
//						
//				      	 
//							//date
//							Thread.sleep(500);
//							//System.out.println(driver.findElement(By.xpath("((//div[@class='apexcharts-tooltip apexcharts-theme-light'])[1]//div[1])[1]")).getText());
//							System.out.println(driver.findElement(By.xpath("(//div[@class=\"apexcharts-tooltip-title\"])[3]")).getText());
//							Thread.sleep(500);
//							//System.out.println(driver.findElement(By.xpath("((((//div[@class='apexcharts-tooltip apexcharts-theme-light'])[1]//div[1])[2]//div)[1]//span)[2]")).getText());
//							
//							//System.out.println(driver.findElement(By.xpath("(//div[@class=\"apexcharts-tooltip-y-group\"])[3]")).getText());
//							String value=driver.findElement(By.xpath("(//div[@class=\"apexcharts-tooltip-y-group\"])[3]")).getText();
//							String week5values=dr.lastSpaceOneWord(value);
//							ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, ac, 3, week5values);
//							ac++;
//							Thread.sleep(1000);
//						     actions.moveByOffset(60, 0).build().perform();//370,y->348
//				      }
//				      Thread.sleep(2000);
//
//					
//				      System.out.println("*********  Small Profit Graph  *********");
//
//						 WebElement elementSmallProfit = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[4]"));
//						 Thread.sleep(3000);
//					      actions.moveToElement(elementSmallProfit).build().perform();
//					  
//					      Thread.sleep(3000);     
//					      actions.moveByOffset(-125, 0).build().perform();//370,y->348
//					      Thread.sleep(2000);
//					      int ad2=181;
//					      for(int i=1;i<6;i++) {
//							
//					      	 
//								//date
//								Thread.sleep(500);
//								//System.out.println(driver.findElement(By.xpath("((//div[@class='apexcharts-tooltip apexcharts-theme-light'])[1]//div[1])[1]")).getText());
//								System.out.println(driver.findElement(By.xpath("(//div[@class=\"apexcharts-tooltip-title\"])[4]")).getText());
//								Thread.sleep(500);
//								//System.out.println(driver.findElement(By.xpath("((((//div[@class='apexcharts-tooltip apexcharts-theme-light'])[1]//div[1])[2]//div)[1]//span)[2]")).getText());
//								
//								//System.out.println(driver.findElement(By.xpath("(//div[@class=\"apexcharts-tooltip-y-group\"])[4]")).getText());
//								String value=driver.findElement(By.xpath("(//div[@class=\"apexcharts-tooltip-y-group\"])[4]")).getText();
//								String week5values=dr.lastSpaceOneWord(value);
//								ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, ad2, 4, week5values);
//								ad2++;
//								Thread.sleep(1000);
//							     actions.moveByOffset(60, 0).build().perform();//370,y->348
//					      }
//					      Thread.sleep(2000);
// 
//		      /*
//		       * *********  Small sales Graph  *********
//24 Feb 2025 - 02 Mar 2025
//Net Sales : 131,422
//03 Mar 2025 - 09 Mar 2025
//Net Sales : 117,987
//10 Mar 2025 - 16 Mar 2025
//Net Sales : 112,917
//17 Mar 2025 - 23 Mar 2025
//Net Sales : 113,040
//24 Mar 2025 - 30 Mar 2025
//Net Sales : 142,714
//24 Feb 2025 - 02 Mar 2025
//COGS : 34,015
//03 Mar 2025 - 09 Mar 2025
//COGS : 31,004
//10 Mar 2025 - 16 Mar 2025
//COGS : 30,904
//17 Mar 2025 - 23 Mar 2025
//COGS : 27,786
//24 Mar 2025 - 30 Mar 2025
//COGS : 33,171
//24 Feb 2025 - 02 Mar 2025
//Staff Cost : 37,020
//03 Mar 2025 - 09 Mar 2025
//Staff Cost : 38,346
//10 Mar 2025 - 16 Mar 2025
//Staff Cost : 39,241
//17 Mar 2025 - 23 Mar 2025
//Staff Cost : 41,368
//24 Mar 2025 - 30 Mar 2025
//Staff Cost : 40,875
//24 Feb 2025 - 02 Mar 2025
//Profit : 60,387
//03 Mar 2025 - 09 Mar 2025
//Profit : 48,637
//10 Mar 2025 - 16 Mar 2025
//Profit : 42,772
//17 Mar 2025 - 23 Mar 2025
//Profit : 43,886
//24 Mar 2025 - 30 Mar 2025
//Profit : 68,668
//		       */
//		      
//		      
//		      
//		      
//		      
//		      Thread.sleep(2000);
//	
//
	
	//driver.manage().window().setSize(originalSize);///(1050, 660)
	driver.manage().window().setSize(new Dimension(1050, 660));
	//Thread.sleep(4000);
	Thread.sleep(3000);

	//or    // Set window size to 1024x768
    //Dimension size = new Dimension(1024, 768);
   // driver.manage().window().setSize(size);
	
	
	js.executeScript("window.scrollBy(0,550)");//350
    //Thread.sleep(4000);
	Thread.sleep(2000);

	
	
//	
// /*   
//	
//	//try {
//	
//	
//	 // 	*********************** Annual Staff Cost graph ************
//	//			********************** date,cy,ly are different in window maximum  *********
//   
////	System.out.println("*********  Annual Staff Cost  *********");
////	String CumulativeAnnualStaffCost=driver.findElement(By.xpath("(//div[@class=\"card-body p-2\"])[4]//h4")).getText();
//////	System.out.println(CumulativeAnnualStaffCost);
////
////
//////	String CumulativeAnnualStaffCostNumber=driver.findElement(By.xpath("(//div[@class=\"card-body p-2\"])[4]//h4")).getText();
//////	Thread.sleep(1000);
//////	String CumulativeAnnualStaffCostLY=driver.findElement(By.xpath("(//div[@class=\"card-body p-2\"])[4]//div//span")).getText();
//////	Thread.sleep(1000);
////	System.out.println("The CumulativeAnnualStaffCostNumber is "+CumulativeAnnualStaffCost);
//////	System.out.println("The CumulativeAnnualStaffCostLY is "+CumulativeAnnualStaffCostLY);
////	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,161 , 4, CumulativeAnnualStaffCost);
////
////	
////	
////	 //WebElement element9 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[9]"));
////	 WebElement element9 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[10]"));
////	 Thread.sleep(3000);
////       actions.moveToElement(element9).click().build().perform();
////   
////       Thread.sleep(3000);     
////       actions.moveByOffset(-420, 10).click().build().perform();//370,y->348
////       Thread.sleep(2000);
//// 
////       int r=149;
////       for(int i=1;i<13;i++) {
////		
//////       	 Thread.sleep(1000);
//////		     actions.moveByOffset(20, 0).click().build().perform();//370,y->348
////			//date
////			Thread.sleep(500);
////			//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
////			String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[10]")).getText();
////			System.out.println(date);
////			//cy
////			Thread.sleep(500);
////			String cy=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[1]//div//div[1]")).getText();
////			System.out.println(cy);
////			String cylast=dr.lastSpaceOneWord(cy);
////
////			ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,r , 4, cylast);
////			//LY		
////			Thread.sleep(500);
////			String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[2]")).getText();
////			System.out.println(ly);
////			String lylast=dr.lastSpaceOneWord(ly);
////			ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,r , 6, lylast);	
////			//System.out.println("adi");
//////			
////			r++;
////			 Thread.sleep(1000);
////		     actions.moveByOffset(75, 0).click().build().perform();//370,y->348
////       
////       }	
////       
//       
//       															*/
//       
//       
//       
//	System.out.println("*********  Annual Staff Cost  *********");
//	String CumulativeAnnualStaffCost=driver.findElement(By.xpath("(//div[@class=\"card-body p-2\"])[4]")).getText();
//	System.out.println(CumulativeAnnualStaffCost);
//
//	String CumulativeAnnualStaffCostNumber=driver.findElement(By.xpath("(//div[@class=\"card-body p-2\"])[4]//h4")).getText();
//	Thread.sleep(1000);
//	String CumulativeAnnualStaffCostLY=driver.findElement(By.xpath("(//div[@class=\"card-body p-2\"])[4]//div//span")).getText();
//	Thread.sleep(1000);
//	System.out.println("The CumulativeAnnualStaffCostNumber is "+CumulativeAnnualStaffCostNumber);
//	System.out.println("The CumulativeAnnualStaffCostLY is "+CumulativeAnnualStaffCostLY);
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,161 , 4, CumulativeAnnualStaffCostNumber);//
//
//	
//	
//	 //WebElement element9 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[9]"));
//	 WebElement element9 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[10]"));
//	 Thread.sleep(3000);
//       actions.moveToElement(element9).click().build().perform();
//   
//       Thread.sleep(3000);     
//       actions.moveByOffset(-420, 10).click().build().perform();//370,y->348
//       Thread.sleep(2000);
//       int r=149;//
//       for(int i=1;i<13;i++) {
//		
////       	 Thread.sleep(1000);
////		     actions.moveByOffset(20, 0).click().build().perform();//370,y->348
//			//date
//			Thread.sleep(500);
//			//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
//			String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[10]")).getText();
//			System.out.println(date);
//			//cy
//			Thread.sleep(500);
//			String cy=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[1]//div//div[1]")).getText();
//			System.out.println(cy);
//			String cylast=dr.lastSpaceOneWord(cy);
//
//			ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,r , 4, cylast);
//		//LY
//			Thread.sleep(500);
//			String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[2]")).getText();
//			System.out.println(ly);
//			String lylast=dr.lastSpaceOneWord(ly);
//			ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,r , 6, lylast);	
//			
//			//System.out.println("adi");
////			
//			r++;
//			 Thread.sleep(1000);
//		     actions.moveByOffset(75, 0).click().build().perform();//370,y->348
//       
//       }	
//       
//	
//	
//	
//	//}
//	//catch (Exception e) {
//	//	extent.flush();
//	//}
//       
//       
//	
//	
//	
//       
//      // try {
//    	   
//       
//       // 	*********************** Profitability graph **************
//       
//   	System.out.println("*********  Profitability  *********");
//
//   	String CumulativeProfitability=driver.findElement(By.xpath("(//div[@class=\"card-body p-2\"])[5]//h4")).getText();
//	System.out.println(CumulativeProfitability);
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,176 , 4, CumulativeProfitability);
//
//   	
//   	
//   	 //WebElement element10 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[10]"));
//   	 WebElement element10 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[11]"));
//   	 Thread.sleep(3000);
//           actions.moveToElement(element10).click().build().perform();
//       
//           Thread.sleep(3000);     
//           actions.moveByOffset(-420, 10).click().build().perform();//370,y->348
//           Thread.sleep(2000);
//     
//           int s=164;
//           for(int i=1;i<13;i++) {
//   		
////           	 Thread.sleep(1000);
////   		     actions.moveByOffset(20, 0).click().build().perform();//370,y->348
//   			//date
//   			Thread.sleep(500);
//   			//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[9]")).getText());
//   			String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[11]")).getText();
//   			System.out.println(date);
//   			//cy
//   			Thread.sleep(500);
//   			String cy=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[3]")).getText();
//   			System.out.println(cy);
//			String cylast=dr.lastSpaceOneWord(cy);
//			ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,s , 4, cylast);
//   			//LY
//   			Thread.sleep(500);
//   			String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[4]")).getText();
//   			System.out.println(ly);
//			String lylast=dr.lastSpaceOneWord(ly);
//			ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,s , 6, lylast);
//   			//System.out.println("adi");
//   			
//   			s++;
//   			 Thread.sleep(1000);
//   		     actions.moveByOffset(75, 0).click().build().perform();//370,y->348
//           
//           }  
//	
//	
//     //  }
//     //  catch (Exception e) {
//	 //	// TODO: handle exception
//     //	   extent.flush();
//	 // }
//	
//	
//	
//	
//	
//	
//	
//	
//	
//	
//	//try {
//	
//	
////****************************** Annual Sales Graph *******************
//	// WebElement element = driver.findElement(By.cssSelector("g.apexcharts-grid:nth-child(3)"));
//	System.out.println("*********  Annual Sales  *********");
//	
//	String CumulativeAnnualSales=driver.findElement(By.xpath("(//div[@class=\"card-body p-2\"])[1]//h4")).getText();
//	System.out.println(CumulativeAnnualSales);
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,68 , 4, CumulativeAnnualSales);
//
//	
//	
//	
//	WebElement element = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[5]"));
//
//       // Thread.sleep(3000);        
//        Thread.sleep(2000);
//        actions.moveToElement(element).click().build().perform();//370,y->348.....working 100%fine
//       // actions.moveToElement(element).contextClick().build().perform();//370,y->348....also working.
//       // Thread.sleep(3000);
//        Thread.sleep(2000);
//        //System.out.println("dododo");
//   
//        
//        
//      //  actions.moveByOffset(-110, 10).contextClick().build().perform();//370,y->348
//        actions.moveByOffset(-420, 10).click().build().perform();//370,y->348
//        Thread.sleep(2000);
//        
//        
//        int k=56;// for excel use
//        for(int i=1;i<13;i++) {
//
//			
////        	 Thread.sleep(1000);
////		     actions.moveByOffset(20, 0).click().build().perform();//370,y->348
//			//date
//			Thread.sleep(500);
//			String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[5]")).getText();
//			System.out.println(date);
//			//cy
//			
////			int k=56;// if we initailize k value here then its get everytime 56 ...got it i.e reinitialize.
//			
//			System.out.println(k);
//			//for(int k=56;k<=67;k++) {
//			Thread.sleep(500);
//			String cy=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-y-group'])[5]")).getText();
//			System.out.println(cy);
//			String cylast=dr.lastSpaceOneWord(cy);
//			ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,k , 4, cylast);
//
//			//LY
//			Thread.sleep(500);
//			String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-y-group'])[6]")).getText();
//			System.out.println(ly);
//			String lylast=dr.lastSpaceOneWord(ly);
//			ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,k , 6, lylast);
//			k++;
//			//}
//			//System.out.println("adi");
//			
//			
//			 Thread.sleep(1000);
//		     actions.moveByOffset(75, 0).click().build().perform();//370,y->348
//        
//        }	
//        System.out.println(" graph done adi");
//        
//	//}
//	//catch (Exception e) {
//	//	// TODO: handle exception
//	//	extent.flush();
//	//}
//	
//	
//	
//	
//  
//        
//      //try {
//        
//        // 	*********************** COVERS graph **************
//        
//		System.out.println("********* C O V E R S  *********");
//
//
//		String CumulativeCovers=driver.findElement(By.xpath("(//div[@class=\"card-body p-2\"])[2]//h4")).getText();
//		System.out.println(CumulativeCovers);
//		ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,84 , 4, CumulativeCovers);
//
//		
//		
//		
//		 WebElement element2 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[6]"));
//		 Thread.sleep(3000);
//	        actions.moveToElement(element2).click().build().perform();
//        
//	        Thread.sleep(3000);     
//	        actions.moveByOffset(-420, 10).click().build().perform();//370,y->348
//	        Thread.sleep(2000);
//	        
//	        int l=72;
//	        for(int i=1;i<13;i++) {
//			
////	        	 Thread.sleep(1000);
////			     actions.moveByOffset(20, 0).click().build().perform();//370,y->348
//				//date
//				Thread.sleep(500);
//				String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[6]")).getText();
//				System.out.println(date);
//				//cy
//				System.out.println(l);
//				Thread.sleep(500);
//				String cy=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-y-group'])[7]")).getText();
//				System.out.println(cy);
//				String cylast=dr.lastSpaceOneWord(cy);
//				ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,l , 4, cylast);
////LY
//				Thread.sleep(500);
//				String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-y-group'])[8]")).getText();
//				System.out.println(ly);
//				String lylast=dr.lastSpaceOneWord(ly);
//				ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,l , 6, lylast);
//				l++;
//				
//				//System.out.println("adi");
////				
//				
//				 Thread.sleep(1000);
//			     actions.moveByOffset(75, 0).click().build().perform();//370,y->348
//	        
//	        }	
//
//	    	
//      //}
//      //catch (Exception e) {
//	 // TODO: handle exception
//     //	  extent.flush();
//	 //}
//	        
//	        
//	        
////	 Thread.sleep(2000);
//// 	js.executeScript("window.scrollBy(0,100)");//350
//        
//        //  ************* ABHI TESTING PE HAI HE NHI  *************
//        
//				//*****************   Spend Per Head Graph   *****************
//	   System.out.println(" ***************** this is for Spend Per Head Graph *****************");
//
//	   WebElement element3 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[7]"));
//
//			
//	        Thread.sleep(2000);
//	        actions.moveToElement(element3).click().build().perform();
//	        
//	       
//
//	        Thread.sleep(3000);
//	        actions.moveByOffset(-310, 10).click().build().perform();//370,y->348
//	        Thread.sleep(3000);
////	        actions.moveByOffset(0, 0).build().perform();//370,y->348
////	        Thread.sleep(300);
////	        actions.moveByOffset(5, 0).doubleClick().build().perform();//370,y->348
////	        Thread.sleep(300);
////	        actions.moveByOffset(5, 0).doubleClick().build().perform();//370,y->348
//
//	    	//js.executeScript("window.scrollBy(0,100)");//350
// 
//	        
//	        int m=87;  	    int n=96;   int o=104;    int p=112;   int q=120;
//
//	        for(int i=1;i<9;i++) {
//	        	
////		        Thread.sleep(350);         //i<8
////		        actions.moveByOffset(80, 0).click().build().perform();
//		      
//			
//	        	   if(i!=5) {	//on 19may2025 add...
//	        	
//				//date
//				Thread.sleep(150);
//				System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[7]")).getText());
//				//SPH
//				Thread.sleep(150);
//				String SPH= driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-y-group'])[9]")).getText();
//				System.out.println(SPH);
//				String SPHlast=dr.lastSpaceOneWord(SPH);
//				ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,m , 4, SPHlast);
//				//Avg 4 weeks
//				Thread.sleep(150);
//				String Avg4weeks= driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-y-group'])[10]")).getText();
//				System.out.println(Avg4weeks);
//				String Avg4weekslast=dr.lastSpaceOneWord(Avg4weeks);
//				ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,n , 4, Avg4weekslast);
//				//Avg 13 weeks
//				Thread.sleep(150);
//				String Avg13weeks= driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-y-group'])[11]")).getText();
//				System.out.println(Avg13weeks);
//				String Avg13weekslast=dr.lastSpaceOneWord(Avg13weeks);
//				ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,o , 4, Avg13weekslast);
//				//Avg 26 weeks
//				Thread.sleep(150);
//				String Avg26weeks= driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-y-group'])[12]")).getText();
//				System.out.println(Avg26weeks);
//				String Avg26weekslast=dr.lastSpaceOneWord(Avg26weeks);
//				ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,p , 4, Avg26weekslast);
//				//Avg 52 weeks
//				Thread.sleep(150);
//				String Avg52weeks= driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-y-group'])[13]")).getText();
//				System.out.println(Avg52weeks);
//				String Avg52weekslast=dr.lastSpaceOneWord(Avg52weeks);
//				ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,q , 4, Avg52weekslast);
//			
//				System.out.println("adi");
////			
//				m++;  n++; o++;  p++; q++;
//	        	   }//on 19may2025 add...
//				
//				 Thread.sleep(250);
//			    // actions.moveByOffset(80, 0).click().build().perform();//370,y->348
//			     actions.moveByOffset(85, 0).click().build().perform();//370,y->348
//
//	        	  
//	        }
//
//	        			
//
//	        
//	      //  try {
//	        
//	//  ***************** Sales By Category   *****************
//    System.out.println(" ***************** this is for Sales By Category *****************");
//
//
//	//String CumulativeSalesByCategory=driver.findElement(By.xpath("(//div[@class=\"card-body p-2\"])[2]")).getText();
//	//System.out.println(CumulativeSalesByCategory);    HAI HE NHI
//	
//	
//    
//    
//    
//    
//	 // WebElement element4 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[8]"));
//
//    System.out.println("*** for WTD  ***");
//	  Thread.sleep(750);
//	 // List<WebElement> element5=driver.findElements(By.xpath("(//*[name()='g'][@class=\"apexcharts-series\"])[14]//*[name()='path']"));
//	  List<WebElement> element5=driver.findElements(By.xpath("(//*[name()='g'][@class=\"apexcharts-series\"])[14]//*[name()='path']"));
//	  
//	  int t=130;
//	  for(WebElement ad : element5 ) {
//	String value=ad.getAttribute("val");
//	System.out.println("Value: " + value);
//	String valuelast=dr.lastSpaceOneWord(value);
//	ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,t , 4, valuelast);
//	t++;
//}
//	    
//	    
//	    System.out.println("*** for Average 4 weeks  ***");
//		  Thread.sleep(750);
//		  List<WebElement> element6=driver.findElements(By.xpath("(//*[name()='g'][@class=\"apexcharts-series\"])[15]//*[name()='path']"));
//	
//		 int u=134;
//		for(WebElement ad : element6 ) {
//		String value=ad.getAttribute("val");
//		System.out.println("Value: " + value);
//		String valuelast=dr.lastSpaceOneWord(value);
//		ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,u , 4, valuelast);
//			u++;
//	}
//	
//	
//	System.out.println("*** for Average 13 weeks  ***");
//	Thread.sleep(750);
//	List<WebElement> element7=driver.findElements(By.xpath("(//*[name()='g'][@class=\"apexcharts-series\"])[16]//*[name()='path']"));
//	int v=138;
//	for(WebElement ad : element7 ) {
//	String value=ad.getAttribute("val");
//		System.out.println("Value: " + value);
//		String valuelast=dr.lastSpaceOneWord(value);
//		ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,v , 4, valuelast);
//	  v++;
//	}
//	
//	
//	System.out.println("*** for Average 52 weeks  ***");
//	Thread.sleep(750);
//	List<WebElement> element8=driver.findElements(By.xpath("(//*[name()='g'][@class=\"apexcharts-series\"])[17]//*[name()='path']"));
//	int w=142;
//	for(WebElement ad : element8 ) {
//	String value=ad.getAttribute("val");
//		System.out.println("Value: " + value);
//		String valuelast=dr.lastSpaceOneWord(value);
//		ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,w , 4, valuelast);
//		w++;
//	}
//	
	
	
	       // }
	       // catch (Exception e) {
			//	// TODO: handle exception
	       // 	extent.flush();
		   //	}
	
	
	//****************************** COGS Graph *******************
		// WebElement element = driver.findElement(By.cssSelector("g.apexcharts-grid:nth-child(3)"));
		
	
	//try {
	
	
	    System.out.println("********* COGS  *********");
		
		String CumulativeCOGS=driver.findElement(By.xpath("(//div[@class=\"card-body p-2\"])[3]")).getText();
		System.out.println(CumulativeCOGS);

		
		
		
		WebElement elementcogs = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[9]"));

	       // Thread.sleep(3000);        
	        Thread.sleep(2000);
	        actions.moveToElement(elementcogs).click().build().perform();//370,y->348.....working 100%fine
	       // actions.moveToElement(element).contextClick().build().perform();//370,y->348....also working.
	       // Thread.sleep(3000);
	        Thread.sleep(2000);
	   
	        
	        
	        actions.moveByOffset(-428, 10).click().build().perform();//370,y->348
	        Thread.sleep(2000);
	        
	        int x=189;
	        for(int i=1;i<=58;i++) {
				
	        	
	       // if(i !=7 && i !=16 && i!=25 && i!=34 && i!=43 && i!=52) {	 //8 19 29 40
	        if(i !=8 && i !=19 && i!=29 && i!=40) {	//date week range
				Thread.sleep(400);
				//System.out.println(i);
				String dateRange=driver.findElement(By.xpath("//ul[@class='menu-profitability']//li[1]")).getText();
				System.out.println(dateRange);
				ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,x , 4, dateRange);
				//cy
				Thread.sleep(400);
				String cy=driver.findElement(By.xpath("//ul[@class='menu-profitability']//li[2]")).getText();
				System.out.println(cy);
				String cylast=dr.lastSpaceOneWord(cy);
				ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,x , 5, cylast);
				//LY
				Thread.sleep(400);
				String ly=driver.findElement(By.xpath("//ul[@class='menu-profitability']//li[3]")).getText();
				System.out.println(ly);
				String lylast=dr.lastSpaceOneWord(ly);
				ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName,x , 6, lylast);
				x++;
				
	        	}	
				
				 Thread.sleep(1000);
			     actions.moveByOffset(15, 0).click().build().perform();
	        
	        }
	
	//}
	//catch (Exception e) {
	//	// TODO: handle exception
	//	extent.flush();
	//}
	
	
	
	
	
	}
	
	
	
	
	
	
}
