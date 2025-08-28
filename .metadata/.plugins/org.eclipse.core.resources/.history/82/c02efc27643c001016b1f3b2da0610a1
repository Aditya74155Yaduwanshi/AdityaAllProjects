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

public class Covers3 extends UtilityComponentCOVERS{

	public Covers3(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	
	public static void main(String[] args) throws InterruptedException {
		
		// Report location
	    ExtentHtmlReporter spark = new ExtentHtmlReporter("test-output/ExtentReport_Covers Complete 2may2025 Week 16 dated 21 Apr 2025 -27 Apr 2025.html");
	
	    // Report manager
	    ExtentReports extent = new ExtentReports();
	    extent.attachReporter(spark);
	    
	    
		  
	    ExtentTest test1 = extent.createTest("Private Dining Room");
	    ExtentTest test2 = extent.createTest("Terrace");
	    ExtentTest test3 = extent.createTest("The Bar");
	    ExtentTest test4 = extent.createTest("The Dining Room");
	    ExtentTest test5 = extent.createTest("Lunch");
	    ExtentTest test6 = extent.createTest("Dinner");
	   // ExtentTest test7 = extent.createTest("others may be");

	    
	    ExtentTest test8 = extent.createTest("2nd Private Dining Room");
	    ExtentTest test9 = extent.createTest("2nd Terrace");
	    ExtentTest test10 = extent.createTest("2nd The Bar");
	    ExtentTest test11 = extent.createTest("2nd The Dining Room");
	    ExtentTest test12 = extent.createTest("2nd Lunch");
	    ExtentTest test13 = extent.createTest("2nd Dinner");
	    //ExtentTest test14 = extent.createTest("2nd others may be");
	    ExtentTest test15 = extent.createTest("Reservations by Source may be here");//

	    
	    ExtentTest test18 = extent.createTest("Reservations Status");
	    ExtentTest test19 = extent.createTest("Reservation by Party Size");
	    ExtentTest test20 = extent.createTest("Reservation by TimeSlot");
	    ExtentTest test21 = extent.createTest("Reservations by Source may be here");//

	    
	    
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
dr.performClickOnWebelement("//li[@ng-click=\"PAGE_MENU_CLICK_Fn(LINE_MENU,HEADER_MENU)\"][4]//a[normalize-space()='Covers']");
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
		String month="Mar";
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
//	Thread.sleep(3000);	
	Thread.sleep(1200);	
//	Thread.sleep(3000);	
//	Thread.sleep(3000);	
//	
		
	
	
	
	
	
	System.out.println("*********  Private Dining Room  *********");
	test1.pass("*********  Private Dining Room  *********");

	
	 WebElement element1 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[1]"));
	 Thread.sleep(1000);
	   actions.moveToElement(element1).click().build().perform();
	
	   Thread.sleep(1000);     
	   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
	   Thread.sleep(1000);     

	   for(int i=1;i<8;i++) {
			//date
			Thread.sleep(350);
			//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
			String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[1]")).getText();
			System.out.println(date);
			test1.info(date);
			//cp
			Thread.sleep(350);
			String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[1]")).getText();
			System.out.println(cp);
			test1.info(cp);
			//lp
			Thread.sleep(350);
			String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[2]")).getText();
			System.out.println(lp);
			test1.info(lp);
			//ly
			Thread.sleep(350);
			String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[3]")).getText();
			System.out.println(ly);
			test1.info(ly);	
			
			if(i!=7) {
			 Thread.sleep(1000);
			 actions.moveByOffset(134, 0).click().build().perform();	
			 System.out.println(i+"adi");
			}
			
	   }	extent.flush();
   
		
	   System.out.println("********* Terrace  *********");
	   test2.pass("*********  Terrace  *********");
	   WebElement element2 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[2]"));
		 Thread.sleep(1000);
		   actions.moveToElement(element2).click().build().perform();
		
		   Thread.sleep(1000);     
		   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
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
				 actions.moveByOffset(134, 0).click().build().perform();	
				 System.out.println(i+"adi");
				}
				
		   }	extent.flush();
		
		   
		   
		   System.out.println("*********  The Bar  *********");
		   test3.pass("********* The Bar  *********");
		
