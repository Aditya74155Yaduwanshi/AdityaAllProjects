package Sales;

import java.util.List;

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

public class detailedSalesAnalysis2 extends UtilityComponentCOVERS {

	public detailedSalesAnalysis2(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) throws InterruptedException {
		
		// Report location
	    ExtentHtmlReporter spark = new ExtentHtmlReporter("test-output/ExtentReport_detailedSalesAnalysis 21April.html");
	
	    // Report manager
	    ExtentReports extent = new ExtentReports();
	    extent.attachReporter(spark);
	    
	    
		  
	    ExtentTest test1 = extent.createTest("Food");
	    ExtentTest test2 = extent.createTest("Drinks");
	    ExtentTest test3 = extent.createTest("Wine");
	    ExtentTest test4 = extent.createTest("Others");
	    ExtentTest test5 = extent.createTest("Lunch");
	    ExtentTest test6 = extent.createTest("Dinner");
	    ExtentTest test67 = extent.createTest("2nd others");
	    ExtentTest test7 = extent.createTest("Bar");
	    ExtentTest test8 = extent.createTest("Dining Room");
	    ExtentTest test9 = extent.createTest("Pdr");
	    ExtentTest test10 = extent.createTest("WeeklySalesbyPaymentMethod");
	    
	
	    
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
	dr.performClickOnWebelement("(//li[contains(@ng-click,'PAGE_MENU_CLICK_Fn(LINE_MENU,HEADER_MENU)')])[2]//a[normalize-space()='Detailed Sales Analysis']");
	Thread.sleep(3000);	
	Thread.sleep(1200);
			
	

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
			String year="2025";
			dr.waitForElementToAppear(1000);
			dr.performClickOnWebelement("//td[@colspan=\"7\"]//span[normalize-space()='"+year+"']");
			String month="Apr";
			dr.waitForElementToAppear(1000);
			dr.performClickOnWebelement("//td[@colspan=\"7\"]//span[normalize-space()='"+month+"']");
			dr.waitForElementToAppear(1000);
			String datee ="9";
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
				test2.pass("*********  Food  *********");

				
				 WebElement element1 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[1]"));
				 Thread.sleep(1000);
				   actions.moveToElement(element1).click().build().perform();
				
				   Thread.sleep(1000);     
				   actions.moveByOffset(-420, 10).click().build().perform();//370,y->348
				   Thread.sleep(1000);     
		   
				   for(int i=1;i<8;i++) {
						//date
						Thread.sleep(350);
						//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
						String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[1]")).getText();
						System.out.println(date);
						test2.info(date);
						//cp
						Thread.sleep(350);
						String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[1]")).getText();
						System.out.println(cp);
						test2.info(cp);
						//lp
						Thread.sleep(350);
						String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[2]")).getText();
						System.out.println(lp);
						test2.info(lp);
						//ly
						Thread.sleep(350);
						String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[3]")).getText();
						System.out.println(ly);
						test2.info(ly);	
						
						if(i!=7) {
						 Thread.sleep(1000);
						 actions.moveByOffset(137, 0).click().build().perform();	
						 System.out.println(i+"adi");
						}
						
				   }	extent.flush();
			   
				   
				   
						   

					System.out.println("*********  Drinks  *********");
					test2.pass("*********  Drinks  *********");

					
					 WebElement element2 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[2]"));
					 Thread.sleep(1000);
					   actions.moveToElement(element2).click().build().perform();
					
					   Thread.sleep(1000);     
					   actions.moveByOffset(-420, 10).click().build().perform();//370,y->348
					   Thread.sleep(1000);     
			   
					   for(int i=1;i<8;i++) {
							//date
							Thread.sleep(350);
							//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
							String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[2]")).getText();
							System.out.println(date);
							test2.info(date);
							//cp
							Thread.sleep(350);
							String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[4]")).getText();
							System.out.println(cp);
							test2.info(cp);
							//lp
							Thread.sleep(350);
							String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[5]")).getText();
							System.out.println(lp);
							test2.info(lp);
							//ly
							Thread.sleep(350);
							String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[6]")).getText();
							System.out.println(ly);
							test2.info(ly);	
							
							if(i!=7) {
							 Thread.sleep(1000);
							 actions.moveByOffset(137, 0).click().build().perform();	
							 System.out.println(i+"adi");
							}
							
					   }	extent.flush();
				   
					   
							   
							   

				System.out.println("*********  Wine  *********");
				test3.pass("*********  Wine  *********");

				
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
						String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[3]")).getText();
						System.out.println(date);
						test3.info(date);
						//cp
						Thread.sleep(350);
						String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[7]")).getText();
						System.out.println(cp);
						test3.info(cp);
						//lp
						Thread.sleep(350);
						String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[8]")).getText();
						System.out.println(lp);
						test3.info(lp);
						//ly
						Thread.sleep(350);
						String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[9]")).getText();
						System.out.println(ly);
						test3.info(ly);	
						
						if(i!=7) {
						 Thread.sleep(1000);
						 actions.moveByOffset(137, 0).click().build().perform();	
						 System.out.println(i+"adi");
						}
						
				   }	extent.flush();
			   
				   
				   

