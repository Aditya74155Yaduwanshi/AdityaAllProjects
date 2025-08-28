package Sales;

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

import testingDashboard.Dashboard;
import testingDashboard.UtilityComponentCOVERS;

public class ConsolidatedSales4 extends UtilityComponentCOVERS{
		public ConsolidatedSales4(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}   
		
		
		
		public static void main(String[] args) throws InterruptedException {
			
			// Report location
		    ExtentHtmlReporter spark = new ExtentHtmlReporter("test-output/ExtentReport_ConsolidatedSales.html");
		
		    // Report manager
		    ExtentReports extent = new ExtentReports();
		    extent.attachReporter(spark);
		    
		    
			  
		    ExtentTest test1 = extent.createTest("Site Sales Mix");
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
		driver.get("https://testing.wenodo.com");//https://testing.wenodo.com  //https://testing.wenodo.com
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
		
		
		Dashboard dr=new Dashboard(driver);
		dr.performClickOnWebelement("//li[@class=\"has-sub ng-scope\"]//a[normalize-space()='Sales']");
		Thread.sleep(3000);
		dr.performClickOnWebelement("(//li[contains(@ng-click,'PAGE_MENU_CLICK_Fn(LINE_MENU,HEADER_MENU)')])[6]//a[normalize-space()='Consolidated Sales']");
		Thread.sleep(3000);	
		Thread.sleep(1200);
				
		
//		//date(specific) select
//	
//		dr.performClickOnWebelement("(//input[@name='START_DATE'])[1]");
//		WebElement adi=driver.findElement(By.xpath("(//input[@name='START_DATE'])[1]"));
//		actions.click(adi).build().perform();
//		dr.waitForElementToAppear(1200);
//		// select year
//		dr.performClickOnWebelement("(//th[@class='datepicker-switch'])[6]");
//		dr.waitForElementToAppear(1200);
//		dr.performClickOnWebelement("(//th[@class='datepicker-switch'])[7]");
//		String year="2024";
//		dr.waitForElementToAppear(1200);
//		dr.performClickOnWebelement("(//td[@colspan='7']//span[normalize-space()='"+year+"'])[2]");
//		String month="Jan";
//		dr.waitForElementToAppear(1200);
//		dr.performClickOnWebelement("(//td[@colspan='7']//span[normalize-space()='"+month+"'])[2]");
//		String date="14";
//		dr.waitForElementToAppear(1200);
//		dr.performClickOnWebelement("(//td[@colspan='7']//span[normalize-space()='"+month+"'])[2]");	
//		dr.waitForElementToAppear(3500);
//		
//		****************** FORGOT  ABOVE ALL THESE BECAUSE WE HAVE use here .sendKeys as well.*****************
//		
		
		Thread.sleep(1200);

		 // Passing date 
		String date="10/08/2024";
		dr.performClickOnWebelement("(//input[@name='START_DATE'])[1]");
		WebElement adi=driver.findElement(By.xpath("(//input[@name='START_DATE'])[1]"));
		adi.clear();
		dr.waitForElementToAppear(1000);
		actions.click(adi).sendKeys(date).build().perform();		
		dr.waitForElementToAppear(500);
		actions.sendKeys(Keys.ENTER).perform();
		dr.waitForElementToAppear(3500);

		
		
		driver.manage().window().setSize(new Dimension(1050, 660));
		//Thread.sleep(4000);
		Thread.sleep(3500);
		
		
		

		System.out.println("*********  Site Sales Mix  *********");
		test1.pass("*********  Site Sales Mix  *********");

		
		   WebElement element1 = driver.findElement(By.xpath("(//*[name()='svg'][@class='apexcharts-svg'])[1]"));
		   Thread.sleep(1000);
		   actions.moveToElement(element1).click().build().perform();
		
		   Thread.sleep(1500);     
		   
		   // dr.performClickOnWebelement("((//*[name()='g'][@class='apexcharts-series'])[1]//*[name()='path'])[1]");
		   // org.openqa.selenium.JavascriptException: javascript error: arguments[0].click is not a function
		   // (Session info: chrome=130.0.6723.92)
		  
		   //driver.findElement(By.xpath("((//*[name()='g'][@class='apexcharts-series'])[1]//*[name()='path'])[1]"));
		   WebElement one1= driver.findElement(By.xpath("((//*[name()='g'][@class='apexcharts-series'])[1]//*[name()='path'])[1]"));
		   actions.moveToElement(one1).build().perform();
		   Thread.sleep(1500);     
		   String cy=driver.findElement(By.xpath("((//div[@class='apexcharts-tooltip-y-group'])[1]//span)[2]")).getText();
		   System.out.println(cy);
		   test1.info(cy);
		   Thread.sleep(1500);     
		  // dr.performClickOnWebelement("((//*[name()='g'][@class='apexcharts-series'])[1]//*[name()='path'])[2]");
		  // same above reason
		  
		  // driver.findElement(By.xpath("((//*[name()='g'][@class='apexcharts-series'])[1]//*[name()='path'])[2]"));
		   WebElement one2= driver.findElement(By.xpath("((//*[name()='g'][@class='apexcharts-series'])[1]//*[name()='path'])[2]"));
		   actions.moveToElement(one2).build().perform();
		   Thread.sleep(1500);     
		   String ly=driver.findElement(By.xpath("((//div[@class='apexcharts-tooltip-y-group'])[1]//span)[2]")).getText();
		   System.out.println(ly);
		   test1.info(ly);
		
		   extent.flush();
		   
		   
		   
			System.out.println("********* Site YTD Sales Mix  *********");
			test2.pass("*********  Site YTD Sales Mix  *********");

			
			   WebElement element2 = driver.findElement(By.xpath("(//*[name()='svg'][@class='apexcharts-svg'])[2]"));
			   Thread.sleep(1000);
			   actions.moveToElement(element2).click().build().perform();
			   Thread.sleep(500);

			  int noOfMonths=driver.findElements(By.xpath("//*[name()='circle'][@class='apexcharts-marker']")).size();
			  System.out.println(noOfMonths);
			   for(int i=1;i<=noOfMonths;i++) {
				   //dr.performClickOnWebelement("//*[name()='circle'][@class='apexcharts-marker']["+i+"]");
				  
				   //driver.findElement(By.xpath("(//*[name()='circle'][@class='apexcharts-marker'])['"+i+"']"));
				 
				   //WebElement one3= driver.findElement(By.xpath("(//*[name()='circle'][@class='apexcharts-marker'])['"+i+"']"));
				   // (//*[name()='circle'][@class='apexcharts-marker'])['2']]
				   WebElement one3= driver.findElement(By.xpath("(//*[name()='circle'][@class='apexcharts-marker'])["+i+"]"));
				   // (//*[name()='circle'][@class='apexcharts-marker'])[2]]
				   //// System.out.println(one3);
				   actions.moveToElement(one3).build().perform();
				   //// System.out.println(i);
				   Thread.sleep(1000);
				  
				   String month=driver.findElement(By.xpath("(//div[@class=\"apexcharts-tooltip-title\"])[2]")).getText();
				   System.out.println(month);
				   test2.info(month);
				   Thread.sleep(750);
				   String value=driver.findElement(By.xpath("((//div[@class='apexcharts-tooltip-y-group'])[2]//span)[2]")).getText();
				   System.out.println(value);
				   test2.info(value);
			
			   }  extent.flush();
		   
		   
		   
			   System.out.println("*********  Covers & Spend  *********");
				test3.pass("*********  Covers & Spend  *********");

				
				 WebElement element3 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[3]"));
				 Thread.sleep(1000);
				   actions.moveToElement(element3).click().build().perform();
				
				   Thread.sleep(1000);     
				   actions.moveByOffset(-420, 10).click().build().perform();//370,y->348
				   Thread.sleep(1000);     
		   
				   for(int i=1;i<8;i++) {
						//date
						Thread.sleep(350);
						//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
						String date2=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[3]")).getText();
						System.out.println(date2);
						test3.info(date2);
						//cp
						Thread.sleep(350);
						String covers=driver.findElement(By.xpath("((//div[@class='apexcharts-tooltip-y-group'])[3])")).getText();
						System.out.println(covers);
						test3.info(covers);
						//lp
						Thread.sleep(350);
						String avgSpend=driver.findElement(By.xpath("((//div[@class='apexcharts-tooltip-y-group'])[4])")).getText();
						System.out.println(avgSpend);
						test3.info(avgSpend);
						
						if(i!=7) {
						 Thread.sleep(1000);
						 actions.moveByOffset(137, 0).click().build().perform();
						}
						
				   }	extent.flush();
			   
				   
		   System.out.println("***********Current date***********");
			test4.pass("***********Current date***********");
			// Current date 
			   WebElement element4 = driver.findElement(By.xpath("(//table[@class='table table-hover consolidated-table mb-0'])[1]"));
     		   Thread.sleep(1000);
			   actions.moveToElement(element4).click().build().perform();
     		   Thread.sleep(1500);
	
				   
				   
				   // Entity
     		   
				 //  (//tr[@class='bg-light-primary'])[1]//th      17 elements
				   int noOf=driver.findElements(By.xpath("(//tr[@class='bg-light-primary'])[1]//th")).size();
					   //System.out.println("***********Entity");
					   for(int i=1;i<=noOf;i++) {
						 
						 Thread.sleep(1000);
						 String heading=driver.findElement(By.xpath("(//tr[@class='bg-light-primary'])[1]//th["+i+"]")).getText();
						//System.out.println(heading);
							test4.info(heading + "  ");
							System.out.print(heading + "  ");
						 }
				System.out.println();
				extent.flush();	   
		
				// LUCA
					   
				   int noOf2=driver.findElements(By.xpath("(//tbody)[1]//tr[1]//td")).size();
				   //System.out.println("***********LUCA");
				   for(int i=1;i<=noOf2;i++) {
					 
					 Thread.sleep(1000);
					 String heading=driver.findElement(By.xpath("(//tbody)[1]//tr[1]//td["+i+"]")).getText();
					//System.out.println(heading);
						test4.info(heading + "  ");
						System.out.print(heading + "  ");
					 }   
					System.out.println();
					extent.flush();	   
					
				
				   // TOTAL
				   
				   int noOf3=driver.findElements(By.xpath("(//tbody)[1]//tr[2]//td")).size();
				   //System.out.println("***********Total");
				   for(int i=1;i<=noOf3;i++) {
					 
					 Thread.sleep(1000);
					 String heading=driver.findElement(By.xpath("(//tbody)[1]//tr[2]//td["+i+"]")).getText();
					//System.out.println(heading);
						test4.info(heading + "  ");
						System.out.print(heading + "  ");
					 }     
					System.out.println();
					extent.flush();	   
					
					   
					   
					   
					   
				   	//WTD 
					test5.pass("***********WTD***********");
					System.out.println("***********WTD***********");
			   WebElement element5 = driver.findElement(By.xpath("(//table[@class='table table-hover consolidated-table mb-0'])[2]"));
     		   Thread.sleep(1000);
			   actions.moveToElement(element5).click().build().perform();
     		   Thread.sleep(1500);
     			extent.flush();	   
     			
				   
				   
				   // Entity
     		   
				 //  (//tr[@class='bg-light-primary'])[1]//th      17 elements
				   int noOf21=driver.findElements(By.xpath("(//tr[@class='bg-light-primary'])[2]//th")).size();
					   //System.out.println("***********Entity");
					   for(int i=1;i<=noOf21;i++) {
						 
						 Thread.sleep(1000);
						 String heading=driver.findElement(By.xpath("(//tr[@class='bg-light-primary'])[2]//th["+i+"]")).getText();
						//System.out.println(heading);
							test5.info(heading + "  ");
							System.out.print(heading + "  ");
						 }
					   System.out.println();
						extent.flush();	   
						
					   
				// LUCA
					   
				   int noOf22=driver.findElements(By.xpath("(//tbody)[2]//tr[1]//td")).size();
				   //System.out.println("***********LUCA");
				   for(int i=1;i<=noOf22;i++) {
					 
					 Thread.sleep(1000);
					 String heading=driver.findElement(By.xpath("(//tbody)[2]//tr[1]//td["+i+"]")).getText();
					//System.out.println(heading);
						test5.info(heading + "  ");
						System.out.print(heading + "  ");
					 }   
					System.out.println();
					extent.flush();	   
					
				
				   // TOTAL
				   
				   int noOf23=driver.findElements(By.xpath("(//tbody)[2]//tr[2]//td")).size();
				   // System.out.println("***********Total");
				   for(int i=1;i<=noOf23;i++) {
					 
					 Thread.sleep(1000);
					 String heading=driver.findElement(By.xpath("(//tbody)[2]//tr[2]//td["+i+"]")).getText();
					//System.out.println(heading);
						test5.info(heading + "  ");
						System.out.print(heading + "  ");
					 }     
					System.out.println();
					extent.flush();	   
					
				   
				   
				 //MTD
					test6.pass("***********MTD***********");
					System.out.println("***********MTD***********");
					   WebElement element6 = driver.findElement(By.xpath("(//table[@class='table table-hover consolidated-table mb-0'])[3]"));
		     		   Thread.sleep(1000);
					   actions.moveToElement(element6).click().build().perform();
		     		   Thread.sleep(1500);
			
						   
						   
						   // Entity
		     		   
						 //  (//tr[@class='bg-light-primary'])[1]//th      17 elements
						   int noOf31=driver.findElements(By.xpath("(//tr[@class='bg-light-primary'])[3]//th")).size();
							  // System.out.println("***********Entity");
							   for(int i=1;i<=noOf31;i++) {
								 
								 Thread.sleep(1000);
								 String heading=driver.findElement(By.xpath("(//tr[@class='bg-light-primary'])[3]//th["+i+"]")).getText();
								//System.out.println(heading);
									test6.info(heading + "  ");
									System.out.print(heading + "  ");
								 }
								System.out.println();
								extent.flush();	   
								
							   
						// LUCA
							   
						   int noOf32=driver.findElements(By.xpath("(//tbody)[3]//tr[1]//td")).size();
						   //System.out.println("***********LUCA");
						   for(int i=1;i<=noOf32;i++) {
							 
							 Thread.sleep(1000);
							 String heading=driver.findElement(By.xpath("(//tbody)[3]//tr[1]//td["+i+"]")).getText();
							//System.out.println(heading);
								test6.info(heading + "  ");
								System.out.print(heading + "  ");
							 }   
							System.out.println();
							extent.flush();	   
							
						
						   // TOTAL
						   
						   int noOf33=driver.findElements(By.xpath("(//tbody)[3]//tr[2]//td")).size();
						   //System.out.println("***********Total");
						   for(int i=1;i<=noOf33;i++) {
							 
							 Thread.sleep(1000);
							 String heading=driver.findElement(By.xpath("(//tbody)[3]//tr[2]//td["+i+"]")).getText();
							//System.out.println(heading);
								test6.info(heading + "  ");
								System.out.print(heading + "  ");
							 }		   
							System.out.println();
							extent.flush();	   
							
			   
						
				//YTD		   
							test7.pass("***********YTD***********");
							System.out.println("***********YTD***********");
				   WebElement element7 = driver.findElement(By.xpath("(//table[@class='table table-hover consolidated-table mb-0'])[4]"));
	     		   Thread.sleep(1000);
				   actions.moveToElement(element7).click().build().perform();
	     		   Thread.sleep(1500);
	     			extent.flush();	   
	     			
					   
					   
					   // Entity
	     		   
					 //  (//tr[@class='bg-light-primary'])[1]//th      17 elements
					   int noOf41=driver.findElements(By.xpath("(//tr[@class='bg-light-primary'])[4]//th")).size();
						   //System.out.println("***********Entity");
						   for(int i=1;i<=noOf41;i++) {
							 
							 Thread.sleep(1000);
							 String heading=driver.findElement(By.xpath("(//tr[@class='bg-light-primary'])[4]//th["+i+"]")).getText();
							//System.out.println(heading);
								test7.info(heading + "  ");
								System.out.print(heading + "  ");		
						   }
							System.out.println();
							extent.flush();	   
							
						   
					// LUCA
						   
					   int noOf42=driver.findElements(By.xpath("(//tbody)[4]//tr[1]//td")).size();
					   //System.out.println("***********LUCA");
					   for(int i=1;i<=noOf42;i++) {
						 
						 Thread.sleep(1000);
						 String heading=driver.findElement(By.xpath("(//tbody)[4]//tr[1]//td["+i+"]")).getText();
						//System.out.println(heading);
							test7.info(heading + "  ");
							System.out.print(heading + "  ");
						 }   
						System.out.println();
						extent.flush();	   
						
					
					   // TOTAL
					   
					   int noOf43=driver.findElements(By.xpath("(//tbody)[4]//tr[2]//td")).size();
					   //System.out.println("***********Total");
					   for(int i=1;i<=noOf43;i++) {
						 
						 Thread.sleep(1000);
						 String heading=driver.findElement(By.xpath("(//tbody)[4]//tr[2]//td["+i+"]")).getText();
						 //System.out.println(heading);
							test7.info(heading + "  ");
							System.out.print(heading + "  ");
					   }
						System.out.println();
						extent.flush();	   
						
			   
			   System.out.println("the number is 17------>>>  " +noOf43 );
						   
						   
	
			   
			   /*
			    
			    (1050, 660)

*********  Site Sales Mix  *********
97,721 (05 August 2024-11 August 2024)
92,305 (07 August 2023-13 August 2023)
********* Site YTD Sales Mix  *********
8
Jan
353,413
Feb
392,981
Mar
407,082
Apr
396,047
May
534,453
Jun
510,016
Jul
552,133
Aug
157,473
*********  Covers & Spend  *********
05 Aug
Covers: 136
Avg. Spend: 116
06 Aug
Covers: 181
Avg. Spend: 103
07 Aug
Covers: 162
Avg. Spend: 113
08 Aug
Covers: 207
Avg. Spend: 122
09 Aug
Covers: 167
Avg. Spend: 118
10 Aug
Covers: 184
Avg. Spend: 106
11 Aug
Covers: 0
Avg. Spend: 0
***********Current date***********
Entity  CY  % Split  LY  CY vs LY  Budget  CY vs Budget  CY  LY  CY vs LY  Budget  CY vs Budget  CY  LY  CY vs LY  Budget  CY vs Budget  
Luca  16K  100%  21K  -5K -23%  -  16K -  184  209  -25 -12%  -  184 -  89  102  -13 -13%  -  89 -  
Total  16K  100%  21K  -5K -23%  -  16K -  184  209  -25 -12%  -  184 -  89  102  -13 -13%  -  89 -  
***********WTD***********
Entity  CY  % Split  LY  CY vs LY  Budget  CY vs Budget  CY  LY  CY vs LY  Budget  CY vs Budget  CY  LY  CY vs LY  Budget  CY vs Budget  
Luca  98K  100%  92K  5K 6%  -  98K -  1K  925  112 12%  -  1K -  94  100  -6 -6%  -  94 -  
Total  98K  100%  92K  5K 6%  -  98K -  1K  925  112 12%  -  1K -  94  100  -6 -6%  -  94 -  
***********MTD***********
Entity  CY  % Split  LY  CY vs LY  Budget  CY vs Budget  CY  LY  CY vs LY  Budget  CY vs Budget  CY  LY  CY vs LY  Budget  CY vs Budget  
Luca  157K  100%  140K  17K 12%  -  157K -  2K  1K  189 13%  -  2K -  96  97  -1 -1%  -  96 -  
Total  157K  100%  140K  17K 12%  -  157K -  2K  1K  189 13%  -  2K -  96  97  -1 -1%  -  96 -  
***********YTD***********
Entity  CY  % Split  LY  CY vs LY  Budget  CY vs Budget  CY  LY  CY vs LY  Budget  CY vs Budget  CY  LY  CY vs LY  Budget  CY vs Budget  
Luca  -  -  3M  -3M -100%  -  - -  -  29K  -29K -100%  -  - -  -  102  -102 -100%  -  - -  
Total  -  -  3M  -3M -100%  -  - -  -  29K  -29K -100%  -  - -  -  102  -102 -100%  -  - -  
the number is 17------>>>  17
			   
			    */
			   
		   
		   
	}
}