		   WebElement element3 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[3]"));
			 Thread.sleep(1000);
			   actions.moveToElement(element3).click().build().perform();
			
			   Thread.sleep(1000);     
			   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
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
					 actions.moveByOffset(134, 0).click().build().perform();	
					 System.out.println(i+"adi");
					}
					
			   }	extent.flush();
			
			
			   System.out.println("*********  The Dining Room  *********");
			   test4.pass("*********  The Dining Room  *********");
			   WebElement element4 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[4]"));
				 Thread.sleep(1000);
				   actions.moveToElement(element4).click().build().perform();
				
				   Thread.sleep(1000);     
				   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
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
						 actions.moveByOffset(134, 0).click().build().perform();	
						 System.out.println(i+"adi");
						}
						
				   }	extent.flush();
				
				   
				   
				   
				   System.out.println("*********  Lunch  *********");
				   test5.pass("*********  Lunch  *********");
				   WebElement element5 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[5]"));
					 Thread.sleep(1000);
					   actions.moveToElement(element5).click().build().perform();
					
					   Thread.sleep(1000);     
					   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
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
							 actions.moveByOffset(134, 0).click().build().perform();	
							 System.out.println(i+"adi");
							}
							
					   }	extent.flush();
					
					
					   
					   System.out.println("*********  Dinner  *********");
					   test6.pass("********* Dinner  *********");
					   WebElement element6 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[6]"));
						 Thread.sleep(1000);
						   actions.moveToElement(element6).click().build().perform();
						
						   Thread.sleep(1000);     
						   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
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
								 actions.moveByOffset(134, 0).click().build().perform();	
								 System.out.println(i+"adi");
								}
								
						   }	extent.flush();
						
			
				
				
						
						
		
				int k=1;    //(difference b/w k++ and ++k I KNOW.....thats why k=1 not k=0)		   
						   

				System.out.println("*********  2nd Private Dining Room  *********");
				test8.pass("********* 2nd Private Dining Room  *********");

				
				 WebElement element8 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[8]"));
				 Thread.sleep(1000);
				   actions.moveToElement(element8).click().build().perform();
				
				   Thread.sleep(1000);     
				   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
				   Thread.sleep(1000);     

				   for(int i=1;i<8;i++) {
						//date
						Thread.sleep(350);
						//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
						//String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText();
						String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[7]")).getText();
						System.out.println(date);
						test8.info(date);
						//cp
						Thread.sleep(350);
						//String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])["+ k++ +"]")).getText();
						String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[19]")).getText();
						System.out.println(cp);
						test8.info(cp);
						//lp
						Thread.sleep(350);
						String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[20]")).getText();
						System.out.println(lp);
						test8.info(lp);
						//ly
						Thread.sleep(350);
						String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[21]")).getText();
						System.out.println(ly);
						test8.info(ly);	
						
						if(i!=7) {
						 Thread.sleep(1000);
						 actions.moveByOffset(134, 0).click().build().perform();	
						 System.out.println(i+"adi");
						}
						
				   }	extent.flush();
			   
					
				   System.out.println("********* 2nd Terrace  *********");
				   test9.pass("********* 2nd Terrace  *********");
				   WebElement element9 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[9]"));
					 Thread.sleep(1000);
					   actions.moveToElement(element9).click().build().perform();
					
					   Thread.sleep(1000);     
					   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
					   Thread.sleep(1000);     

					   for(int i=1;i<8;i++) {
							//date
							Thread.sleep(350);
							//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
							//String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[9]")).getText();
							String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText();
							System.out.println(date);
							test9.info(date);
							//cp
							Thread.sleep(350);
							String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[22]")).getText();
							System.out.println(cp);
							test9.info(cp);
							//lp
							Thread.sleep(350);
							String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[23]")).getText();
							System.out.println(lp);
							test9.info(lp);
							//ly
							Thread.sleep(350);
							String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[24]")).getText();
							System.out.println(ly);
							test9.info(ly);	
							
							if(i!=7) {
							 Thread.sleep(1000);
							 actions.moveByOffset(134, 0).click().build().perform();	
							 System.out.println(i+"adi");
							}
							
					   }	extent.flush();
					
					   
					   
					   System.out.println("*********  2nd The Bar  *********");
					   test10.pass("********* 2nd The Bar  *********");
					   WebElement element10 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[10]"));
						 Thread.sleep(1000);
						   actions.moveToElement(element10).click().build().perform();
						
						   Thread.sleep(1000);     
						   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
						   Thread.sleep(1000);     

						   for(int i=1;i<8;i++) {
								//date
								Thread.sleep(350);
								//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
								//String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[10]")).getText();
								String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[9]")).getText();
								System.out.println(date);
								test10.info(date);
								//cp
								Thread.sleep(350);
								String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[25]")).getText();
								System.out.println(cp);
								test10.info(cp);
								//lp
								Thread.sleep(350);
								String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[26]")).getText();
								System.out.println(lp);
								test10.info(lp);
								//ly
								Thread.sleep(350);
								String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[27]")).getText();
								System.out.println(ly);
								test10.info(ly);	
								
								if(i!=7) {
								 Thread.sleep(1000);
								 actions.moveByOffset(134, 0).click().build().perform();	
								 System.out.println(i+"adi");
								}
								
						   }	extent.flush();
							
						 
						   
						   System.out.println("*********  2nd The Dining Room  *********");
							test11.pass("*********  2nd The Dining Room  *********");
						   WebElement element11 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[11]"));
							 Thread.sleep(1000);
							   actions.moveToElement(element11).click().build().perform();
							
							   Thread.sleep(1000);     
							   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
							   Thread.sleep(1000);     

							   for(int i=1;i<8;i++) {
									//date
									Thread.sleep(350);
									//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
									String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[10]")).getText();
									System.out.println(date);
									test11.info(date);
									//cp
									Thread.sleep(350);
									String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[28]")).getText();
									System.out.println(cp);
									test11.info(cp);
									//lp
									Thread.sleep(350);
									String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[29]")).getText();
									System.out.println(lp);
									test11.info(lp);
									//ly
									Thread.sleep(350);
									String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[30]")).getText();
									System.out.println(ly);
									test11.info(ly);	
									
									if(i!=7) {
									 Thread.sleep(1000);
									 actions.moveByOffset(134, 0).click().build().perform();	
									 System.out.println(i+"adi");
									}
									
							   }	extent.flush();
							
							
							   
							   
							   
							   System.out.println("********* 2nd Lunch  *********");
							   test12.pass("********* 2nd Lunch  *********");
							   WebElement element12 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[12]"));
								 Thread.sleep(1000);
								   actions.moveToElement(element12).click().build().perform();
								
								   Thread.sleep(1000);     
								   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
								   Thread.sleep(1000);     

								   for(int i=1;i<8;i++) {
										//date
										Thread.sleep(350);
										//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
										String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[11]")).getText();
										System.out.println(date);
										test12.info(date);
										//cp
										Thread.sleep(350);
										String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[31]")).getText();
										System.out.println(cp);
										test12.info(cp);
										//lp
										Thread.sleep(350);
										String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[32]")).getText();
										System.out.println(lp);
										test12.info(lp);
										//ly
										Thread.sleep(350);
										String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[33]")).getText();
										System.out.println(ly);
										test12.info(ly);	
										
										if(i!=7) {
										 Thread.sleep(1000);
										 actions.moveByOffset(134, 0).click().build().perform();	
										 System.out.println(i+"adi");
										}
										
								   }	extent.flush();
						
								
								   
								   System.out.println("********* 2nd Dinner  *********");
								   test13.pass("********* 2nd Dinner  *********");
								   WebElement element13 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[13]"));
									 Thread.sleep(1000);
									   actions.moveToElement(element13).click().build().perform();
									
									   Thread.sleep(1000);     
									   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
									   Thread.sleep(1000);     

									   for(int i=1;i<8;i++) {
											//date
											Thread.sleep(350);
											//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
											String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[12]")).getText();
											System.out.println(date);
											test13.info(date);
											//cp
											Thread.sleep(350);
											String cp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[34]")).getText();
											System.out.println(cp);
											test13.info(cp);
											//lp
											Thread.sleep(350);
											String lp=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[35]")).getText();
											System.out.println(lp);
											test13.info(lp);
											//ly
											Thread.sleep(350);
											String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[36]")).getText();
											System.out.println(ly);
											test13.info(ly);	
											
											if(i!=7) {
											 Thread.sleep(1000);
											 actions.moveByOffset(134, 0).click().build().perform();	
											 System.out.println(i+"adi");
											}
											
									   }	extent.flush();
													   
						   
		

										/*
					
//					****************************************************<<<<<<<<<<<<<<<<.
					
					//           RESERVATIUON BY SOURCE       
																	//(100% Working correctly fetching all details)

						
					//indexing change according to data loads.	
					//////// WebElement elementTTT = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[8]"));
						Thread.sleep(1000);				   
					   int ReservationbysourceBOOKING = driver.findElements(By.xpath("//*[name()='g'][@class=\"apexcharts-series\"][@seriesName=\"Booking\"]//*[name()='path']")).size();
						System.out.println(ReservationbysourceBOOKING);//however this always come 7 we hardcode it.
						   
					   
						for(int i=1;i<=ReservationbysourceBOOKING;i++)		{
							Thread.sleep(1000);
							driver.findElement(By.xpath("//*[name()='g'][@class=\"apexcharts-series\"][@seriesName=\"Booking\"]//*[name()='path']["+i+"]")).click();
							Thread.sleep(1000);
							String text=driver.findElement(By.xpath("(//div[@class=\"apexcharts-tooltip-y-group\"])[22]")).getText();
							System.out.println(text);
						}		   
										   
						Thread.sleep(1000);				   
						  // int ReservationbysourceRESERVATION = driver.findElements(By.xpath("//*[name()='g'][@class=\"apexcharts-series\"][@seriesName=\"Booking\"]//*[name()='path']")).size();
						  //	System.out.println(ReservationbysourceRESERVATION);//however this always come 7 we hardcode it.
							   
						   
							for(int i=1;i<=7;i++)		{
								Thread.sleep(1000);
								driver.findElement(By.xpath("//*[name()='g'][@class=\"apexcharts-series\"][@seriesName=\"Reservation\"]//*[name()='path']["+i+"]")).click();
								Thread.sleep(1000);
								String text=driver.findElement(By.xpath("(//div[@class=\"apexcharts-tooltip-y-group\"])[22]")).getText();
								System.out.println(text);
							}				   
							
							Thread.sleep(1000);				   
							//   int ReservationbysourceWALKIN = driver.findElements(By.xpath("//*[name()='g'][@class=\"apexcharts-series\"][@seriesName=\"Booking\"]//*[name()='path']")).size();
							//	System.out.println(ReservationbysourceWALKIN);// however this always come 7 we hardcode it.
							   
								for(int i=1;i<=7;i++)		{
									Thread.sleep(1000);
									driver.findElement(By.xpath("//*[name()='g'][@class=\"apexcharts-series\"][@seriesName=\"WalkxIn\"]//*[name()='path']["+i+"]")).click();
									Thread.sleep(1000);
									String text=driver.findElement(By.xpath("(//div[@class=\"apexcharts-tooltip-y-group\"])[22]")).getText();
									System.out.println(text);
								}
								
								/*
								 proof that its working fine->
								 7
				Booking: 853
				Booking: 830
				Booking: 883
				Booking: 779
				Booking: 884
				Booking: 776
				Booking: 924
				Reservation: 651
				Reservation: 546
				Reservation: 623
				Reservation: 736
				Reservation: 680
				Reservation: 755
				Reservation: 629
				Walk In: 62
				Walk In: 101
				Walk In: 108
				Walk In: 113
				Walk In: 88
				Walk In: 87
				Walk In: 100
								 */
					
											
				//   <<<<<<<<<<<<<<<*****************************************************************>>>>>>>>>>.

										   	
												
					
					
					
								//	           RESERVATIUON STATUS      
																		//indexing change according to data loads.(for now)
								
											//(100% Working correctly fetching all details)
								
									   
									   System.out.println("********* RESERVATIUON STATUS  *********");
									   test18.pass("********* RESERVATIUON STATUS  *********");
										WebElement adi=driver.findElement(By.xpath("(//div[@class='table-responsive scrollbar-wrapper'])[1]"));
										Thread.sleep(1000);
										   actions.moveToElement(adi).click().build().perform();
											Thread.sleep(1000);
											
											
											//Status
										for(int i=1;i<=11;i++)		{
											Thread.sleep(700);
											String text=	driver.findElement(By.xpath("(//thead[@class='table-header-fixed'])[1]//th["+i+"]")).getText();
											System.out.println(text);
											test18.info(text);
											Thread.sleep(700);
										}
									
										
										//Canceled
										for(int i=1;i<=11;i++)		{
											Thread.sleep(700);
											String text=	driver.findElement(By.xpath("(//tr[@class='ng-scope'])[1]//td["+i+"]")).getText();
											System.out.println(text);
											test18.info(text);
											Thread.sleep(700);
										}
										//Complete
										for(int i=1;i<=11;i++)		{
											Thread.sleep(700);
											String text=	driver.findElement(By.xpath("(//tr[@class='ng-scope'])[2]//td["+i+"]")).getText();
											System.out.println(text);
											test18.info(text);
											Thread.sleep(700);
										}
										//No Shows
										for(int i=1;i<=11;i++)		{
											Thread.sleep(700);
											String text=	driver.findElement(By.xpath("(//tr[@class='ng-scope'])[3]//td["+i+"]")).getText();
											System.out.println(text);
											test18.info(text);
											Thread.sleep(700);
										}
									
										
										//Total
										for(int i=1;i<=11;i++)		{
											Thread.sleep(700);
											String text=	driver.findElement(By.xpath("(//tr[@class='ng-scope t-footer'])//td["+i+"]")).getText();
											System.out.println(text);
											test18.info(text);
											Thread.sleep(700);
										}
										extent.flush();
										
										/*
										 proof that its working fine->
										 7
						Status
				Mon
				Tue
				Wed
				Thu
				Fri
				Sat
				Sun
				Total
				% of Total Reservation
				LW
				Complete
				181
				130
				210
				212
				207
				202
				0
				1,142
				25%
				0
				Cancelled
				60
				36
				41
				90
				40
				77
				0
				344
				8%
				0
				No Shows
				6
				2
				3
				2
				10
				4
				0
				27
				1%
				0
				Total
				470
				687
				812
				888
				803
				865
				0
				4,525
				-
				0

										 */
											
							
				// ***********************************************************************************>>>>>>>>>>>>.					   
										   
					
															   
									   
						   
						   
						
