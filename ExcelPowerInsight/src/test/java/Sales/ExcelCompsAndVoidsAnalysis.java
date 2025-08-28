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

public class ExcelCompsAndVoidsAnalysis extends UtilityComponentCOVERS{

	public ExcelCompsAndVoidsAnalysis(WebDriver driver) {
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
		
		String path="C:\\Users\\Wenodo\\Downloads\\CompleteExcelCompsAndVoidsAnalysis.xlsx";
		String SheetName="Comp & Voids";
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
	.sendKeys("dashboard@stvibes.com");//dashboard@BVCGroup.com  //dashboard@farmgirl.com //dashboard@stvibes.com//dashboard@wiltonsholdings.com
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
	
	
	ExcelCompsAndVoidsAnalysis dr=new ExcelCompsAndVoidsAnalysis(driver);
	dr.performClickOnWebelement("//li[@class=\"has-sub ng-scope\"]//a[normalize-space()='Sales']");
	Thread.sleep(3000);
	dr.performClickOnWebelement("(//li[contains(@ng-click,'PAGE_MENU_CLICK_Fn(LINE_MENU,HEADER_MENU)')])[5]//a[normalize-space()='Comps & Voids Analysis']");
	Thread.sleep(3000);	
	Thread.sleep(1200);
			
	
	//date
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
				String year="2025";  //2024
				dr.waitForElementToAppear(1000);
				dr.performClickOnWebelement("//td[@colspan=\"7\"]//span[normalize-space()='"+year+"']");
				String month="May";  //Aug
				dr.waitForElementToAppear(1000);
				dr.performClickOnWebelement("//td[@colspan=\"7\"]//span[normalize-space()='"+month+"']");
				dr.waitForElementToAppear(1000);
				String datee ="21";  //28
				// driver.findElement(By.xpath("//input[@id='username'] | //input[@id='email']"));  
				//input[@id='username' or @id='email']        example of OR in xpath

				dr.performClickOnWebelement("//td[@class='day'][normalize-space()='"+datee+"'] | //td[@class='today day'][normalize-space()='"+datee+"']");
				// but for today date its class='today date'
				//     //td[@class='cw'][normalize-space()='9']  for a week in selected month and year.
				dr.waitForElementToAppear(3500);
		
	
	

				
				
	driver.manage().window().setSize(new Dimension(1050, 660));
	//Thread.sleep(4000);
	Thread.sleep(3500);
	
	
	
	String Sales=driver.findElement(By.xpath("(//div[@class=\"widget-content d-block\"])[1]//h4")).getText();			
	Thread.sleep(500);
	String SalesLW=driver.findElement(By.xpath("(//div[@class=\"widget-content d-block\"])[1]//div//div[1]//span")).getText();			
	Thread.sleep(200);
	String SalesLY=driver.findElement(By.xpath("(//div[@class=\"widget-content d-block\"])[1]//div//div[2]//span")).getText();
	Thread.sleep(200);
	String TotalComps=driver.findElement(By.xpath("(//div[@class=\"widget-content d-block\"])[2]//h4")).getText();
	Thread.sleep(200);
	String CompsLW=driver.findElement(By.xpath("(//div[@class=\"widget-content d-block\"])[2]//div//div[1]//span")).getText();			
	Thread.sleep(200);
	String CompsLY=driver.findElement(By.xpath("(//div[@class=\"widget-content d-block\"])[2]//div//div[2]//span")).getText();
	Thread.sleep(200);
	String TotalVoids=driver.findElement(By.xpath("(//div[@class=\"widget-content d-block\"])[3]//h4")).getText();		
	Thread.sleep(200);
	String VoidsLW=driver.findElement(By.xpath("(//div[@class=\"widget-content d-block\"])[3]//div//div[1]//span")).getText();			
	Thread.sleep(200);
	String VoidsLY=driver.findElement(By.xpath("(//div[@class=\"widget-content d-block\"])[3]//div//div[2]//span")).getText();
	Thread.sleep(500);
	System.out.println("The Sales is "			+Sales);
	System.out.println("The SalesLW is "		+SalesLW);
	System.out.println("The SalesLY is "		+SalesLY);
	System.out.println("The Total Comps is "	+TotalComps);
	System.out.println("The Total CompsLW is "  +CompsLW);
	System.out.println("The Total CompsLY is "  +CompsLY);
	System.out.println("The Total Voids is "	+TotalVoids);
	System.out.println("The Total VoidsLW is "  +VoidsLW);
	System.out.println("The Total VoidsLY is "  +VoidsLY);

	Thread.sleep(500);
	ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 5, 3, Sales);
	ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 6, 4, SalesLW);
	ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 7, 4, SalesLY);
	ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 9, 3, TotalComps);
	ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 10, 4, CompsLW);
	Thread.sleep(500);
	ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 11, 4, CompsLY);
	ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 13, 3, TotalVoids);
	ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 14, 4, VoidsLW);
	ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 15, 4, VoidsLY);

	
	
	
	  System.out.println("*********  Comps by Day  *********");

			
			 WebElement element5 = driver.findElement(By.xpath("(//*[name()='g' and @class=\"apexcharts-inner apexcharts-graphical\"])[2]"));
			 Thread.sleep(1000);
			   actions.moveToElement(element5).click().build().perform();
			
			   String CompsCumulative=driver.findElement(By.xpath("(//span[@class='badge badge-light-primary ng-binding'])[1]")).getText();
			   String lastCompsCumulative=dr.lastSpaceOneWord(CompsCumulative);
			   ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 25, 3, lastCompsCumulative);

			   
			   
			   Thread.sleep(1000);     
			   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
			   Thread.sleep(1000);     
	  
			   int a=18;
			   for(int i=1;i<8;i++) {
					//date
					Thread.sleep(350);
					//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
					String date2=driver.findElement(By.xpath("((//div[@class='apexcharts-tooltip-title'])[1])")).getText();
					System.out.println(date2);
					//cp
					Thread.sleep(350);
					String covers=driver.findElement(By.xpath("((//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[1])")).getText();
					System.out.println(covers);
					String lastcovers=dr.lastSpaceOneWord(covers);
					System.out.println(lastcovers);
					ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, a, 3, lastcovers);
					a++;
					
					if(i!=7) {
					 Thread.sleep(1000);
					 actions.moveByOffset(134, 0).click().build().perform();
					}
					
			   }	
		   
		   
	
	
			   System.out.println("*********  Voids by day *********");

	
	
	  WebElement element6 = driver.findElement(By.xpath("(//*[name()='g' and @class=\"apexcharts-inner apexcharts-graphical\"])[5]"));
		 Thread.sleep(1000);
		   actions.moveToElement(element6).click().build().perform();
		
		   String VoidsCumulative=driver.findElement(By.xpath("(//span[@class='badge badge-light-primary ng-binding'])[2]")).getText();
		   String lastVoidsCumulative=dr.lastSpaceOneWord(VoidsCumulative);
		   ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 35, 3, lastVoidsCumulative);
		   
		   
		   Thread.sleep(1000);     
		   actions.moveByOffset(-330, 10).click().build().perform();//370,y->348
		   Thread.sleep(1000);     
			
		   
		   int b=28;
		   for(int i=1;i<8;i++) {
				//date
				Thread.sleep(350);
				//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
				//String date2=driver.findElement(By.xpath("((//div[@class='apexcharts-tooltip-title'])[2])")).getText();
				String date2=driver.findElement(By.xpath("((//div[@class='apexcharts-tooltip-title'])[3])")).getText();
				System.out.println(date2);
				//cp
				Thread.sleep(350);
				String covers=driver.findElement(By.xpath("((//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[2])")).getText();
				System.out.println(covers);
				String lastcovers=dr.lastSpaceOneWord(covers);
				System.out.println(lastcovers);
				ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, b, 3, lastcovers);
				//ly
				Thread.sleep(350);
				String covers2=driver.findElement(By.xpath("((//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[3])")).getText();
				System.out.println(covers2);
				String lastcovers2=dr.lastSpaceOneWord(covers2);
				System.out.println(lastcovers2);
				ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, b, 4, lastcovers2);
				b++;
				
				
				if(i!=7) {
				 Thread.sleep(1000);
				 actions.moveByOffset(108, 0).click().build().perform();
				}
				
		   }	
	      
	   
	
	
	
	
	
	
	
	
	
	
	
	
	

	//   Comps by Employee
	//    //*[name()='g' and @id='SvgjsG4787']//*[name()='path']
	System.out.println(" ***************** Comps by Employee ***************** ");
	
	WebElement element3 = driver.findElement(By.xpath("(//*[name()='g' and @class=\"apexcharts-bar-series apexcharts-plot-series\"])[1]"));
	   Thread.sleep(1000);
	   actions.moveToElement(element3).build().perform();
	   Thread.sleep(1000);
	
