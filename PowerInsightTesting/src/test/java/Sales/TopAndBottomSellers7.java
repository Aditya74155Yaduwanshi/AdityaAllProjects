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

public class TopAndBottomSellers7 extends UtilityComponentCOVERS{

	public TopAndBottomSellers7(WebDriver driver) {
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
	driver.get("https://testing.wenodo.com");//https://testing.wenodo.com  //https://testing.wenodo.com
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
	dr.performClickOnWebelement("//li[@class=\"has-sub ng-scope\"]//a[normalize-space()='Sales']");
	Thread.sleep(3000);
	dr.performClickOnWebelement("(//li[contains(@ng-click,'PAGE_MENU_CLICK_Fn(LINE_MENU,HEADER_MENU)')])[7]//a[normalize-space()='Top & Bottom Sellers']");
	Thread.sleep(3000);	
	Thread.sleep(1200);
	Thread.sleep(1200);
		
	
	//date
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
				String year="2024";
				dr.waitForElementToAppear(1000);
				dr.performClickOnWebelement("//td[@colspan=\"7\"]//span[normalize-space()='"+year+"']");
				String month="Aug";
				dr.waitForElementToAppear(1000);
				dr.performClickOnWebelement("//td[@colspan=\"7\"]//span[normalize-space()='"+month+"']");
				dr.waitForElementToAppear(1000);
				String datee ="28";
				// driver.findElement(By.xpath("//input[@id='username'] | //input[@id='email']"));  
				//input[@id='username' or @id='email']        example of OR in xpath

				dr.performClickOnWebelement("//td[@class='day'][normalize-space()='"+datee+"'] | //td[@class='today day'][normalize-space()='"+datee+"']");
				// but for today date its class='today date'
				//     //td[@class='cw'][normalize-space()='9']  for a week in selected month and year.
				dr.waitForElementToAppear(1500);
				actions.sendKeys(Keys.ENTER).perform();
				dr.waitForElementToAppear(3000);
		
	
				
				
				
				
			
//******************************* Show more  BUTTON ONE NOT DONE PURPOSELY***************				
	// now these problem is resolve by using try-catch......{{for 35sec got it,i know this one as well}}
		
				
				
				
				
				
				
				
				// col-xxl-4 col-md-4 col-xl-4 box-col-4 ng-scope*********  to find total table.
				
				// table-header-fixed*********  to find table header individual       
				
				// table header rows*********  (//thead[@class='table-header-fixed'])[1]//th	
				
				// table content rows*********  (//tbody)[1]//tr
				
				// table content rows  column data*********    (//tbody)[1]//tr[4]//td
				
				// depends upon the client the no of tables increase or decrease. 
			
	
				
				
				
				
				
				
				
				
				int size=driver.findElements(By.xpath("(//div[@class='col-xxl-4 col-md-4 col-xl-4 box-col-4 ng-scope'])")).size();
				System.out.println( "the total no. of tables are : " +size);
			
				
				  String table1=driver.findElement(By.xpath("(//div[@class=\"header-top\"])[2]")).getText();
				  System.out.println("         "+table1);
				   System.out.println("********		Table 1    **************");
				
				
				//   f*** CompsAndVoids6...
				
				   WebElement element1 = driver.findElement(By.xpath("(//div[@class='col-xxl-4 col-md-4 col-xl-4 box-col-4 ng-scope'])[1]"));
				   Thread.sleep(1000);
				   actions.moveToElement(element1).click().build().perform();
				   Thread.sleep(1000);
					
				   
				   
				   
				   try {
						
						for(int i=1;i<35;i++) {
							Thread.sleep(1000);
							dr.performClickOnWebelement("(//div[@class='col-xxl-4 col-md-4 col-xl-4 box-col-4 ng-scope'])[1]//*[text()='Show More']");
							//System.out.println(i);
						}
						
						
					} catch (Exception e) {
						e.printStackTrace();
						System.out.println(e.getMessage());
					}
				   
				   
				   
				   
				   
				   
				   int size1=driver.findElements(By.xpath("(//thead[@class=\"table-header-fixed\"])[1]//th")).size();
					  Thread.sleep(350);
				   for(int i=1;i<=size1;i++) {
					   
					   String heading=driver.findElement(By.xpath("(//thead[@class=\"table-header-fixed\"])[1]//th["+i+"]")).getText();
					   System.out.print(heading+"	");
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
						   System.out.print(heading2+"	");
					   Thread.sleep(350);

					  }
					  System.out.println();
					  
				   }System.out.println();
				   String total1=driver.findElement(By.xpath("(//tfoot[@class=\"t-footer\"])[1]")).getText();
				   System.out.println("********       "+total1);   
		
				   
				   
			   
				System.out.println();
				System.out.println();
			    Thread.sleep(1000);
			    String table2=driver.findElement(By.xpath("(//div[@class=\"header-top\"])[3]")).getText();
				  System.out.println("         "+table2);
				  System.out.println("********		Table 2    **************");
				
				
				//   f*** CompsAndVoids6...
				