//		<<<<<<<<<<<<<****************************************************.
	Thread.sleep(1000);
		
	js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
	Thread.sleep(1000);
	Thread.sleep(1000);
	Thread.sleep(1000);

	
	
						//           RESERVATIUON BY Party Size      
																		//(100% Working correctly fetching all details)

						System.out.println("********* RESERVATIUON BY Party Size  *********");
						test19.pass("********* RESERVATIUON BY Party Size  *********");
	   
						WebElement adii=driver.findElement(By.xpath("(//div[@class='table-responsive scrollbar-wrapper'])[2]"));
						Thread.sleep(1000);
						   actions.moveToElement(adii).click().build().perform();
							Thread.sleep(1000);
							
							
							//party size
						for(int i=1;i<=9;i++)		{
							Thread.sleep(700);
							String text=	driver.findElement(By.xpath("(//thead[@class='table-header-fixed'])[2]//th["+i+"]")).getText();
							System.out.println(text);
							test19.info(text);
							Thread.sleep(700);
						}
					
						
						//"<=2"  and new approach to get and "3" as well.
						for(int i=1;i<=9;i++)		{
							
							
							
							if (i==1)					{
							//   "<=2"
							Thread.sleep(700);
							String text=	driver.findElement(By.xpath("(//tr[@class='ng-scope'])[4]//td["+i+"]")).getText();
							System.out.println(text);
							test19.info(text);
							Thread.sleep(700);
						
							//   "3"
							Thread.sleep(700);
							String text1=	driver.findElement(By.xpath("(//tr[@class='ng-scope'])[5]//td["+i+"]")).getText();
							System.out.println(text1);
							test19.info(text);
							Thread.sleep(700);
														}
							
							else						{// to print individual count and sph
							//   "<=2"
								Thread.sleep(700);
								String count=	driver.findElement(By.xpath("((//tr[@class='ng-scope'])[4]//td["+i+"]//span)[2]")).getText();
								Thread.sleep(250);
								String sph=		driver.findElement(By.xpath("((//tr[@class='ng-scope'])[4]//td["+i+"]//span)[3]")).getText();
								System.out.println("the count is: "+count);
								test19.info("the count is: "+count);
								System.out.println("the sph is: "+sph);
								test19.info("the sph is: "+sph);
								Thread.sleep(700);
							
								//   "3"
								Thread.sleep(700);
								String count1=	driver.findElement(By.xpath("((//tr[@class='ng-scope'])[5]//td["+i+"]//span)[2]")).getText();
								Thread.sleep(250);
								String sph1=	driver.findElement(By.xpath("((//tr[@class='ng-scope'])[5]//td["+i+"]//span)[3]")).getText();
								System.out.println("the count is: "+count1);
								test19.info("the count is: "+count1);
								System.out.println("the sph is: "+sph1);
								test19.info("the count is: "+sph1);
								Thread.sleep(700);	
														}
							
							
						
						}
						
						//"4"  
						for(int i=1;i<=9;i++)		{
							//   "<=2"
							Thread.sleep(700);
							String text=	driver.findElement(By.xpath("(//tr[@class='ng-scope'])[6]//td["+i+"]")).getText();
							System.out.println(text);
							test19.info(text);
							Thread.sleep(700);
						}
						//"5"  
						for(int i=1;i<=9;i++)		{
							//   "<=2"
							Thread.sleep(700);
							String text=	driver.findElement(By.xpath("(//tr[@class='ng-scope'])[7]//td["+i+"]")).getText();
							System.out.println(text);
							test19.info(text);
							Thread.sleep(700);
						}   
						//"6"  
						for(int i=1;i<=9;i++)		{
							//   "<=2"
							Thread.sleep(700);
							String text=	driver.findElement(By.xpath("(//tr[@class='ng-scope'])[8]//td["+i+"]")).getText();
							System.out.println(text);
							test19.info(text);
							Thread.sleep(700);
						}   
						//"7"  
						for(int i=1;i<=9;i++)		{
							//   "<=2"
							Thread.sleep(700);
							String text=	driver.findElement(By.xpath("(//tr[@class='ng-scope'])[9]//td["+i+"]")).getText();
							System.out.println(text);
							test19.info(text);
							Thread.sleep(700);
						}   
						//"7+"  
						for(int i=1;i<=9;i++)		{
							//   "<=2"
							Thread.sleep(700);
							String text=	driver.findElement(By.xpath("(//tr[@class='ng-scope'])[10]//td["+i+"]")).getText();
							System.out.println(text);
							test19.info(text);
							Thread.sleep(700);
						}
		
						extent.flush();
						
					/*
					 proof ->
					 
					 	
Party Size
Mon
Tue
Wed
Thu
Fri
Sat
Sun
Total
<=2
3
the count is: 29
the sph is: 101
the count is: 12
the sph is: 109
the count is: 29
the sph is: 151
the count is: 3
the sph is: 115
the count is: 52
the sph is: 120
the count is: 8
the sph is: 122
the count is: 52
the sph is: 114
the count is: 10
the sph is: 131
the count is: 54
the sph is: 126
the count is: 9
the sph is: 120
the count is: 51
the sph is: 118
the count is: 6
the sph is: 93
the count is: 0
the sph is: 0
the count is: 0
the sph is: 0
the count is: 267
the sph is: 104
the count is: 48
the sph is: 99
4
6
125
3
153
9
156
5
119
9
113
8
134
0
0
40
114
5
1
123
1
27
2
112
2
74
3
102
1
161
0
0
10
85
6
1
98
2
262
3
164
2
167
1
50
5
137
0
0
14
125
7
1
168
2
235
2
192
1
192
1
171
1
158
0
0
8
159
7+
1
209
1
0
2
263
3
280
3
189
2
301
0
0
12
177
					 */