//	   int noOf3=driver.findElements(By.xpath("((//*[name()='g' and @class=\"apexcharts-bar-series apexcharts-plot-series\"])[1]//*[name()='path'])")).size();
	   int noOf3=driver.findElements(By.xpath("((//*[name()='g' and @class=\"apexcharts-datalabels apexcharts-hidden-element-shown\"])[1]//*[name()='g']//*[name()='text'])")).size();

	   System.out.println(noOf3);
	   int c=41;
	   for(int i=1;i<=noOf3;i++) {
		   Thread.sleep(1000);

		   String common=driver.findElement(By.xpath("((//*[name()='g' and @class=\"apexcharts-yaxis apexcharts-xaxis-inversed\"])[1]//*[name()='text'])["+i+"]")).getText();		
		   System.out.print(common+"  ");   // 18%/657
		   Thread.sleep(700);  
		   ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, c, 0, common);
		   
		   
		   String Name=driver.findElement(By.xpath("((//*[name()='g' and @class=\"apexcharts-datalabels apexcharts-hidden-element-shown\"])[1]//*[name()='g']//*[name()='text'])["+i+"]")).getText();		
		  // System.out.println(Name);   // 18%/657
		   String Namevalue=CompsAndVoidCircleValue(Name);
			System.out.println(Namevalue);
			ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, c, 3, Namevalue);
		   String NamePercent=CompsAndVoidCirclePercent(Name);
			System.out.println(NamePercent);
			ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, c, 4, NamePercent);

		   c++;

		   // Thread.sleep(700);
		   