					System.out.println("*********  others  *********");
					test4.pass("*********  others  *********");

					
					 WebElement element4 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[4]"));
					 Thread.sleep(1000);
					   actions.moveToElement(element4).click().build().perform();
					
					   Thread.sleep(1000);     
					   actions.moveByOffset(-420, 10).click().build().perform();//370,y->348
					   Thread.sleep(1000);     
			   
					   for(int i=1;i<8;i++) {
							//date
							Thread.sleep(350);
							//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
							String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[4]")).getText();
							System.out.println(date);
							test4.info(date);
							//cp
							Thread.sleep(350);
							String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[10]")).getText();
							System.out.println(cp);
							test4.info(cp);
							//lp
							Thread.sleep(350);
							String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[11]")).getText();
							System.out.println(lp);
							test4.info(lp);
							//ly
							Thread.sleep(350);
							String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[12]")).getText();
							System.out.println(ly);
							test4.info(ly);	
							
							if(i!=7) {
							 Thread.sleep(1000);
							 actions.moveByOffset(137, 0).click().build().perform();	
							 System.out.println(i+"adi");
							}
							
					   }	extent.flush();
				   
									   
									   

					System.out.println("*********  Lunch  *********");
					test5.pass("*********  Lunch  *********");

					
					 WebElement element5 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[5]"));
					 Thread.sleep(1000);
					   actions.moveToElement(element5).click().build().perform();
					
					   Thread.sleep(1000);     
					   actions.moveByOffset(-420, 10).click().build().perform();//370,y->348
					   Thread.sleep(1000);     
			   
					   for(int i=1;i<8;i++) {
							//date
							Thread.sleep(350);
							//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
							String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[5]")).getText();
							System.out.println(date);
							test5.info(date);
							//cp
							Thread.sleep(350);
							String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[13]")).getText();
							System.out.println(cp);
							test5.info(cp);
							//lp
							Thread.sleep(350);
							String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[14]")).getText();
							System.out.println(lp);
							test5.info(lp);
							//ly
							Thread.sleep(350);
							String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[15]")).getText();
							System.out.println(ly);
							test5.info(ly);	
							
							if(i!=7) {
							 Thread.sleep(1000);
							 actions.moveByOffset(137, 0).click().build().perform();	
							 System.out.println(i+"adi");
							}
							
					   }	extent.flush();
				   
					   
										   
										   
										   

					System.out.println("*********  Dinner  *********");
					test6.pass("*********  Dinner  *********");

					
					 WebElement element6 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[6]"));
					 Thread.sleep(1000);
					   actions.moveToElement(element6).click().build().perform();
					
					   Thread.sleep(1000);     
					   actions.moveByOffset(-420, 10).click().build().perform();//370,y->348
					   Thread.sleep(1000);     
			   
					   for(int i=1;i<8;i++) {
							//date
							Thread.sleep(350);
							//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
							String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[6]")).getText();
							System.out.println(date);
							test6.info(date);
							//cp
							Thread.sleep(350);
							String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[16]")).getText();
							System.out.println(cp);
							test6.info(cp);
							//lp
							Thread.sleep(350);
							String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[17]")).getText();
							System.out.println(lp);
							test6.info(lp);
							//ly
							Thread.sleep(350);
							String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[18]")).getText();
							System.out.println(ly);
							test6.info(ly);	
							
							if(i!=7) {
							 Thread.sleep(1000);
							 actions.moveByOffset(137, 0).click().build().perform();	
							 System.out.println(i+"adi");
							}
							
					   }	extent.flush();
				   
					   
					System.out.println("*********  2nd Others  *********");
	test7.pass("*********  2nd Others  *********");

	
	 WebElement element67 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[7]"));
	 Thread.sleep(1000);
	   actions.moveToElement(element67).click().build().perform();
	
	   Thread.sleep(1000);     
	   actions.moveByOffset(-420, 10).click().build().perform();//370,y->348
	   Thread.sleep(1000);     

	   for(int i=1;i<8;i++) {
			//date
			Thread.sleep(350);
			//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
			String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[7]")).getText();
			System.out.println(date);
			test67.info(date);
			//cp
			Thread.sleep(350);
			String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[19]")).getText();
			System.out.println(cp);
			test67.info(cp);
			//lp
			Thread.sleep(350);
			String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[20]")).getText();
			System.out.println(lp);
			test67.info(lp);
			//ly
			Thread.sleep(350);
			String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[21]")).getText();
			System.out.println(ly);
			test67.info(ly);	
			
			if(i!=7) {
			 Thread.sleep(1000);
			 actions.moveByOffset(137, 0).click().build().perform();	
			 System.out.println(i+"adi");
			}
			
	   }	extent.flush();
   							   
				   
				   

