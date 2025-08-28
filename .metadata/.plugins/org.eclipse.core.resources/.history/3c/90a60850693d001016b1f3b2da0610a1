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

public class CompsAndVoidsAnalysis6 extends UtilityComponentCOVERS{

	public CompsAndVoidsAnalysis6(WebDriver driver) {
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
	dr.performClickOnWebelement("(//li[contains(@ng-click,'PAGE_MENU_CLICK_Fn(LINE_MENU,HEADER_MENU)')])[5]//a[normalize-space()='Comps & Voids Analysis']");
	Thread.sleep(3000);	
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
				dr.waitForElementToAppear(3500);
		
	
	

				
				
	driver.manage().window().setSize(new Dimension(1050, 660));
	//Thread.sleep(4000);
	Thread.sleep(3500);
	
	
	
	String Sales=driver.findElement(By.xpath("(//div[@class=\"widget-content d-block\"])[1]")).getText();			
	Thread.sleep(800);
	String TotalComps=driver.findElement(By.xpath("(//div[@class=\"widget-content d-block\"])[2]")).getText();
	Thread.sleep(800);
	String TotalVoids=driver.findElement(By.xpath("(//div[@class=\"widget-content d-block\"])[3]")).getText();		
	Thread.sleep(800);
	System.out.println("The Sales is "+Sales);
	System.out.println("The Total Comps is "+TotalComps);
	System.out.println("The Total Voids is "+TotalVoids);
	
	
	
	
	
	
	
	
	  System.out.println("*********  Comps by Day  *********");
			test3.pass("*********  Comps by Day  *********");

			
			 WebElement element5 = driver.findElement(By.xpath("(//*[name()='g' and @class=\"apexcharts-inner apexcharts-graphical\"])[2]"));
			 Thread.sleep(1000);
			   actions.moveToElement(element5).click().build().perform();
			
			   Thread.sleep(1000);     
			   actions.moveByOffset(-400, 10).click().build().perform();//370,y->348
			   Thread.sleep(1000);     
	  
			   for(int i=1;i<8;i++) {
					//date
					Thread.sleep(350);
					//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
					String date2=driver.findElement(By.xpath("((//div[@class='apexcharts-tooltip-title'])[1])")).getText();
					System.out.println(date2);
					test3.info(date2);
					//cp
					Thread.sleep(350);
					String covers=driver.findElement(By.xpath("((//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[1])")).getText();
					System.out.println(covers);
					test3.info(covers);
					
					
					if(i!=7) {
					 Thread.sleep(1000);
					 actions.moveByOffset(134, 0).click().build().perform();
					}
					
			   }	extent.flush();
		   
		   
	
	
			   System.out.println("*********  Voids by day *********");
				test3.pass("*********  Voids by day  *********");

	
	
	  WebElement element6 = driver.findElement(By.xpath("(//*[name()='g' and @class=\"apexcharts-inner apexcharts-graphical\"])[5]"));
		 Thread.sleep(1000);
		   actions.moveToElement(element6).click().build().perform();
		
		   Thread.sleep(1000);     
		   actions.moveByOffset(-330, 10).click().build().perform();//370,y->348
		   Thread.sleep(1000);     
			
		   

		   for(int i=1;i<8;i++) {
				//date
				Thread.sleep(350);
				//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
				//String date2=driver.findElement(By.xpath("((//div[@class='apexcharts-tooltip-title'])[2])")).getText();
				String date2=driver.findElement(By.xpath("((//div[@class='apexcharts-tooltip-title'])[3])")).getText();
				System.out.println(date2);
				test3.info(date2);
				//cp
				Thread.sleep(350);
				String covers=driver.findElement(By.xpath("((//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[2])")).getText();
				System.out.println(covers);
				test3.info(covers);
				//ly
				Thread.sleep(350);
				String covers2=driver.findElement(By.xpath("((//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[3])")).getText();
				System.out.println(covers2);
				test3.info(covers2);
				if(i!=7) {
				 Thread.sleep(1000);
				 actions.moveByOffset(108, 0).click().build().perform();
				}
				
		   }	extent.flush();
	      
	   
	
	
	
	
	
	
	
	
	
	
	
	
	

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
	   for(int i=1;i<=noOf3;i++) {
		   Thread.sleep(1000);

		   String common=driver.findElement(By.xpath("((//*[name()='g' and @class=\"apexcharts-yaxis apexcharts-xaxis-inversed\"])[1]//*[name()='text'])["+i+"]")).getText();		
		   System.out.print(common+"  ");   // 18%/657
		   Thread.sleep(700);  
		   
		   
		   
		   String Name=driver.findElement(By.xpath("((//*[name()='g' and @class=\"apexcharts-datalabels apexcharts-hidden-element-shown\"])[1]//*[name()='g']//*[name()='text'])["+i+"]")).getText();		
		   System.out.println(Name);   // 18%/657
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
	
	   System.out.println("((//*[name()='g' and @class='apexcharts-slices'])[1]//*[name()='g' ]//*[name()='path'])");
	   int noOf1=driver.findElements(By.xpath("((//*[name()='g' and @class='apexcharts-slices'])[1]//*[name()='g' ]//*[name()='path'])")).size();
	   System.out.println(noOf1);
	   for(int i=1;i<=noOf1;i++) {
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
		   
		   /* also working 100% fine
		   String seriesName2 = element.getDomAttribute("seriesName");
		   System.out.println(seriesName);
		   Thread.sleep(1000);   */
 
		   
		   Thread.sleep(500);
			String value=driver.findElement(By.xpath("((//*[name()='g' and @class='apexcharts-slices'])[1]//*[name()='g' ]//*[name()='path' ])["+i+"]")).getAttribute("data:value");		
			   System.out.println(value);

	   }
	   

	   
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
			   for(int i=1;i<=noOf4;i++) {
				   Thread.sleep(1000);

				   String common=driver.findElement(By.xpath("((//*[name()='g' and @class=\"apexcharts-yaxis apexcharts-xaxis-inversed\"])[2]//*[name()='text'])["+i+"]")).getText();		
				   System.out.print(common+"  ");   // 18%/657
				   Thread.sleep(700);  
				   
				   
				   
				   String Name=driver.findElement(By.xpath("((//*[name()='g' and @class=\"apexcharts-datalabels apexcharts-hidden-element-shown\"])[3]//*[name()='g']//*[name()='text'])["+i+"]")).getText();		
				   System.out.println(Name);   // 18%/657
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
	
	
	   int noOf2=driver.findElements(By.xpath("((//*[name()='g' and @class='apexcharts-slices'])[2]//*[name()='g' ]//*[name()='path' ])")).size();
	
	   for(int i=1;i<=noOf2;i++) {
		   Thread.sleep(500);
		  /*  // driver.findElement(By.xpath("((//*[name()='g' and @class='apexcharts-slices'])[2]//*[name()='g' ]//*[name()='path' ])["+i+"]")).click();
		  	  // Thread.sleep(500); now its working without clicking it. so comment it    */

		   ////String seriesName=driver.findElement(By.xpath("((//*[name()='g' and @class='apexcharts-slices'])[2]//*[name()='g' ])["+i+"]")).getAttribute("seriesName");		
		   ////System.out.println(seriesName);
		   ////Thread.sleep(1000);
		   JavascriptExecutor js1 = (JavascriptExecutor) driver;
		   WebElement element = driver.findElement(By.xpath("((//*[name()='g' and @class='apexcharts-slices'])[2]//*[name()='g' ])["+i+"]"));
		   String seriesName = (String) js.executeScript("return arguments[0].getAttribute('seriesName');", element);
		   System.out.print(seriesName+" ");
		   
		   /* also working 100% fine
		   String seriesName2 = element.getDomAttribute("seriesName");
		   System.out.println(seriesName);
		   Thread.sleep(1000);   */
 
		   
		   Thread.sleep(500);
			String value=driver.findElement(By.xpath("((//*[name()='g' and @class='apexcharts-slices'])[2]//*[name()='g' ]//*[name()='path' ])["+i+"]")).getAttribute("data:value");		
			   System.out.println(value);

	   }
	   
	   
	   
	   
	   
	   
	   
	   
	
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
		   Thread.sleep(500);

	   }System.out.println();
	   
	   //System.out.println("header part end");
	   
	   

	   int size6=driver.findElements(By.xpath("(//tbody)[1]//tr")).size();
	   // System.out.println("size row  is"+size6);
	   Thread.sleep(350);
	   for(int i=1;i<=size6;i++) {
		   
		  
		   Thread.sleep(500);
		
		   int size7=driver.findElements(By.xpath("(//tbody)[1]//tr["+i+"]//td")).size();
			  //System.out.println("size of row's column is"+size7);
			  for(int j=1;j<=size7;j++) {
			  
				  String heading2=driver.findElement(By.xpath("(//tbody)[1]//tr["+i+"]//td["+j+"]")).getText();
			  System.out.print(heading2+" ");
			   Thread.sleep(350);

			  }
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
	   for(int i=1;i<=size9;i++) {
		   
		  
		   Thread.sleep(500);
		
		   int size10=driver.findElements(By.xpath("(//tbody)[2]//tr["+i+"]//td")).size();
			//  System.out.println(size10);
			  for(int j=1;j<=size10;j++) {
			  
				  String heading2=driver.findElement(By.xpath("(//tbody)[2]//tr["+i+"]//td["+j+"]")).getText();
			  System.out.print(heading2+" ");
			   Thread.sleep(350);

			  }
			  System.out.println();
			  
	   }System.out.println();
	   
	   
	   

	   
	   
	   /*
	   ////////////// 26Aug2024 - 01Sept 2024
	   -----28Aug2024
	   
	   
(1050, 660)

The Sales is Sales
115,860
LW 20%
LY 30%
The Total Comps is Total Comps
3,381
LW 2%
LY 214%
The Total Voids is Total Voids
10,645
LW 487%
LY 0%
*********  Comps by Day  *********
Mon
Comps: 89
Tue
Comps: 818
Wed
Comps: 212
Thu
Comps: 943
Fri
Comps: 1.1K
Sat
Comps: 213
Sun
Comps: 0
*********  Voids by day *********
Mon
Units: 24
Amount: 1324
Tue
Units: 32
Amount: 6840
Wed
Units: 12
Amount: 414
Thu
Units: 7
Amount: 310
Fri
Units: 41
Amount: 1633
Sat
Units: 5
Amount: 124
Sun
Units: 0
Amount: 0
 ***************** Comps by Employee ***************** 
9
SevenroomsSevenrooms  26% / 864
Alessandro Stab...Alessandro Stab...  24% / 828
Georgie Georgie  16% / 553
GhizlaneGhizlane  14% / 478
Ewelina BrzozaEwelina Brzoza  8% / 269
Piers Piers  4% / 140
EddieEddie  4% / 127
JohnJohn  3% / 92
CameronCameron  1% / 30
 ***************** Comps by Reason ***************** 
((//*[name()='g' and @class='apexcharts-slices'])[1]//*[name()='g' ]//*[name()='path'])
11
Complaint 54
Gift 363
GiftxOpenxDiscount 318
Mistakes 208
Marketing 554
ComplaintxGift 89
StaffxDiscountx 605
MistakesxComplaint 58
OpenxDiscount 259
MistakesxOpenxDiscount 32
Directorsx 841
 ***************** Voids by Employee ***************** 
19
TanisTanis  33% / 3,500
RoeiRoei  23% / 2,492
RavyRavy  15% / 1,583
PrestonPreston  15% / 1,560
Nancy WegnerNancy Wegner  5% / 480
MiaMia  4% / 412
MattiaMattia  3% / 310
Luigi PetteLuigi Pette  1% / 64
Ivan FrancoIvan Franco  0% / 53
IsabellaIsabella  0% / 52
HasanHasan  0% / 46
GhizlaneGhizlane  0% / 38
Georgie Georgie  0% / 15
ErinErin  0% / 9
EddieEddie  0% / 9
DaphneDaphne  0% / 8
DannyDanny  0% / 8
CameronCameron  0% / 4
Alessandro Stab...Alessandro Stab...  0% / 2
 ***************** Voids by Reason ***********
Daphne_Error 2
Training_Mistake 15
CustomxReason_H 2
KitchenxError_96f976f 15
ChangedxMind_Ivan 80
Daphne_E 2690
CustomxReason_ChangexMind 16
CustomxReason_Voids 93
ChangedxMind_CustomerxOrderxForxAxFriendxxDidxNotxLikexIt 16
CustomxReason_x 31
Ivanx_Ivan 1560
ChangedxMind_CustomerxBookedxByxError 190
Alessandrox_x 2260
Ivanx_Wrong 3380
Ivanx_WrongxItem 240
Alexx_x 9
CustomxReason_M 38
CustomxReason_x 8
********complimentary**************
Reason Code  Mon  Tue  Wed  Thu  Fri  Sat  Sun  Total    
Complaint - - - 54 - - - 54 2% 
Complaint,Gift 89 - - - - - - 89 3% 
Directors - - - 288 553 - - 841 25% 
Gift - - 72 9 127 155 - 363 11% 
Gift,Open Discount - 318 - - - - - 318 9% 
Marketing - - - 554 - - - 554 16% 
Mistakes - - 140 38 30 - - 208 6% 
Mistakes,Complaint - - - - - 58 - 58 2% 
Mistakes,Open Discount - 32 - - - - - 32 1% 
Open Discount - 259 - - - - - 259 8% 
Staff Discount - 209 - - 396 - - 605 18% 
Total Comps 89 818 212 943 1,106 213 - 3,381 100% 
% of Gross Sales 0% 4% 1% 3% 4% 1% 0% 2%  

********voids**************
Voids  Mon  Tue  Wed  Thu  Fri  Sat  Sun  Total    
Alessandro _ - 1,900 28 64 268 - - 2,260 21% 
Alex _. - - - 9 - - - 9 0% 
Changed Mind_Customer Booked By Error - - - 190 - - - 190 2% 
Changed Mind_Customer Order For A Friend. Did Not Like It - - - 16 - - - 16 0% 
Changed Mind_Ivan - - 80 - - - - 80 1% 
Custom Reason_ - - - - 8 - - 8 0% 
Custom Reason_. - - - 31 - - - 31 0% 
Custom Reason_Change Mind - - - - - 16 - 16 0% 
Custom Reason_H - - 2 - - - - 2 0% 
Custom Reason_M 38 - - - - - - 38 0% 
Custom Reason_Voids - - - - - 93 - 93 1% 
Daphne_E 1,271 - 64 - 1,356 - - 2,691 25% 
Daphne_Error - - - - 2 - - 2 0% 
Ivan _Ivan - 1,560 - - - - - 1,560 15% 
Ivan _Wrong - 3,380 - - - - - 3,380 32% 
Ivan _Wrong Item - - 240 - - - - 240 2% 
Kitchen Error_96f976f - - - - - 15 - 15 0% 
Training_Mistake 15 - - - - - - 15 0% 
Total Voids 1,324 6,840 414 310 1,633 124 - 10,645 100% 
% of Gross Sales 7% 33% 2% 1% 6% 1% 0% 8%  


	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	    */
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	
	}	
	
}