//		   String Name=driver.findElement(By.xpath("((//*[name()='g' and @class=\"apexcharts-bar-series apexcharts-plot-series\"])[1]//*[name()='path'])["+i+"]")).getAttribute("val");		
//		   System.out.println(Name);   // 657
//		   Thread.sleep(1000);
		   
   }
	   


	   
	 
	   
	
	
	
	System.out.println(" ***************** Comps by Reason ***************** ");
	//   Comps by Reason	
	//       //*[name()='g' and @id='SvgjsG4749']//*[name()='g']//*[name()='path']	
	   WebElement element1 = driver.findElement(By.xpath("(//*[name()='g' and @class='apexcharts-slices'])[1]"));
	   Thread.sleep(1000);
	   actions.moveToElement(element1).build().perform();
	   Thread.sleep(1000);
	
	   String TotalCompsbyReason=driver.findElement(By.xpath("(//span[@class='badge badge-light text-dark ng-binding'])[1]")).getText();
	   //String lastTotalComps=dr.lastSpaceOneWord(TotalComps);
	   //ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, 35, 3, TotalComps);
	   
	   
	   System.out.println("((//*[name()='g' and @class='apexcharts-slices'])[1]//*[name()='g' ]//*[name()='path'])");
	   int noOf1=driver.findElements(By.xpath("((//*[name()='g' and @class='apexcharts-slices'])[1]//*[name()='g' ]//*[name()='path'])")).size();
	   System.out.println(noOf1);
	   int d=69;
	   for(int i=1;i<=noOf1;i++) {
		   System.out.println("d is "+d);
		   Thread.sleep(1000);
		   WebElement elementCLICK= driver.findElement(By.xpath("((//*[name()='g' and @class='apexcharts-slices'])[1]//*[name()='g' ]//*[name()='path'])["+i+"]"));
		   actions.click(elementCLICK).build().perform();
		   Thread.sleep(500);

		   ////String seriesName=driver.findElement(By.xpath("((//*[name()='g' and @class='apexcharts-slices'])[2]//*[name()='g' ])["+i+"]")).getAttribute("seriesName");		
		   ////System.out.println(seriesName);
		   ////Thread.sleep(1000);
		   JavascriptExecutor js1 = (JavascriptExecutor) driver;
		   WebElement element = driver.findElement(By.xpath("((//*[name()='g' and @class='apexcharts-slices'])[1]//*[name()='g' ])["+i+"]"));
		   String seriesName = (String) js.executeScript("return arguments[0].getAttribute('seriesName');", element);
		   System.out.print(seriesName+" ");
		   ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, d, 0, seriesName);

		   /* also working 100% fine
		   String seriesName2 = element.getDomAttribute("seriesName");
		   System.out.println(seriesName);
		   Thread.sleep(1000);   */
 
		   
		   Thread.sleep(500);
			//String value=driver.findElement(By.xpath("((//*[name()='g' and @class='apexcharts-slices'])[1]//*[name()='g' ]//*[name()='path' ])["+i+"]")).getAttribute("data:value");		
		   // also working ->String value=driver.findElement(By.xpath("(//div[@class=\"apexcharts-tooltip-y-group\"]//span[@class=\"apexcharts-tooltip-text-y-value\"])[1]")).getAttribute("textContent");		   
		   String value=driver.findElement(By.xpath("(//div[@class=\"apexcharts-tooltip-y-group\"]//span[@class=\"apexcharts-tooltip-text-y-value\"])[1]")).getText();		
			 //  System.out.println(value);

		   
		// HERE POSITION CHANGE FOR PERCENT AND VALUE ,so reverse it...value() givePercnt and vice versa..here
			//i.e instead oh this "24% / 828" we get here "828 / 24%"....got it.
			   String Namevalue=CompsAndVoidCirclePercent(value);
				System.out.println(Namevalue);
				ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, d, 3, Namevalue);
			    String NamePercent=CompsAndVoidCircleValue(value);
				System.out.println(NamePercent);
				ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, d, 4, NamePercent);

			   d++;
	   }
	  
	   
	   ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, d, 3, TotalCompsbyReason);


	   
	   //    Voids by Employee
		//   //*[name()='g' and @id='SvgjsG1232']//*[name()='path']
		   Thread.sleep(750);
		   System.out.println(" ***************** Voids by Employee ***************** ");
			
			WebElement element4 = driver.findElement(By.xpath("(//*[name()='g' and @class=\"apexcharts-bar-series apexcharts-plot-series\"])[3]"));
			   Thread.sleep(1000);
			   actions.moveToElement(element4).build().perform();
			   Thread.sleep(1000);
			