					System.out.println("*********  Bar  *********");
					test7.pass("*********  Bar  *********");

					
					 WebElement element7 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[8]"));
					 Thread.sleep(1000);
					   actions.moveToElement(element7).click().build().perform();
					
					   Thread.sleep(1000);     
					   actions.moveByOffset(-420, 10).click().build().perform();//370,y->348
					   Thread.sleep(1000);     
			   
					   for(int i=1;i<8;i++) {
							//date
							Thread.sleep(350);
							//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
							String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText();
							System.out.println(date);
							test7.info(date);
							//cp
							Thread.sleep(350);
							String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[22]")).getText();
							System.out.println(cp);
							test7.info(cp);
							//lp
							Thread.sleep(350);
							String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[23]")).getText();
							System.out.println(lp);
							test7.info(lp);
							//ly
							Thread.sleep(350);
							String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[24]")).getText();
							System.out.println(ly);
							test7.info(ly);	
							
							if(i!=7) {
							 Thread.sleep(1000);
							 actions.moveByOffset(137, 0).click().build().perform();	
							 System.out.println(i+"adi");
							}
							
					   }	extent.flush();
				   
					   
					   
												   
												   

					System.out.println("*********  Dining Room  *********");
					test8.pass("*********  Dining Room  *********");

					

					 WebElement element8 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[9]"));
					 Thread.sleep(1000);
					   actions.moveToElement(element8).click().build().perform();
					
					   Thread.sleep(1000);     
					   actions.moveByOffset(-420, 10).click().build().perform();//370,y->348
					   Thread.sleep(1000);     
			   
					   for(int i=1;i<8;i++) {
							//date
							Thread.sleep(350);
							//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
							String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[9]")).getText();
							System.out.println(date);
							test8.info(date);
							//cp
							Thread.sleep(350);
							String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[25]")).getText();
							System.out.println(cp);
							test8.info(cp);
							//lp
							Thread.sleep(350);
							String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[26]")).getText();
							System.out.println(lp);
							test8.info(lp);
							//ly
							Thread.sleep(350);
							String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[27]")).getText();
							System.out.println(ly);
							test8.info(ly);	
							
							if(i!=7) {
							 Thread.sleep(1000);
							 actions.moveByOffset(137, 0).click().build().perform();	
							 System.out.println(i+"adi");
							}
							
					   }	extent.flush();
												   
//													   
													   
													   

//					System.out.println("*********  Pdr  *********");
//					test9.pass("*********  Pdr  *********");
//
//					
//					 WebElement element9 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[10]"));
//					 Thread.sleep(1000);
//					   actions.moveToElement(element9).click().build().perform();
//					
//					   Thread.sleep(1000);     
//					   actions.moveByOffset(-420, 10).click().build().perform();//370,y->348
//					   Thread.sleep(1000);     
//			   
//					   for(int i=1;i<8;i++) {
//							//date
//							Thread.sleep(350);
//							//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
//							String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[10]")).getText();
//							System.out.println(date);
//							test9.info(date);
//							//cp
//							Thread.sleep(350);
//							String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[28]")).getText();
//							System.out.println(cp);
//							test9.info(cp);
//							//lp
//							Thread.sleep(350);
//							String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[29]")).getText();
//							System.out.println(lp);
//							test9.info(lp);
//							//ly
//							Thread.sleep(350);
//							String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[30]")).getText();
//							System.out.println(ly);
//							test9.info(ly);	
//							
//							if(i!=7) {
//							 Thread.sleep(1000);
//							 actions.moveByOffset(137, 0).click().build().perform();	
//							 System.out.println(i+"adi");
//							}
//							
//					   }	extent.flush();
//				   
					   
					   
														   
														   
														   
														   
														   
														   
														   
								   
	   