				   WebElement element2 = driver.findElement(By.xpath("(//div[@class='col-xxl-4 col-md-4 col-xl-4 box-col-4 ng-scope'])[2]"));
				   Thread.sleep(1000);
				   actions.moveToElement(element2).click().build().perform();
				   Thread.sleep(1000);
					
				   
				   
				   
				   try {
						
						for(int i=1;i<35;i++) {
							Thread.sleep(1000);
							dr.performClickOnWebelement("(//div[@class='col-xxl-4 col-md-4 col-xl-4 box-col-4 ng-scope'])[2]//*[text()='Show More']");
							//System.out.println(i);
						}
						
						
					} catch (Exception e) {
						e.printStackTrace();
						System.out.println(e.getMessage());
					}
				   
				   
				   
				   
				   
				   
				   
				   
				   int size2=driver.findElements(By.xpath("(//thead[@class=\"table-header-fixed\"])[2]//th")).size();
					  Thread.sleep(350);
				   for(int i=1;i<=size2;i++) {
					   
					   String heading=driver.findElement(By.xpath("(//thead[@class=\"table-header-fixed\"])[2]//th["+i+"]")).getText();
					   System.out.print(heading+"	");
					   Thread.sleep(500);
	
				   }System.out.println();
				   
			   
				   int size2dot1=driver.findElements(By.xpath("(//tbody)[2]//tr")).size();
				 // System.out.println(size9);
				   Thread.sleep(350);
				   for(int i=1;i<=size2dot1;i++) {
					   
				  
				   Thread.sleep(500);
				
				   int size2dot2=driver.findElements(By.xpath("(//tbody)[2]//tr["+i+"]//td")).size();
					//  System.out.println(size10);
					  for(int j=1;j<=size2dot2;j++) {
					  
						  String heading2=driver.findElement(By.xpath("(//tbody)[2]//tr["+i+"]//td["+j+"]")).getText();
						   System.out.print(heading2+"	");
					   Thread.sleep(350);

					  }
					  System.out.println();
					  
			   }System.out.println();
			   String total2=driver.findElement(By.xpath("(//tfoot[@class=\"t-footer\"])[2]")).getText();
			   System.out.println("********       "+total2);	   
				

			   
			   
		
				System.out.println();
				System.out.println();
			    Thread.sleep(1000);
			    String table3=driver.findElement(By.xpath("(//div[@class=\"header-top\"])[4]")).getText();
				  System.out.println("         "+table3);
				  System.out.println("********		Table 3    **************");
				
				
				//   f*** CompsAndVoids6...
				
				   WebElement element3 = driver.findElement(By.xpath("(//div[@class='col-xxl-4 col-md-4 col-xl-4 box-col-4 ng-scope'])[3]"));
				   Thread.sleep(1000);
				   actions.moveToElement(element3).click().build().perform();
				   Thread.sleep(1000);
					
				   
				   
				   
				   
				   
				   try {
						
						for(int i=1;i<35;i++) {
							Thread.sleep(1000);
							dr.performClickOnWebelement("(//div[@class='col-xxl-4 col-md-4 col-xl-4 box-col-4 ng-scope'])[3]//*[text()='Show More']");
							//System.out.println(i);
						}
						
						
					} catch (Exception e) {
						e.printStackTrace();
						System.out.println(e.getMessage());
					}
				   
				   
				   
				   
				   
				   
				   
				   
				   
				   int size3=driver.findElements(By.xpath("(//thead[@class=\"table-header-fixed\"])[3]//th")).size();
					  Thread.sleep(350);
				   for(int i=1;i<=size3;i++) {
					   
					   String heading=driver.findElement(By.xpath("(//thead[@class=\"table-header-fixed\"])[3]//th["+i+"]")).getText();
					   System.out.print(heading+"	");
					   Thread.sleep(500);

				   }System.out.println();
				   
				   
				   int size3dot1=driver.findElements(By.xpath("(//tbody)[3]//tr")).size();
				 // System.out.println(size9);
				   Thread.sleep(350);
				   for(int i=1;i<=size3dot1;i++) {
					   
					  
					   Thread.sleep(500);
					
					   int size3dot2=driver.findElements(By.xpath("(//tbody)[3]//tr["+i+"]//td")).size();
						//  System.out.println(size10);
						  for(int j=1;j<=size3dot2;j++) {
						  
							  String heading2=driver.findElement(By.xpath("(//tbody)[3]//tr["+i+"]//td["+j+"]")).getText();
							   System.out.print(heading2+"	");
						   Thread.sleep(350);

						  }
						  System.out.println();
						  
				   }System.out.println();
				   String total3=driver.findElement(By.xpath("(//tfoot[@class=\"t-footer\"])[3]")).getText();
				   System.out.println("********       "+total3);			   
			   
			   
			   
					
					
					
					System.out.println();
					System.out.println();
				    Thread.sleep(1000);
				    String table4=driver.findElement(By.xpath("(//div[@class=\"header-top\"])[5]")).getText();
					  System.out.println("         "+table4);
					  System.out.println("********		Table 4    **************");
					
					
					//   f*** CompsAndVoids6...
					
