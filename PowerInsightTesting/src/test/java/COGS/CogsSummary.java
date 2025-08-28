package COGS;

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

import testingDashboard.Dashboard;
import testingDashboard.UtilityComponentCOVERS;

public class CogsSummary extends UtilityComponentCOVERS {

	public CogsSummary(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) throws InterruptedException {
		
		
		// Report location
	    ExtentHtmlReporter spark = new ExtentHtmlReporter("test-output/ExtentReport_CompsAndVoidsAnalysis6.html");
	
	    // Report manager
	    ExtentReports extent = new ExtentReports();
	    extent.attachReporter(spark);
	    
	    
		  
	    ExtentTest test1 = extent.createTest("B A R ");
	    ExtentTest test2 = extent.createTest("Site YTD Sales Mix");
	    ExtentTest test3 = extent.createTest("Covers & Spend");
	   
	    ExtentTest test4 = extent.createTest(" Current Date ");
	    ExtentTest test5 = extent.createTest(" WTD ");
	    ExtentTest test6 = extent.createTest(" MTD ");
	    ExtentTest test7 = extent.createTest(" YTD ");
	    
	    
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
	
	
	Dashboard dr=new Dashboard(driver);
	dr.performClickOnWebelement("//li[@class=\"has-sub ng-scope\"]//a[normalize-space()='COGS']");
	Thread.sleep(3000);
	dr.performClickOnWebelement("(//li[contains(@ng-click,'PAGE_MENU_CLICK_Fn(LINE_MENU,HEADER_MENU)')])[9]//a[normalize-space()='COGS Summary']");
	Thread.sleep(3000);	
	Thread.sleep(1200);
			
	
	String Sales=driver.findElement(By.xpath("(//div[@class=\"widget-content d-block\"])[1]")).getText();			
	Thread.sleep(500);
	String TotalPurchases=driver.findElement(By.xpath("(//div[@class=\"widget-content d-block\"])[2]")).getText();
	Thread.sleep(500);
	String GrossProfit=driver.findElement(By.xpath("(//div[@class=\"widget-content d-block\"])[3]")).getText();		
	Thread.sleep(500);	
	String AverageCostPerHead=driver.findElement(By.xpath("(//div[@class=\"widget-content d-block\"])[4]")).getText();			
	Thread.sleep(500);
	String StaffFood=driver.findElement(By.xpath("(//div[@class=\"widget-content d-block\"])[5]")).getText();
	Thread.sleep(500);
	String TotalCOGS=driver.findElement(By.xpath("(//div[@class=\"widget-content d-block\"])[6]")).getText();		
	Thread.sleep(500);
	String OpeningStock=driver.findElement(By.xpath("(//div[@class=\"widget-content d-block\"])[7]")).getText();			
	Thread.sleep(500);
	String ClosingStock=driver.findElement(By.xpath("(//div[@class=\"widget-content d-block\"])[8]")).getText();
	Thread.sleep(500);
	String TotalWastage=driver.findElement(By.xpath("(//div[@class=\"widget-content d-block\"])[9]")).getText();		
	Thread.sleep(500);
	
	
	System.out.println("The Sales is "+Sales);
	System.out.println("The TotalPurchases is "+TotalPurchases);
	System.out.println("The GrossProfit is "+GrossProfit);
	System.out.println("The AverageCostPerHead is "+AverageCostPerHead);
	System.out.println("The StaffFood is "+StaffFood);
	System.out.println("The TotalCOGS is "+TotalCOGS);
	System.out.println("The OpeningStock is "+OpeningStock);
	System.out.println("The ClosingStock is "+ClosingStock);
	System.out.println("The TotalWastage is "+TotalWastage);
	
	
	
	
						// V A R I A N C E   R E P O R T
	   //heading
	   int size1=driver.findElements(By.xpath("(//thead[@class=\"table-header-fixed\"])[1]//th")).size();
		  Thread.sleep(350);
	   for(int i=1;i<=size1;i++) {
		   
		   String heading=driver.findElement(By.xpath("(//thead[@class=\"table-header-fixed\"])[1]//th["+i+"]")).getText();
		   System.out.print(heading+"*");
		   Thread.sleep(500);

	   }System.out.println();
	   
	   
	   int size1dot1=driver.findElements(By.xpath("(//tbody)[1]//tr")).size();
	 // System.out.println(size9);
	   Thread.sleep(350);
	   for(int i=1;i<=size1dot1;i++) {
		   
		  
	   Thread.sleep(500);
	
	   int size1dot2=driver.findElements(By.xpath("(//tbody)[1]//tr["+i+"]//td")).size();
		//  System.out.println(size10);
		  for(int j=1;j<=size1dot2;j++) {
		  
			  String heading2=driver.findElement(By.xpath("(//tbody)[1]//tr["+i+"]//td["+j+"]")).getText();
			   System.out.print(heading2+"*");
		   Thread.sleep(350);

		  }
		  System.out.println();
		  
	   }System.out.println();

	   		// NO NEED HERE for total ....the last tr is representing total here.
//	   String total1=driver.findElement(By.xpath("(//tfoot[@class=\"t-footer\"])[1]")).getText();
//	   System.out.println("********       "+total1);   

	
	
	  
	
	
	
	   
				// Bridge Report By Category
		//heading
		int size2=driver.findElements(By.xpath("(//thead[@class=\"table-header-fixed\"])[2]//th")).size();
		 Thread.sleep(350);
		for(int i=3;i<=size2;i++) {
		  
		  String heading=driver.findElement(By.xpath("(//thead[@class=\"table-header-fixed\"])[2]//th["+i+"]")).getText();
		  System.out.print(heading+"*");
		  Thread.sleep(500);
		
		}System.out.println();
		
		
			// Food
		Thread.sleep(350);
		
		 for(int j=1;j<=7;j++) {	 
			  String heading2=driver.findElement(By.xpath("(//tbody)[2]//tr[1]//td["+j+"]")).getText();
			   System.out.print(heading2+"*");
		  Thread.sleep(350);	
		 }
		 System.out.println();

		 for(int j=1;j<=6;j++) {			 
			  String heading2=driver.findElement(By.xpath("(//tbody)[2]//tr[2]//td["+j+"]")).getText();
			   System.out.print(heading2+"*");
		  Thread.sleep(350);		
		 }
		 System.out.println();
		
		
			// Drinks
			Thread.sleep(350);
			
			 for(int j=1;j<=7;j++) {	 
				  String heading2=driver.findElement(By.xpath("(//tbody)[3]//tr[1]//td["+j+"]")).getText();
				   System.out.print(heading2+"*");
			  Thread.sleep(350);	
			 }
			 System.out.println();

			 for(int j=1;j<=6;j++) {			 
				  String heading2=driver.findElement(By.xpath("(//tbody)[3]//tr[2]//td["+j+"]")).getText();
				   System.out.print(heading2+"*");
			  Thread.sleep(350);		
			 }
			 System.out.println();
			
		 
		 
				// Wine
				Thread.sleep(350);
				
				 for(int j=1;j<=7;j++) {	 
					  String heading2=driver.findElement(By.xpath("(//tbody)[4]//tr[1]//td["+j+"]")).getText();
					   System.out.print(heading2+"*");
				  Thread.sleep(350);	
				 }
				 System.out.println();

				 for(int j=1;j<=6;j++) {			 
					  String heading2=driver.findElement(By.xpath("(//tbody)[4]//tr[2]//td["+j+"]")).getText();
					   System.out.print(heading2+"*");
				  Thread.sleep(350);		
				 }
				 System.out.println();
				 
		 
		 
					// others
					Thread.sleep(350);
					
					 for(int j=1;j<=7;j++) {	 
						  String heading2=driver.findElement(By.xpath("(//tbody)[5]//tr[1]//td["+j+"]")).getText();
						   System.out.print(heading2+"*");
					  Thread.sleep(350);	
					 }
					 System.out.println();

					 for(int j=1;j<=6;j++) {			 
						  String heading2=driver.findElement(By.xpath("(//tbody)[5]//tr[2]//td["+j+"]")).getText();
						   System.out.print(heading2+"*");
					  Thread.sleep(350);		
					 }
					 System.out.println();
		
					 
						// Hot Bev
						Thread.sleep(350);
						
						 for(int j=1;j<=7;j++) {	 
							  String heading2=driver.findElement(By.xpath("(//tbody)[6]//tr[1]//td["+j+"]")).getText();
							   System.out.print(heading2+"*");
						  Thread.sleep(350);	
						 }
						 System.out.println();

						 for(int j=1;j<=6;j++) {			 
							  String heading2=driver.findElement(By.xpath("(//tbody)[6]//tr[2]//td["+j+"]")).getText();
							   System.out.print(heading2+"*");
						  Thread.sleep(350);		
						 }
						 System.out.println();
									 
					 
					 
					 
					 
					 
			// Variance by reason
//						 (//*[name()='g' and @id='SvgjsG5414'])//*[name()='path']					 
//					 
					 
								 WebElement element3 = driver.findElement(By.xpath("(//*[name()='g'][@class=\"apexcharts-datalabels-group\"])"));
								 Thread.sleep(1000);
							     actions.moveToElement(element3).click().build().perform();
								 Thread.sleep(1000);

								 String total=driver.findElement(By.xpath("(//*[name()='g'][@class=\"apexcharts-datalabels-group\"]//*[name()='text'])[2]")).getText();
									System.out.println(total);
									test3.info(total);   
								  
							
									int size3=driver.findElements(By.xpath("((//*[name()='g' and @class=\"apexcharts-series apexcharts-pie-series\"])//*[name()='path'])")).size();
									 Thread.sleep(350);
									for(int i=1;i<=size3;i++) {
									  
									  String heading=driver.findElement(By.xpath("((//*[name()='g' and @class=\"apexcharts-series apexcharts-pie-series\"])//*[name()='path'])["+i+"]")).getText();
									  System.out.print(heading+"*");
									  Thread.sleep(500);
									
									}System.out.println();
									
					 
					 
					 
	   
	
	}	
	
}