//			   int noOf4=driver.findElements(By.xpath("((//*[name()='g' and @class=\"apexcharts-bar-series apexcharts-plot-series\"])[3]//*[name()='path'])")).size();
			   int noOf4=driver.findElements(By.xpath("((//*[name()='g' and @class=\"apexcharts-datalabels apexcharts-hidden-element-shown\"])[3]//*[name()='g']//*[name()='text'])")).size();

			   System.out.println(noOf4);
			   int e=96;
			   for(int i=1;i<=noOf4;i++) {
				   Thread.sleep(1000);

				   String common=driver.findElement(By.xpath("((//*[name()='g' and @class=\"apexcharts-yaxis apexcharts-xaxis-inversed\"])[2]//*[name()='text'])["+i+"]")).getText();		
				   System.out.print(common+"  ");   // 18%/657
				   Thread.sleep(700);  
				   ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, e, 0, common);

				   
				   
				   String Name=driver.findElement(By.xpath("((//*[name()='g' and @class=\"apexcharts-datalabels apexcharts-hidden-element-shown\"])[3]//*[name()='g']//*[name()='text'])["+i+"]")).getText();		
				//   System.out.println(Name);   // 18%/657
				   String Namevalue=CompsAndVoidCircleValue(Name);
					System.out.println(Namevalue);
					ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, e, 3, Namevalue);
			   	    String NamePercent=CompsAndVoidCirclePercent(Name);
					System.out.println(NamePercent);
					ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, e, 4, NamePercent);
				   e++;
				   
				   // Thread.sleep(700);
				   