					   WebElement element4 = driver.findElement(By.xpath("(//div[@class='col-xxl-4 col-md-4 col-xl-4 box-col-4 ng-scope'])[4]"));
					   Thread.sleep(1000);
					   actions.moveToElement(element4).click().build().perform();
					   Thread.sleep(1000);
						
					   
					   int size4=driver.findElements(By.xpath("(//thead[@class=\"table-header-fixed\"])[4]//th")).size();
						  Thread.sleep(350);
					   for(int i=1;i<=size4;i++) {
						   
						   String heading=driver.findElement(By.xpath("(//thead[@class=\"table-header-fixed\"])[4]//th["+i+"]")).getText();
						   System.out.print(heading+"	");
						   Thread.sleep(500);

					   }System.out.println();
					   
					   
					   int size4dot1=driver.findElements(By.xpath("(//tbody)[4]//tr")).size();
					 // System.out.println(size9);
					   Thread.sleep(350);
					   for(int i=1;i<=size4dot1;i++) {
						   
						  
						   Thread.sleep(500);
						
						   int size4dot2=driver.findElements(By.xpath("(//tbody)[4]//tr["+i+"]//td")).size();
							//  System.out.println(size10);
							  for(int j=1;j<=size4dot2;j++) {
							  
								  String heading2=driver.findElement(By.xpath("(//tbody)[4]//tr["+i+"]//td["+j+"]")).getText();
								   System.out.print(heading2+"	");
							   Thread.sleep(350);

							  }
							  System.out.println();
							  
					   }System.out.println();
					   String total4=driver.findElement(By.xpath("(//tfoot[@class=\"t-footer\"])[4]")).getText();
					   System.out.println("********       "+total4);		   
				   
				   
				      
		
						
						
						
						System.out.println();
						System.out.println();
					    Thread.sleep(1000);
					    String table5=driver.findElement(By.xpath("(//div[@class=\"header-top\"])[6]")).getText();
						  System.out.println("         "+table5);
						  System.out.println("********		Table 5    **************");
						
						
						//   f*** CompsAndVoids6...
						
						   WebElement element5 = driver.findElement(By.xpath("(//div[@class='col-xxl-4 col-md-4 col-xl-4 box-col-4 ng-scope'])[5]"));
						   Thread.sleep(1000);
						   actions.moveToElement(element5).click().build().perform();
						   Thread.sleep(1000);
							
						   
						   int size5=driver.findElements(By.xpath("(//thead[@class=\"table-header-fixed\"])[5]//th")).size();
							  Thread.sleep(350);
						   for(int i=1;i<=size5;i++) {
							   
							   String heading=driver.findElement(By.xpath("(//thead[@class=\"table-header-fixed\"])[5]//th["+i+"]")).getText();
							   System.out.print(heading+"	");
							   Thread.sleep(500);

						   }System.out.println();
						   
						   
						   int size5dot1=driver.findElements(By.xpath("(//tbody)[5]//tr")).size();
						 // System.out.println(size9);
						   Thread.sleep(350);
						   for(int i=1;i<=size5dot1;i++) {
							   
							  
							   Thread.sleep(500);
							
							   int size5dot2=driver.findElements(By.xpath("(//tbody)[5]//tr["+i+"]//td")).size();
								//  System.out.println(size10);
								  for(int j=1;j<=size5dot2;j++) {
								  
									  String heading2=driver.findElement(By.xpath("(//tbody)[5]//tr["+i+"]//td["+j+"]")).getText();
									   System.out.print(heading2+"	");
								   Thread.sleep(350);

								  }
								  System.out.println();
								  
						   }System.out.println();
						   String total5=driver.findElement(By.xpath("(//tfoot[@class=\"t-footer\"])[5]")).getText();
						   System.out.println("********       "+total5);	   
					   
					   
					   				   
							
								
				
				System.out.println();
				System.out.println();
			    Thread.sleep(1000);
			    String table6=driver.findElement(By.xpath("(//div[@class=\"header-top\"])[7]")).getText();
				  System.out.println("         "+table6);
				  System.out.println("********		Table 6    **************");
				
				
				//   f*** CompsAndVoids6...
				
				   WebElement element6 = driver.findElement(By.xpath("(//div[@class='col-xxl-4 col-md-4 col-xl-4 box-col-4 ng-scope'])[6]"));
				   Thread.sleep(1000);
				   actions.moveToElement(element6).click().build().perform();
				   Thread.sleep(1000);
					
				   
				   int size6=driver.findElements(By.xpath("(//thead[@class=\"table-header-fixed\"])[6]//th")).size();
					  Thread.sleep(350);
				   for(int i=1;i<=size6;i++) {
					   
					   String heading=driver.findElement(By.xpath("(//thead[@class=\"table-header-fixed\"])[6]//th["+i+"]")).getText();
					   System.out.print(heading+"	");
					   Thread.sleep(500);

				   }System.out.println();
				   
				   
				   int size6dot1=driver.findElements(By.xpath("(//tbody)[6]//tr")).size();
				 // System.out.println(size9);
				   Thread.sleep(350);
				   for(int i=1;i<=size6dot1;i++) {
					   
					  
					   Thread.sleep(500);
					
					   int size6dot2=driver.findElements(By.xpath("(//tbody)[6]//tr["+i+"]//td")).size();
						//  System.out.println(size10);
						  for(int j=1;j<=size6dot2;j++) {
						  
							  String heading2=driver.findElement(By.xpath("(//tbody)[6]//tr["+i+"]//td["+j+"]")).getText();
							   System.out.print(heading2+"	");
						   Thread.sleep(350);

						  }
						  System.out.println();
						  
				   }System.out.println();
				   String total6=driver.findElement(By.xpath("(//tfoot[@class=\"t-footer\"])[6]")).getText();
				   System.out.println("********       "+total6);			   
			   
			   
			   						   
					
					
					
					System.out.println();
					System.out.println();
				    Thread.sleep(1000);
				    String table7=driver.findElement(By.xpath("(//div[@class=\"header-top\"])[9]")).getText();
					  System.out.println("         "+table7);
					  System.out.println("********		Table 7   **************");
					
					
					//   f*** CompsAndVoids6...
					