//************************************************************>>>>>>>>>>>>>>>>>>.						
						
						
						
						
						
//		<<<<<<<<<<<<<****************************************************.
						
									
	
						//           RESERVATIUON BY Timeslot      
																		//(100% Working correctly fetching all details)

//		because					WebElement adiii=driver.findElement(By.xpath("(//*[name()='g'][@class=\"apexcharts-inner apexcharts-graphical\"])[16]"));
//		indexing change				Thread.sleep(1000);
//		as per data for now,	 actions.moveToElement(adiii).click().build().perform();
							Thread.sleep(1000);   					
				

			System.out.println("********* RESERVATIUON BY Timeslot  *********");
			test20.pass("********* RESERVATIUON BY Timeslot  *********");
   
							
							
							
				System.out.println("the Timeslot for monday is : ");		
				test20.pass("the Timeslot for monday is : ");
					List<WebElement> mon=driver.findElements(By.xpath("//*[name()='g'][@class=\"apexcharts-series apexcharts-heatmap-series\"][@seriesName=\"Mon\"]//*[name()='g']"));	
				for(WebElement monvalue:mon) {
					Thread.sleep(550);
					System.out.println(monvalue.getText());
				}		

				
				System.out.println("the Timeslot for Tuesday is : ");				
				test20.pass("the Timeslot for Tuesday is : ");
				List<WebElement> Tue=driver.findElements(By.xpath("//*[name()='g'][@class=\"apexcharts-series apexcharts-heatmap-series\"][@seriesName=\"Tue\"]//*[name()='g']"));	
				for(WebElement monvalue:Tue) {
					Thread.sleep(550);
					System.out.println(monvalue.getText());
					test20.info(monvalue.getText());
				}		
					
				
				System.out.println("the Timeslot for Wednesday is : ");		
				test20.pass("the Timeslot for Wednesday is : ");
				List<WebElement> Wed=driver.findElements(By.xpath("//*[name()='g'][@class=\"apexcharts-series apexcharts-heatmap-series\"][@seriesName=\"Wed\"]//*[name()='g']"));	
				for(WebElement monvalue:Wed) {
					Thread.sleep(550);
					System.out.println(monvalue.getText());
					test20.info(monvalue.getText());
				}		
					
				
				System.out.println("the Timeslot for Thursday is : ");		
				test20.pass("the Timeslot for Thursday is : ");
				List<WebElement> Thu=driver.findElements(By.xpath("//*[name()='g'][@class=\"apexcharts-series apexcharts-heatmap-series\"][@seriesName=\"Thu\"]//*[name()='g']"));	
				for(WebElement monvalue:Thu) {
					Thread.sleep(550);
					System.out.println(monvalue.getText());
					test20.info(monvalue.getText());
				}		
				
				
				System.out.println("the Timeslot for Friday is : ");		
				test20.pass("the Timeslot for Friday is : ");
				List<WebElement> Fri=driver.findElements(By.xpath("//*[name()='g'][@class=\"apexcharts-series apexcharts-heatmap-series\"][@seriesName=\"Fri\"]//*[name()='g']"));	
				for(WebElement monvalue:Fri) {
					Thread.sleep(550);
					System.out.println(monvalue.getText());
					test20.info(monvalue.getText());
				}		
				
				
				System.out.println("the Timeslot for Saturday is : ");		
				test20.pass("the Timeslot for Saturday is : ");
				List<WebElement> Sat=driver.findElements(By.xpath("//*[name()='g'][@class=\"apexcharts-series apexcharts-heatmap-series\"][@seriesName=\"Sat\"]//*[name()='g']"));	
				for(WebElement monvalue:Sat) {
					Thread.sleep(550);
					System.out.println(monvalue.getText());
					test20.info(monvalue.getText());
				}		
				
				
				System.out.println("the Timeslot for Sunday is : ");		
				test20.pass("the Timeslot for Sunday is : ");
				List<WebElement> Sun=driver.findElements(By.xpath("//*[name()='g'][@class=\"apexcharts-series apexcharts-heatmap-series\"][@seriesName=\"Sun\"]//*[name()='g']"));	
				for(WebElement monvalue:Sun) {
					Thread.sleep(550);
					System.out.println(monvalue.getText());
					test20.info(monvalue.getText());
				}	
				extent.flush();
						
		/*
		 PROOF for saturday->>
0
0
0
0
0
0
0
0
30
52
0
0
0
0
47
31
22
29
0
0
0
0
0				
		 */
						
						
	}
	

}