	   System.out.println("*********   Weekly Sales by Payment Method  *********");
	   test10.pass("*********   Weekly Sales by Payment Method  *********");
	   
	   
	   // by try and catch followed by graph.
//		
////		 Thread.sleep(1000);
////		 Thread.sleep(1000);
////		 Thread.sleep(1000);Thread.sleep(1000);
////		 Thread.sleep(1000);
////		 Thread.sleep(1000);
////		 Thread.sleep(1000);
//	   JavascriptExecutor js1 = (JavascriptExecutor) driver;
//	   js1.executeScript("window.scrollTo(0, document.body.scrollHeight);");   
//	   	 Thread.sleep(1000);
//		 Thread.sleep(1000);
//
//
////		 WebElement element10 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[11]"));
////		 Thread.sleep(1000);
////		 actions.moveToElement(element10).click().build().perform();
//		
////		   Thread.sleep(1000);     
////		   actions.moveByOffset(-400, 10).contextClick().build().perform();//370,y->348
//			 Thread.sleep(1000);
//
//		List<WebElement> data=driver.findElements(By.xpath("//*[name()='g' and @class=\"apexcharts-bar-series apexcharts-plot-series\"]//*[name()='g' and @class=\"apexcharts-series\"]"));
//		System.out.println(data);
//		
//		Thread.sleep(1000);Thread.sleep(1000);
//		int data1=driver.findElements(By.xpath("//*[name()='g' and @class=\"apexcharts-bar-series apexcharts-plot-series\"]//*[name()='g' and @class=\"apexcharts-series\"]")).size();
//		System.out.println(data1);   //10
//		
//		Thread.sleep(1000);Thread.sleep(1000);Thread.sleep(1000);
//		
//		int data2=driver.findElements(By.xpath("(//*[name()='g' and @class=\"apexcharts-bar-series apexcharts-plot-series\"]//*[name()='g'and@class=\"apexcharts-series\"])[1]//*[name()='path']")).size();
//		System.out.println(data2);   //7
//		
//		
////		Thread.sleep(1000);Thread.sleep(1000);Thread.sleep(1000);
////		for(WebElement d:data) {
////			String s=d.getAttribute("seriesName");
////			System.out.println(s);
////			Thread.sleep(1000);Thread.sleep(1000);
////		}
//		
//		for(int i=1;i<=data1;i++) {
//			driver.findElement(By.xpath("(//*[name()='g' and @class=\"apexcharts-bar-series apexcharts-plot-series\"]//*[name()='g' and @class=\"apexcharts-series\"])["+i+"]"));
//			Thread.sleep(1000);Thread.sleep(1000);
//			for(int j=1;j<=data2;j++) {
//				//String adad=driver.findElement(By.xpath("((//*[name()='g' and @class=\"apexcharts-bar-series apexcharts-plot-series\"]//*[name()='g' and @class=\"apexcharts-series\"])["+i+"]//*[name()='path'])["+j+"]")).getAttribute("val");
//			
//			try	{
//				driver.findElement(By.xpath("((//*[name()='g' and @class=\"apexcharts-bar-series apexcharts-plot-series\"]//*[name()='g' and @class=\"apexcharts-series\"])["+i+"]//*[name()='path'])["+j+"]")).click();
//			}
//			catch (Exception e) {
//				// TODO: handle exception
//			}
//				
//				//System.out.println(adad);
//				Thread.sleep(1000);
//				
//				
//				
////				try {
////							//String date=driver.findElement(By.xpath("(//div[@class='col-xxl-12 col-ed-12 col-xl-12 box-col-4']//div[@class=\"apexcharts-tooltip apexcharts-theme-light\"]//div[@class=\"apexcharts-tooltip-title\"])")).getText();
////							WebElement date=driver.findElement(By.xpath("//div[@class='apexcharts-tooltip apexcharts-theme-light apexcharts-active']"));
////							JavascriptExecutor js1 = (JavascriptExecutor) driver;
////							String text = (String) js1.executeScript("return arguments[0].textContent;", date);
////							System.out.println(text);
////							Thread.sleep(1000);
////					}
////			catch (Exception e) {
////						// TODO: handle exception
////					}
//				
//				
//				try {
//					
//						String cardName=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active']//div[@class='apexcharts-tooltip-y-group'])//span[1]")).getText();
//						System.out.println(cardName);
//						Thread.sleep(1000);
//				}
//				catch (Exception e) {
//					// TODO: handle exception
//				}
//						
//					
//				try {
//						String amount=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active']//div[@class='apexcharts-tooltip-y-group'])//span[2]")).getText();
//						System.out.println(amount);
//						Thread.sleep(1000);
//				}
//				catch (Exception e) {
//					// TODO: handle exception
//				}
//						
//						
//						
//			}
//		
//		}
		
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
		
//		for(int i=1;i<=8;i++) {
//		System.out.println(driver.findElement(By.xpath("//table[@class='table table-hover consolidated-table']//thead//tr//th["+i+1+"]")).getText());	
//		Thread.sleep(1000);

		System.out.println(Paymentsize);
		for(int j=1;j<=Paymentsize;j++) {
			
			for(int k=1;k<=8;k++) {
			Thread.sleep(500);
			System.out.println(driver.findElement(By.xpath("//table[@class='table table-hover consolidated-table']//tbody//tr["+j+"]//td["+k+"]")).getText());	
			//.out.println("loop");
			
		}
		
		}	
		
		
//		}
		
	}
	
	
}