//				   String Name=driver.findElement(By.xpath("((//*[name()='g' and @class=\"apexcharts-bar-series apexcharts-plot-series\"])[3]//*[name()='path'])["+i+"]")).getAttribute("val");		
//				   System.out.println(Name);   // 657
//				   Thread.sleep(1000);
				   
		   }
	   
	   
			   
			   
			 
			   
			   
			   
			   
	   
		
	System.out.println(" ***************** Voids by Reason ***********");
	//    Voids by Reason
	//   //*[name()='g' and @id='SvgjsG1356']//*[name()='g']//*[name()='path']
	   WebElement element2 = driver.findElement(By.xpath("(//*[name()='g' and @class='apexcharts-slices'])[2]"));
	   Thread.sleep(1000);
	   actions.moveToElement(element2).click().build().perform();
	   Thread.sleep(500);
	
	   String TotalVoidsbyReason=driver.findElement(By.xpath("(//span[@class='badge badge-light text-dark ng-binding'])[2]")).getText();

	
	   int noOf2=driver.findElements(By.xpath("((//*[name()='g' and @class='apexcharts-slices'])[2]//*[name()='g' ]//*[name()='path' ])")).size();
	   System.out.println(noOf2);
	   int f=123;
	   for(int i=1;i<=noOf2;i++) {
		   System.out.println("f is "+f);
		  /*  // driver.findElement(By.xpath("((//*[name()='g' and @class='apexcharts-slices'])[2]//*[name()='g' ]//*[name()='path' ])["+i+"]")).click();
		  	  // Thread.sleep(500); now its working without clicking it. so comment it    */

		   Thread.sleep(1000);
		   WebElement elementCLICK= driver.findElement(By.xpath("((//*[name()='g' and @class='apexcharts-slices'])[2]//*[name()='g' ]//*[name()='path'])["+i+"]"));
		   actions.click(elementCLICK).build().perform();
		   Thread.sleep(500);
		   
		   
		   ////String seriesName=driver.findElement(By.xpath("((//*[name()='g' and @class='apexcharts-slices'])[2]//*[name()='g' ])["+i+"]")).getAttribute("seriesName");		
		   ////System.out.println(seriesName);
		   ////Thread.sleep(1000);
		   //JavascriptExecutor js1 = (JavascriptExecutor) driver;
		   WebElement element = driver.findElement(By.xpath("((//*[name()='g' and @class='apexcharts-slices'])[2]//*[name()='g' ])["+i+"]"));
		   String seriesName = (String) js.executeScript("return arguments[0].getAttribute('seriesName');", element);
		   System.out.print(seriesName+" ");
		   ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, f, 0, seriesName);

		   /* also working 100% fine
		   String seriesName2 = element.getDomAttribute("seriesName");
		   System.out.println(seriesName);
		   Thread.sleep(1000);   */
 
		   
		   Thread.sleep(500);
		   int adihelp=noOf1+3 ;
			System.out.println(adihelp);
		   //String value=driver.findElement(By.xpath("((//div[@class=\"apexcharts-tooltip-series-group\"])["+ adihelp +"])//div[@class='apexcharts-tooltip-y-group']//span[2]")).getText();		
			WebElement value=driver.findElement(By.xpath("((//div[@class=\"apexcharts-tooltip-series-group\"])["+ adihelp +"])//div[@class='apexcharts-tooltip-y-group']//span[2]"));		
			String text = (String) js.executeScript("return arguments[0].innerText;", value);
			//System.out.println(text);
			//System.out.println(value);
			
			// HERE POSITION CHANGE FOR PERCENT AND VALUE ,so reverse it...value() givePercnt and vice versa..here
							//i.e instead oh this "24% / 828" we get here "828 / 24%"....got it.
			   String Namevalue=CompsAndVoidCirclePercent(text);
				System.out.println(Namevalue);
				ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, f, 3, Namevalue);
			    String NamePercent=CompsAndVoidCircleValue(text);
				System.out.println(NamePercent);
				ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, f, 4, NamePercent);

			   f++;

	   }
	   
	   ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, f, 3, TotalVoidsbyReason);

	   
	   
	   
	   
	   
	   
	   
	
	   System.out.println("********complimentary**************");

	
	//complimentary
	
	//headings--->>>>>>>  (//thead[1])[1]
	//rest->>>>>>>>>(//tbody[1])[1]//tr
	   WebElement element7 = driver.findElement(By.xpath("(//div[@class='col-xxl-6 col-ed-6 col-xl-6 box-col-4'])[1]"));
	   Thread.sleep(1000);
	   actions.moveToElement(element7).click().build().perform();
	   Thread.sleep(1000);
		
	   //System.out.println("header part start");
	   int size5=driver.findElements(By.xpath("(//thead[@class='table-header-fixed'])[1]//th")).size();
		 // System.out.println(size5);
		  Thread.sleep(350);
	   for(int i=1;i<=size5;i++) {
		   
		   String heading=driver.findElement(By.xpath("(//thead[@class='table-header-fixed'])[1]//th["+i+"]")).getText();
		   System.out.print(heading+"  ");
		   // no need for excel....... 
		   Thread.sleep(500);

	   }System.out.println();
	   
	   //System.out.println("header part end");
	   
	   

	   int size6=driver.findElements(By.xpath("(//tbody)[1]//tr")).size();
	   // System.out.println("size row  is"+size6);
	   Thread.sleep(350);
	   
	   int g=151;
	   for(int i=1;i<=size6;i++) {
		   
		  
		   Thread.sleep(500);
		
		   int size7=driver.findElements(By.xpath("(//tbody)[1]//tr["+i+"]//td")).size();
			  //System.out.println("size of row's column is"+size7);
		   int h=10;
		   for(int j=1;j<=size7;j++) {
			  
				  String heading2=driver.findElement(By.xpath("(//tbody)[1]//tr["+i+"]//td["+j+"]")).getText();
			  System.out.print(heading2+" ");
			   Thread.sleep(350);
			   
			   
			   if(j==1) {
			   ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, g, 0, heading2);

			   }
			   else {
			   ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, g, h, heading2);
   
			   h++;  //correct
			   }
			   
			   
			  //  h++;  not here otherwise increase for if part also.
			   
			  			   

			  }
			  
			  g++;
			  
			  System.out.println();
			  
	   }System.out.println();
	   
	   
	   
	   
	   
	   
	   
	   
	
	//voids 
	   System.out.println("********voids**************");
	
	//headings--->>>>>>>  (//thead[1])[2]
	//rest->>>>>>>>>(//tbody[1])[2]//tr
	
	   WebElement element8 = driver.findElement(By.xpath("(//div[@class='col-xxl-6 col-ed-6 col-xl-6 box-col-4'])[2]"));
	   Thread.sleep(1000);
	   actions.moveToElement(element8).click().build().perform();
	   Thread.sleep(1000);
		
	   
	   int size8=driver.findElements(By.xpath("(//thead[@class='table-header-fixed'])[2]//th")).size();
		//  System.out.println(size8);
		  Thread.sleep(350);
	   for(int i=1;i<=size8;i++) {
		   
		   String heading=driver.findElement(By.xpath("(//thead[@class='table-header-fixed'])[2]//th["+i+"]")).getText();
		   System.out.print(heading+"  ");
		   Thread.sleep(500);
		   
		   
		   

	   }System.out.println();
	   
	   
	   int size9=driver.findElements(By.xpath("(//tbody)[2]//tr")).size();
	 // System.out.println(size9);
	   Thread.sleep(350);
	   int l=183;
	   for(int i=1;i<=size9;i++) {
		   
		  
		   Thread.sleep(500);
		
		   int size10=driver.findElements(By.xpath("(//tbody)[2]//tr["+i+"]//td")).size();
			//  System.out.println(size10);
		   int m=10;
			  for(int j=1;j<=size10;j++) {
			  
				  String heading2=driver.findElement(By.xpath("(//tbody)[2]//tr["+i+"]//td["+j+"]")).getText();
			  System.out.print(heading2+" ");
			   Thread.sleep(350);
			   
			   
			   if(j==1) {
			   ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, l, 0, heading2);

			   }
			   else {
			   ExcelEnterDataForCompsAndVoids(fi, fo, workbook, sheet, row, cell, style, path, SheetName, l, m, heading2);
   
			   m++;  //correct
			   }

			   
			   

			  }
			  System.out.println();
			  l++;
			  
	   }System.out.println();
	   
	   
	   

   
	
	}	
	
}