					   WebElement element7 = driver.findElement(By.xpath("(//div[@class='col-xxl-4 col-md-4 col-xl-4 box-col-4 ng-scope'])[7]"));
					   Thread.sleep(1000);
					   actions.moveToElement(element7).click().build().perform();
					   Thread.sleep(1000);
						
					   
					   int size7=driver.findElements(By.xpath("(//thead[@class=\"table-header-fixed\"])[7]//th")).size();
						  Thread.sleep(350);
					   for(int i=1;i<=size7;i++) {
						   
						   String heading=driver.findElement(By.xpath("(//thead[@class=\"table-header-fixed\"])[7]//th["+i+"]")).getText();
						   System.out.print(heading+"	");
						   Thread.sleep(500);

					   }System.out.println();
					   
					   
					   int size7dot1=driver.findElements(By.xpath("(//tbody)[7]//tr")).size();
					 // System.out.println(size9);
					   Thread.sleep(350);
					   for(int i=1;i<=size7dot1;i++) {
						   
						  
						   Thread.sleep(500);
						
						   int size7dot2=driver.findElements(By.xpath("(//tbody)[7]//tr["+i+"]//td")).size();
							//  System.out.println(size10);
							  for(int j=1;j<=size7dot2;j++) {
							  
								  String heading2=driver.findElement(By.xpath("(//tbody)[7]//tr["+i+"]//td["+j+"]")).getText();
								   System.out.print(heading2+"	");
							   Thread.sleep(350);

							  }
							  System.out.println();
							  
					   }System.out.println();
					   String total7=driver.findElement(By.xpath("(//tfoot[@class=\"t-footer\"])[7]")).getText();
					   System.out.println("********       "+total7);		   
				   
				   
					   				   
		   
		   
		   
							
					
					
					System.out.println();
					System.out.println();
				    Thread.sleep(1000);
				    String table8=driver.findElement(By.xpath("(//div[@class=\"header-top\"])[10]")).getText();
					  System.out.println("         "+table8);
					  System.out.println("********		Table 8    **************");
					
					
					//   f*** CompsAndVoids6...
					
					   WebElement element8 = driver.findElement(By.xpath("(//div[@class='col-xxl-4 col-md-4 col-xl-4 box-col-4 ng-scope'])[8]"));
					   Thread.sleep(1000);
					   actions.moveToElement(element8).click().build().perform();
					   Thread.sleep(1000);
						
					   
					   int size8=driver.findElements(By.xpath("(//thead[@class=\"table-header-fixed\"])[8]//th")).size();
						  Thread.sleep(350);
					   for(int i=1;i<=size8;i++) {
						   
						   String heading=driver.findElement(By.xpath("(//thead[@class=\"table-header-fixed\"])[8]//th["+i+"]")).getText();
						   System.out.print(heading+"	");
						   Thread.sleep(500);

					   }System.out.println();
					   
					   
					   int size8dot1=driver.findElements(By.xpath("(//tbody)[8]//tr")).size();
					 // System.out.println(size9);
					   Thread.sleep(350);
					   for(int i=1;i<=size8dot1;i++) {
						   
						  
						   Thread.sleep(500);
						
						   int size8dot2=driver.findElements(By.xpath("(//tbody)[8]//tr["+i+"]//td")).size();
							//  System.out.println(size10);
							  for(int j=1;j<=size8dot2;j++) {
							  
								  String heading2=driver.findElement(By.xpath("(//tbody)[8]//tr["+i+"]//td["+j+"]")).getText();
								   System.out.print(heading2+"	");
							   Thread.sleep(350);

							  }
							  System.out.println();
							  
					   }System.out.println();
					   String total8=driver.findElement(By.xpath("(//tfoot[@class=\"t-footer\"])[8]")).getText();
					   System.out.println("********       "+total8);				   
				   
				   
				   	   
						
								
								
						System.out.println();
						System.out.println();
					    Thread.sleep(1000);
					    String table9=driver.findElement(By.xpath("(//div[@class=\"header-top\"])[11]")).getText();
						  System.out.println("         "+table9);
						  System.out.println("********		Table 9    **************");
						
						
						//   f*** CompsAndVoids6...
						
