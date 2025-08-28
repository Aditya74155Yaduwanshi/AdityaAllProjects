package Sales;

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

public class salesSummary1 extends UtilityComponentCOVERS{

public salesSummary1(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

public static void main(String[] args) throws InterruptedException {
				
				// Report location
			    ExtentHtmlReporter spark = new ExtentHtmlReporter("test-output/ExtentReport_SalesSummary 21April.html");
			
			    // Report manager
			    ExtentReports extent = new ExtentReports();
			    extent.attachReporter(spark);
			    
			    
				  
			    ExtentTest test1 = extent.createTest("Total Details");
			    ExtentTest test2 = extent.createTest("Sales Trend");
			    ExtentTest test3 = extent.createTest("Covers & Spend Trend");
			    ExtentTest test4 = extent.createTest("Category Breakdown");
			    
			    
			
			    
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
		dr.performClickOnWebelement("(//li[contains(@ng-click,'PAGE_MENU_CLICK_Fn(LINE_MENU,HEADER_MENU)')])[1]//a[normalize-space()='Sales Summary']");
		Thread.sleep(3000);	
		//dr.performClickOnWebelement("//li[@class=\"has-sub ng-scope\"]//a[normalize-space()='Sales']");
		Thread.sleep(1200);
				
		
		
		//Week   we done custom   *********************
		
		// dropdown
				//Date 
		
		String lastWeek= "yes";
		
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
		
				
				String monthANDyear="December 2024";
				
				String startDate="30";
				String endDate="5";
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
			String Sales=driver.findElement(By.xpath("(//div[@class='widget-content d-block'])[1]")).getText();		
			Thread.sleep(1000);
			
			
			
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
			String Covers=driver.findElement(By.xpath("(//div[@class='widget-content d-block'])[2]")).getText();			
			Thread.sleep(500);
			//String StaffCost=driver.findElement(By.xpath("//a[@href='#!/PI_Staff_Summary']//div[@class='card widget-hover mb-0 border-t-grey']//div[@class='card-body py-0 px-3 radial-progress-card']//div//div[@class='sale-details text-nowrap mb-1']//h5")).getText();
			String SPH=driver.findElement(By.xpath("(//div[@class='widget-content d-block'])[3]")).getText();
			Thread.sleep(500);
			//String Profit=driver.findElement(By.xpath("//a[@href='#!/PI_Weekly_P_L']//div[@class='card widget-hover mb-0 border-t-grey']//div[@class='card-body py-0 px-3 radial-progress-card']//div//div[@class='sale-details text-nowrap mb-1']//h5")).getText();		
			String serviceChargeCollected=driver.findElement(By.xpath("(//div[@class='widget-content d-block'])[4]")).getText();		
			String Discount=driver.findElement(By.xpath("(//div[@class='widget-content d-block'])[5]")).getText();		
			String Voids=driver.findElement(By.xpath("(//div[@class='widget-content d-block'])[6]")).getText();		
			Thread.sleep(500);
			System.out.println("The Sales is "+Sales);
			test1.pass("The Sales is "+Sales);
			System.out.println("The Covers is "+Covers);
			test1.pass("The Covers is "+Covers);
			System.out.println("The SPH is "+SPH);
			test1.pass("The SPH is "+SPH);
			System.out.println("The serviceChargeCollected is "+serviceChargeCollected);
			test1.pass("The serviceChargeCollected is "+serviceChargeCollected);
			System.out.println("The Discount is "+Discount);
			test1.pass("The Discount is "+Discount);
			System.out.println("The Voids is "+Voids);
			test1.pass("The Voids is "+Voids);
			extent.flush();

			
	
			
			Thread.sleep(2000);
			
			
			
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

			   
			   for(int i=1;i<8;i++) {
				
			//   	 Thread.sleep(1000);
			//	     actions.moveByOffset(20, 0).click().build().perform();//370,y->348
					//date
					Thread.sleep(350);
					//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
					String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[1]")).getText();
					System.out.println(date);
					test2.pass(date);
					//current
					Thread.sleep(350);
					String current=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[1]")).getText();
					System.out.println(current);
					test2.info(current);
					//budget
					Thread.sleep(350);
					String budget=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[2]")).getText();
					System.out.println(budget);
					test2.info(budget);
					//ly
					Thread.sleep(350);
					String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[3]")).getText();
					System.out.println(ly);
					test2.info(ly);	
					//System.out.println("adi");
			//		
					if(i!=7) {
					 Thread.sleep(1000);
					 actions.moveByOffset(137, 0).click().build().perform();	
					 System.out.println(i+"adi");
					}
					
					// if(i==6) {
					// Thread.sleep(1000);
					// actions.moveByOffset(0, 0).click().build().perform();
					// System.out.println("7777");}
			   }	extent.flush();
			   
			   
			
			
			
			
			System.out.println("*********  covers Trend  *********");
			
			
			
			 WebElement element10 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[2]"));
			 Thread.sleep(1000);
			   actions.moveToElement(element10).click().build().perform();
			
			   Thread.sleep(1000);     
			   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
				 Thread.sleep(1000);

			  // Thread.sleep(2000);	
	     	  // actions.moveByOffset(130, 10).contextClick().build().perform();//370,y->348

			   
			   for(int i=1;i<8;i++) {
				
			//   	 Thread.sleep(1000);
			//	     actions.moveByOffset(20, 0).click().build().perform();//370,y->348
					//date
					Thread.sleep(350);
					//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
					String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[2]")).getText();
					System.out.println(date);
					test3.pass(date);
					//current
					Thread.sleep(350);
					String current=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[4]")).getText();
					System.out.println(current);
					test3.info(current);
					//budget
					Thread.sleep(350);
					String budget=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[5]")).getText();
					System.out.println(budget);
					test3.info(budget);
					//ly
					Thread.sleep(350);
					String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[6]")).getText();
					System.out.println(ly);
					test3.info(ly);	
					//System.out.println("adi");
			//		
					
					if(i!=7) {
					 Thread.sleep(1000);
					 actions.moveByOffset(134, 0).click().build().perform();	
					 System.out.println(i+"adi");
					}
					
					// if(i==6) {
					// Thread.sleep(1000);
					// actions.moveByOffset(0, 0).click().build().perform();
					// System.out.println("7777");}
			   }	extent.flush();
			   
			   
			   System.out.println("*********  Category Breakdown  *********");
				
				
				
				 WebElement element11 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[3]"));
				 Thread.sleep(1000);
				   actions.moveToElement(element11).click().build().perform();
				
//				   Thread.sleep(1000);     
//				   actions.moveByOffset(-400, 10).contextClick().build().perform();//370,y->348
					 Thread.sleep(1000);

				 String data=driver.findElement(By.xpath("((//*[name()='g' and @class=\"apexcharts-series\"])[8]//*[name()='path'])[1]")).getAttribute("val");
				System.out.println(data);
				js.executeScript("window.scrollBy(0, 80);");
				
				 Thread.sleep(1000);
				 Thread.sleep(1000);// Red one strip.
				 System.out.println("********* Red one rect *********");
					test4.pass("********* Red one rect *********"); 
				 for(int i=1;i<=4;i++) {
				 try {
				 driver.findElement(By.xpath("((//*[name()='g' and @class=\"apexcharts-series\"])[8]//*[name()='path'])["+i+"]")).click();
				 Thread.sleep(1000);
				// try {
				 String current=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active']//span[@class='apexcharts-tooltip-text-y-value'])[7]")).getText();
					System.out.println(current);
					test4.info(current);
				 }
				 catch (Exception e) {
					 System.out.println("0");
						test4.info("0");					}
				 }extent.flush();
					
					
				 Thread.sleep(1000);
				 Thread.sleep(1000);// blue one strip.
				System.out.println("********* blue one rect *********");
				test4.pass("********* blue one rect *********"); 
				 for(int i=1;i<=4;i++) {
					 try {
				 driver.findElement(By.xpath("((//*[name()='g' and @class=\"apexcharts-series\"])[7]//*[name()='path'])["+i+"]")).click();
				 Thread.sleep(1000);
				// try {
				 String current2=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active']//span[@class='apexcharts-tooltip-text-y-value'])[7]")).getText();
					System.out.println(current2);
					test4.info(current2);
				 }
				 catch (Exception e) {
						System.out.println("0");
						test4.info("0");			
						}
				
				 }extent.flush();
						
					
					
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
			
	/*
	 (1050, 660)

The Sales is Sales
0
LP 0%
LY 100 %
The Covers is Covers
0
LP 0%
LY 100 %
The SPH is SPH
0.0
LP 0%
LY 100 %
The serviceChargeCollected is Service Charge Collected
0
LP 0%
LY 100 %
% of Sales: 0%
The Discount is Discount
0
LP 0%
LY 100 %
% of Sales: 0%
The Voids is Voids
0
LP 0%
LY 0 %
% of Sales: 0%
*********  Sales Trend  *********
08 Jul
Current: 21,610
Budget: 0
LY: 20,355
1adi
09 Jul
Current: 24,558
Budget: 0
LY: 0
2adi
10 Jul
Current: 15,880
Budget: 0
LY: 0
3adi
11 Jul
Current: 24,965
Budget: 0
LY: 11,365
4adi
12 Jul
Current: 21,373
Budget: 0
LY: 20,749
5adi
13 Jul
Current: 22,145
Budget: 0
LY: 27,743
6adi
14 Jul
Current: 0
Budget: 0
LY: 24,652
*********  covers Trend  *********
08 Jul
Covers: 196
SPH: 110
LY Covers: 199
1adi
09 Jul
Covers: 206
SPH: 119
LY Covers: 0
2adi
10 Jul
Covers: 184
SPH: 86
LY Covers: 0
3adi
11 Jul
Covers: 233
SPH: 107
LY Covers: 130
4adi
12 Jul
Covers: 203
SPH: 105
LY Covers: 210
5adi
13 Jul
Covers: 214
SPH: 103
LY Covers: 212
6adi
14 Jul
Covers: 0
SPH: 0
LY Covers: 207
*********  Category Breakdown  *********
59
(61,868.04) 59%
(6,976.49) 7%
(34,632.50) 33%
(1,386.25) 1%
********* blue one rect *********
(79,020.23) 61%
(8,672.28) 7%
(42,775.96) 33%
0	
	 */
			
		
	
	
}
	
	
}