						   WebElement element9 = driver.findElement(By.xpath("(//div[@class='col-xxl-4 col-md-4 col-xl-4 box-col-4 ng-scope'])[9]"));
						   Thread.sleep(1000);
						   actions.moveToElement(element9).click().build().perform();
						   Thread.sleep(1000);
							
						   
						   int size9=driver.findElements(By.xpath("(//thead[@class=\"table-header-fixed\"])[9]//th")).size();
							  Thread.sleep(350);
						   for(int i=1;i<=size9;i++) {
							   
							   String heading=driver.findElement(By.xpath("(//thead[@class=\"table-header-fixed\"])[9]//th["+i+"]")).getText();
							   System.out.print(heading+"	");
							   Thread.sleep(500);

						   }System.out.println();
						   
						   
						   int size9dot1=driver.findElements(By.xpath("(//tbody)[9]//tr")).size();
						 // System.out.println(size9);
						   Thread.sleep(350);
						   for(int i=1;i<=size9dot1;i++) {
							   
							  
							   Thread.sleep(500);
							
							   int size9dot2=driver.findElements(By.xpath("(//tbody)[9]//tr["+i+"]//td")).size();
								//  System.out.println(size10);
								  for(int j=1;j<=size9dot2;j++) {
								  
									  String heading2=driver.findElement(By.xpath("(//tbody)[9]//tr["+i+"]//td["+j+"]")).getText();
									   System.out.print(heading2+"	");
								   Thread.sleep(350);

								  }
								  System.out.println();
								  
						   }System.out.println();
						   String total9=driver.findElement(By.xpath("(//tfoot[@class=\"t-footer\"])[9]")).getText();
						   System.out.println("********       "+total9);		   
					   
					   
					     
   
							
							
							
							System.out.println();
							System.out.println();
						    Thread.sleep(1000);
						    String table10=driver.findElement(By.xpath("(//div[@class=\"header-top\"])[12]")).getText();
							  System.out.println("         "+table10);
							  System.out.println("********		Table 10    **************");
							
							
							//   f*** CompsAndVoids6...
							
							   WebElement element10 = driver.findElement(By.xpath("(//div[@class='col-xxl-4 col-md-4 col-xl-4 box-col-4 ng-scope'])[10]"));
							   Thread.sleep(1000);
							   actions.moveToElement(element10).click().build().perform();
							   Thread.sleep(1000);
								
							   
							   int size10=driver.findElements(By.xpath("(//thead[@class=\"table-header-fixed\"])[10]//th")).size();
								  Thread.sleep(350);
							   for(int i=1;i<=size10;i++) {
								   
								   String heading=driver.findElement(By.xpath("(//thead[@class=\"table-header-fixed\"])[10]//th["+i+"]")).getText();
								   System.out.print(heading+"	");
								   Thread.sleep(500);

							   }System.out.println();
							   
							   
							   int size10dot1=driver.findElements(By.xpath("(//tbody)[10]//tr")).size();
							 // System.out.println(size9);
							   Thread.sleep(350);
							   for(int i=1;i<=size10dot1;i++) {
								   
								  
								   Thread.sleep(500);
								
								   int size10dot2=driver.findElements(By.xpath("(//tbody)[10]//tr["+i+"]//td")).size();
									//  System.out.println(size10);
									  for(int j=1;j<=size10dot2;j++) {
									  
										  String heading2=driver.findElement(By.xpath("(//tbody)[10]//tr["+i+"]//td["+j+"]")).getText();
										   System.out.print(heading2+"	");
									   Thread.sleep(350);

									  }
									  System.out.println();
									  
							   }System.out.println();
							   String total10=driver.findElement(By.xpath("(//tfoot[@class=\"t-footer\"])[10]")).getText();
							   System.out.println("********       "+total10);   
						   
						   
						   				   
   
								
								
								
								System.out.println();
								System.out.println();
							    Thread.sleep(1000);
							    String table11=driver.findElement(By.xpath("(//div[@class=\"header-top\"])[13]")).getText();
								  System.out.println("         "+table11);
								  System.out.println("********		Table 11    **************");
								
								
								//   f*** CompsAndVoids6...
								
								   WebElement element11 = driver.findElement(By.xpath("(//div[@class='col-xxl-4 col-md-4 col-xl-4 box-col-4 ng-scope'])[11]"));
								   Thread.sleep(1000);
								   actions.moveToElement(element11).click().build().perform();
								   Thread.sleep(1000);
									
								   
								   int size11=driver.findElements(By.xpath("(//thead[@class=\"table-header-fixed\"])[11]//th")).size();
									  Thread.sleep(350);
								   for(int i=1;i<=size11;i++) {
									   
									   String heading=driver.findElement(By.xpath("(//thead[@class=\"table-header-fixed\"])[11]//th["+i+"]")).getText();
									   System.out.print(heading+"	");
									   Thread.sleep(500);

								   }System.out.println();
								   
								   
								   int size11dot1=driver.findElements(By.xpath("(//tbody)[11]//tr")).size();
								 // System.out.println(size9);
								   Thread.sleep(350);
								   for(int i=1;i<=size11dot1;i++) {
									   
									  
									   Thread.sleep(500);
									
									   int size11dot2=driver.findElements(By.xpath("(//tbody)[11]//tr["+i+"]//td")).size();
										//  System.out.println(size10);
										  for(int j=1;j<=size11dot2;j++) {
										  
											  String heading2=driver.findElement(By.xpath("(//tbody)[11]//tr["+i+"]//td["+j+"]")).getText();
											   System.out.print(heading2+"	");
										   Thread.sleep(350);

										  }
										  System.out.println();
										  
								   }System.out.println();
								   String total11=driver.findElement(By.xpath("(//tfoot[@class=\"t-footer\"])[11]")).getText();
								   System.out.println("********       "+total11);		   
								   
								   
								   					   
	   
   
   
										
										
								
								System.out.println();
								System.out.println();
							    Thread.sleep(1000);
							    String table12=driver.findElement(By.xpath("(//div[@class=\"header-top\"])[14]")).getText();
							  System.out.println("         "+table12);
							  System.out.println("********		Table 12    **************");
							
							
							//   f*** CompsAndVoids6...
							
							   WebElement element12 = driver.findElement(By.xpath("(//div[@class='col-xxl-4 col-md-4 col-xl-4 box-col-4 ng-scope'])[12]"));
							   Thread.sleep(1000);
							   actions.moveToElement(element12).click().build().perform();
							   Thread.sleep(1000);
								
							   
							   int size12=driver.findElements(By.xpath("(//thead[@class=\"table-header-fixed\"])[12]//th")).size();
								  Thread.sleep(350);
							   for(int i=1;i<=size12;i++) {
								   
								   String heading=driver.findElement(By.xpath("(//thead[@class=\"table-header-fixed\"])[12]//th["+i+"]")).getText();
								   System.out.print(heading+"	");
								   Thread.sleep(500);

							   }System.out.println();
							   
							   
							   int size12dot1=driver.findElements(By.xpath("(//tbody)[12]//tr")).size();
							 // System.out.println(size9);
							   Thread.sleep(350);
							   for(int i=1;i<=size12dot1;i++) {
								   
								  
								   Thread.sleep(500);
								
								   int size12dot2=driver.findElements(By.xpath("(//tbody)[12]//tr["+i+"]//td")).size();
									//  System.out.println(size10);
									  for(int j=1;j<=size12dot2;j++) {
									  
										  String heading2=driver.findElement(By.xpath("(//tbody)[12]//tr["+i+"]//td["+j+"]")).getText();
										   System.out.print(heading2+"	");
									   Thread.sleep(350);

									  }
									  System.out.println();
									  
							   }System.out.println();
							   String total12=driver.findElement(By.xpath("(//tfoot[@class=\"t-footer\"])[12]")).getText();
							   System.out.println("********       "+total12);		   
									   
									   
									   				   
   
			/*
			     28Aug2024
			     
			    
(1050, 660)

the total no. of tables are : 12
         Beverage  
********		Table 1    **************
Net Beverage Sales	Amt.	% of Net Sales	Qty.	
Birra Messina	774	9%	117	
The Gold Negroni	693	8%	54	
Still Water	693	8%	421	
House Negroni	688	8%	61	
Sparkling Water	590	7%	369	
Luca Spritz	575	7%	47	
The Luca Martini	573	7%	45	
Panorama	320	4%	25	
Margarita	288	3%	23	
Aperol Spritz	263	3%	21	
Espresso Martini.	263	3%	21	
NO-groni	211	3%	26	
Double Espresso	177	2%	54	
Cranberry Tonka	173	2%	14	
Santal	165	2%	19	
Fresh Mint	138	2%	34	
The Bellini	119	1%	13	
OPEN BEV	118	1%	7	
French 75	100	1%	8	
Camelia	92	1%	11	
Partizan Pale Ale	87	1%	16	
Cappuccino	86	1%	28	
Single Espresso	85	1%	29	
Americano	79	1%	22	
Campari Spritz	75	1%	8	
Garibaldi	75	1%	6	
Bloody Mary.	63	1%	5	
Paloma	63	1%	5	
Flat White	53	1%	17	
Diet Coke	53	1%	21	
GLS Sharp	53	1%	10	
Lucky Saint	50	1%	12	
Old Fashioned	50	1%	5	
Braybrook Helles	47	1%	9	
Latte	46	1%	18	
Sicilian Lemonade	44	1%	15	
The Peaks	40	0%	2	
The Peaks.	40	0%	2	
Double macchiato	40	0%	12	
Botivo & Soda	40	0%	6	
GLS Odd Bird Low Intervention no2	38	0%	11	
English Breakfast	33	0%	8	
Kir Royal	32	0%	2	
Hugo	25	0%	2	
Manhattan	25	0%	2	
Coke	23	0%	10	
Macchiato	22	0%	8	
Vesper	13	0%	2	
Whiskey Sour	13	0%	1	
Orange Juice	10	0%	3	
Tomato Juice	7	0%	2	
Apple Juice	3	0%	1	
Cortado	3	0%	1	
Ginger Ale	3	0%	1	
Ginger Beer	3	0%	1	
Grapefruit Soda	3	0%	1	
Light Tonic	3	0%	1	
Soda	2	0%	1	
Tomato Juice	7	0%	2	
Apple Juice	3	0%	1	
Cortado	3	0%	1	
Ginger Ale	3	0%	1	
Ginger Beer	3	0%	1	
Grapefruit Soda	3	0%	1	
Light Tonic	3	0%	1	
Soda	2	0%	1	
Tomato Juice	7	0%	2	
Apple Juice	3	0%	1	
Cortado	3	0%	1	
Ginger Ale	3	0%	1	
Ginger Beer	3	0%	1	
Grapefruit Soda	3	0%	1	
Light Tonic	3	0%	1	
Soda	2	0%	1	
Tomato Juice	7	0%	2	
Apple Juice	3	0%	1	
Cortado	3	0%	1	
Ginger Ale	3	0%	1	
Ginger Beer	3	0%	1	
Grapefruit Soda	3	0%	1	
Light Tonic	3	0%	1	
Soda	2	0%	1	
Tomato Juice	7	0%	2	
Apple Juice	3	0%	1	
Cortado	3	0%	1	
Ginger Ale	3	0%	1	
Ginger Beer	3	0%	1	
Grapefruit Soda	3	0%	1	
Light Tonic	3	0%	1	
Soda	2	0%	1	
Tomato Juice	7	0%	2	
Apple Juice	3	0%	1	
Cortado	3	0%	1	
Ginger Ale	3	0%	1	
Ginger Beer	3	0%	1	
Grapefruit Soda	3	0%	1	
Light Tonic	3	0%	1	
Soda	2	0%	1	
Tomato Juice	7	0%	2	
Apple Juice	3	0%	1	
Cortado	3	0%	1	
Ginger Ale	3	0%	1	
Ginger Beer	3	0%	1	
Grapefruit Soda	3	0%	1	
Light Tonic	3	0%	1	
Soda	2	0%	1	
Tomato Juice	7	0%	2	
Apple Juice	3	0%	1	
Cortado	3	0%	1	
Ginger Ale	3	0%	1	
Ginger Beer	3	0%	1	
Grapefruit Soda	3	0%	1	
Light Tonic	3	0%	1	
Soda	2	0%	1	

********       Total 8,433


         Fine Wine  
********		Table 2    **************
Net Fine Wine Sales	Amt.	% of Net Sales	Qty.	
4364 Sassicaia 00	658	29%	1	
4257 Barolo Ris. Vigna Rocchette Accomasso 11	458	20%	1	
4047 Guado al Tasso 15	300	13%	1	
4464 Cepparello 2014	250	11%	1	
4221 VRionda Massolino 15	242	11%	1	
4181 Cepparello 2017	200	9%	1	
2110 Ribolla Gravner 15	183	8%	1	

********       Total 2,292


         Food  
********		Table 3    **************
Net Food Sales	Amt.	% of Net Sales	Qty.	
Ferragosto Chef Menu	13,558	19%	161	
PDR 120	7,800	11%	78	
Terrace package food	4,500	6%	3	
Chef menu 110	4,125	6%	49	
Rigatoni with Pork Ragu	3,616	5%	164	
Lamb	3,220	5%	85	
Lobster Taglierini	3,181	4%	87	
Ravioli Truffle	2,686	4%	73	
Scottish Halibut	2,453	3%	68	
Burrata	2,360	3%	121	
Roast Orkney Scallops	2,347	3%	89	
Bar Express	1,993	3%	69	
PDR 95	1,900	3%	24	
Monkfish Crudo	1,633	2%	73	
Pistachio Tortelli	1,467	2%	63	
Hereford Beef Ribeye	1,387	2%	26	
Parmesan Fries	1,260	2%	190	
Tagliatelle	1,192	2%	58	
Tiramisu	980	1%	89	
Courgette Tart	855	1%	27	
Sirloin	827	1%	21	
Agnolotti Lobster	760	1%	26	
XL Scallops	750	1%	25	
Chef's Menu 95	712	1%	9	
Vitello Tonnato	672	1%	31	
Lemon Tart	650	1%	55	
Manzo	585	1%	53	
Hereford Beef Fillet	480	1%	13	
Salumi	460	1%	23	
Chocolate Delice	408	1%	36	
Cassata.	373	1%	35	
Seasonal Leaves	345	0%	47	
OLD chef menu	283	0%	4	
Friggitelli Peppers	260	0%	28	
Luca Affogato	230	0%	28	
Marinated Olives and Capers	203	0%	63	
Open Food.	149	0%	6	
Cucumber Salad	120	0%	12	
Plus One Scallop	105	0%	9	
Cheese Plate	82	0%	7	
VEGAN Rigatoni	80	0%	4	
GF Rigatoni	60	0%	3	
VG Peach salad	60	0%	4	
Chocolate Truffle	53	0%	12	
GF Strozzapreti red pepper	43	0%	2	
Kids pasta	42	0%	4	
Truffle Taglierini	38	0%	1	
Vegan Artichoke	35	0%	3	
Coffee Cake	30	0%	5	
GF Strozzapreti tomato	30	0%	1	
Bread	30	0%	10	
Ice cream & Sorbets	20	0%	6	
VEGAN Mezzi Paccheri	20	0%	1	
BAR Salumi	13	0%	2	
Bread	30	0%	10	
Ice cream & Sorbets	20	0%	6	
VEGAN Mezzi Paccheri	20	0%	1	
BAR Salumi	13	0%	2	
Bread	30	0%	10	
Ice cream & Sorbets	20	0%	6	
VEGAN Mezzi Paccheri	20	0%	1	
BAR Salumi	13	0%	2	
Bread	30	0%	10	
Ice cream & Sorbets	20	0%	6	
VEGAN Mezzi Paccheri	20	0%	1	
BAR Salumi	13	0%	2	
Bread	30	0%	10	
Ice cream & Sorbets	20	0%	6	
VEGAN Mezzi Paccheri	20	0%	1	
BAR Salumi	13	0%	2	
Bread	30	0%	10	
Ice cream & Sorbets	20	0%	6	
VEGAN Mezzi Paccheri	20	0%	1	
BAR Salumi	13	0%	2	
Bread	30	0%	10	
Ice cream & Sorbets	20	0%	6	
VEGAN Mezzi Paccheri	20	0%	1	
BAR Salumi	13	0%	2	
Bread	30	0%	10	
Ice cream & Sorbets	20	0%	6	
VEGAN Mezzi Paccheri	20	0%	1	
BAR Salumi	13	0%	2	

********       Total 71,524


         Others  
********		Table 4    **************
Net Others Sales	Amt.	% of Net Sales	Qty.	
Luca Olive Oil.	32	100%	1	

********       Total 32


         Spirits  
********		Table 5    **************
Net Spirits Sales	Amt.	% of Net Sales	Qty.	
Lucacello	206	17%	37	
East Ldn Liq Gin	160	13%	16	
50ml Castarede 1984	83	7%	4	
East Ldn Liq Vodka	83	7%	7	
Tanqueray 10	67	5%	6	
Monkey 47	59	5%	4	
50ml Poli di Settembre	50	4%	4	
Black Cow	50	4%	4	
50ml Stravecchia San Leonardo	45	4%	3	
East Ldn Liq Rye	44	4%	3	

********       Total 1,227 Show More


         Wine  
********		Table 6    **************
Net Wine Sales	Amt.	% of Net Sales	Qty.	
WINE PACKAGE	4,875	15%	5	
WINE PAIRING	2,563	8%	43	
GLS Pierre Gerbais	1,140	4%	84	
1009 Laurent-Perrier Rose	650	2%	4	
4085 Primitivo Riserva Elegia	600	2%	9	
2174 Gavi Riserva	600	2%	8	
1030 Ruinart Bdb	550	2%	3	
4036 Brunello La Palazzetta	542	2%	7	
2184 Chardonnay Fletcher	525	2%	6	
4458 Rosso Montalcino Vigna Palazzetto Magnum	500	2%	3	

********       Total 32,352 Show More


         Beverage  
********		Table 7   **************
Net Sales	Amt.	% of Net Sales	Quantity	
Soda	2	0%	1	
Ginger Ale	3	0%	1	
Ginger Beer	3	0%	1	
Grapefruit Soda	3	0%	1	
Light Tonic	3	0%	1	
Cortado	3	0%	1	
Apple Juice	3	0%	1	
Tomato Juice	7	0%	2	
Orange Juice	10	0%	3	
Vesper	13	0%	2	

********       Total 8,433 Show More


         Fine Wine  
********		Table 8    **************
Net Sales	Amt.	% of Net Sales	Quantity	
2110 Ribolla Gravner 15	183	8%	1	
4181 Cepparello 2017	200	9%	1	
4221 VRionda Massolino 15	242	11%	1	
4464 Cepparello 2014	250	11%	1	
4047 Guado al Tasso 15	300	13%	1	
4257 Barolo Ris. Vigna Rocchette Accomasso 11	458	20%	1	
4364 Sassicaia 00	658	29%	1	

********       Total 2,292


         Food  
********		Table 9    **************
Net Sales	Amt.	% of Net Sales	Quantity	
BAR Salumi	13	0%	2	
VEGAN Mezzi Paccheri	20	0%	1	
Ice cream & Sorbets	20	0%	6	
Bread	30	0%	10	
Coffee Cake	30	0%	5	
GF Strozzapreti tomato	30	0%	1	
Vegan Artichoke	35	0%	3	
Truffle Taglierini	38	0%	1	
Kids pasta	42	0%	4	
GF Strozzapreti red pepper	43	0%	2	

********       Total 71,524 Show More


         Others  
********		Table 10    **************
Net Sales	Amt.	% of Net Sales	Quantity	
Luca Olive Oil.	32	100%	1	

********       Total 32


         Spirits  
********		Table 11    **************
Net Sales	Amt.	% of Net Sales	Quantity	
25ml Hendrick's	6	1%	1	
Cocchi Di Torino	7	1%	1	
Old Forester	7	1%	1	
25ml Monkey 47	8	1%	1	
50ml Capovilla di Bassano	8	1%	1	
Vergano Americano	8	1%	1	
25ml Capovilla Pere Williams	9	1%	1	
East Ldn Liq Rum	10	1%	1	
Hendrick's	10	1%	1	
Beefeater 24	11	1%	1	

********       Total 1,227 Show More


         Wine  
********		Table 12    **************
Net Sales	Amt.	% of Net Sales	Quantity	
GLS Ribolla Gravner	25	0%	1	
GLS Timorasso Roagna	25	0%	1	
GLS Valpolicella Superiore	28	0%	1	
2096 Verdicchio di Gino	38	0%	1	
2121 Gambellara Classico	38	0%	1	
4042 Negroamaro Mocavero	38	0%	1	
4046 Cariglio Terre Nobili	42	0%	1	
2051 Malvasia P Pallavicini	46	0%	1	
GLS Moscato d'Asti	47	0%	8	
GLS Passito Pantelleria Solidea	47	0%	6	

********       Total 32,352 Show More

			 
		    */
											   
											   



	}
	
	
}
