package testingDashboard;

import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.HashMap;
import java.util.List;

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

public class Hashmap {
 public static void main(String[] args) throws InterruptedException {
	 
	 
//	 HashMap h= new HashMap();
//	 
//	 
//	 for(int i=1;i<13;i++) {
//	   		
////   	 Thread.sleep(1000);
////	     actions.moveByOffset(20, 0).click().build().perform();//370,y->348
//		//date
//		//Thread.sleep(500);
//		//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[9]")).getText());
////		String date="Mon"+i;
////		h.put(date, "adi"+i);
//		
//		h.put("Mon"+i, "adi"+i);
//		h.put("Mon11", "adicsa"+i);
//		
////		//cy
////		//Thread.sleep(500);
////		String date2="asasasasas";
////		h.put(date2, "adi2");
////	//LY
////		//Thread.sleep(500);
////		String date3="asasasasas";
////		h.put(date3, "adi3");
////		//System.out.println("adi");
//		if (i==12) {
//				System.out.println(h.get("Mon8"));
//				System.out.println(h.get("Mon11"));
//	 		}
//   
//   }  
//	// System.out.println(h.get(asasasasas1));
	

	 
		
//	  new File("test-output").mkdirs();
//
//	    // Redirect System.out to an HTML file
//	    PrintStream htmlOut = new PrintStream(new FileOutputStream("test-output/console-report_Dashboard.html"));
//	    System.setOut(htmlOut);
//
//	    // Start HTML
//	    System.out.println("<html><head><title>Console Report</title></head><body>");
//	    System.out.println("<h1 style='color:darkblue;'>Console Output Report</h1>");
//	    System.out.println("<pre style='font-family: monospace; background:#f4f4f4; padding:10px;'>");

	
			
			   
			   System.setProperty("webdriver.chrome.driver",
						"C:\\\\Users\\\\Wenodo\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");	
			  
			   
//			   ChromeOptions options = new ChromeOptions();
//				   options.addArguments("--headless"); // Run in headless mode
//			      // options.addArguments("--disable-gpu"); // Recommended for Windows
//						WebDriver driver = new ChromeDriver(options);
			   
			   
			   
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
			Thread.sleep(2000);
			
			Actions actions = new Actions(driver);
			
			
			Dashboard dr=new Dashboard(driver);
			
			
			//Site selection
			dr.waitForElementToAppear(1000);
			dr.performClickOnWebelement("//ul[@id='SITE_DDL']//span[@id='select_label']");
			dr.waitForElementToAppear(1000);
			dr.performClickOnWebelement("//li[@class='dropdown w-100 show']//li[@class='DontHideOnClick']");
			dr.waitForElementToAppear(1000);
			String site="LONDON";
			dr.waitForElementToAppear(1000);
			dr.performClickOnWebelement("//li[@class='dropdown w-100 show']//ul[@id='divNewNotifications']//span[normalize-space()='"+site+"']");
			
			dr.waitForElementToAppear(1000);
			dr.performClickOnWebelement("//li[@class='sticky-bottom bg-white']//button[@class='btn btn-xs btn-primary'][normalize-space()='Apply']");
		
	
			
			
			
			
			//Week      ***********WORKING FINE  value is correct updatring ************
			
			// by default week selected so for now comment it.
			dr.performClickOnWebelement("(//div[@class='col-auto mobile-none'])//label[1]");
			//  1->week  2->month  3->period  4->quarter
		//Date 
//		WebElement adi3=driver.findElement(By.xpath("//input[@class='week-picker week-picker-disabled']"));
//		actions.click(adi3).build().perform();
//			dr.waitForElementToAppear(1500);
//			dr.performClickOnWebelement("//th[@class='datepicker-switch' and @colspan='6']");
//			dr.waitForElementToAppear(1000);
//			dr.performClickOnWebelement("(//th[@class='datepicker-switch' and @colspan='5'])[1]");
//			dr.waitForElementToAppear(1000);
//			String year="2024";
//			dr.waitForElementToAppear(1000);
//			dr.performClickOnWebelement("//td[@colspan=\"7\"]//span[normalize-space()='"+year+"']");
//			String month="Aug";
//			dr.waitForElementToAppear(1000);
//			dr.performClickOnWebelement("//td[@colspan=\"7\"]//span[normalize-space()='"+month+"']");
//			dr.waitForElementToAppear(1000);
//			String datee ="15";
//			dr.performClickOnWebelement("//td[@class='day'][normalize-space()='"+datee+"']");
//			// but for today date its class='today date'
//			//     //td[@class='cw'][normalize-space()='9']  for a week in selected month and year.
//			dr.waitForElementToAppear(3500);
			
			
			//Select period
//			dr.performClickOnWebelement("(//div[@class='col-auto mobile-none'])//label[3]");
////			//  1->week  2->month  3->period  4->quarter
//			dr.waitForElementToAppear(1000);
//			WebElement adi3=driver.findElement(By.xpath("(//input[@placeholder='Select a week...'])[1]"));
//			actions.click(adi3).build().perform();
//			dr.waitForElementToAppear(1200);
//			dr.performClickOnWebelement("(//th[@class='datepicker-switch' and @colspan='5'])[1]");
//			dr.waitForElementToAppear(1000);
//			dr.performClickOnWebelement("(//th[@colspan='5'])[2]");
//			dr.waitForElementToAppear(1000);
//			String year3a="2024";
//			dr.waitForElementToAppear(1000);
//			dr.performClickOnWebelement("//td[@colspan=\"7\"]//span[normalize-space()='"+year3a+"']");
//			String month3a="Sep";
//			dr.waitForElementToAppear(1000);
//			dr.performClickOnWebelement("//td[@colspan=\"7\"]//span[normalize-space()='"+month3a+"']");
//			dr.waitForElementToAppear(1000);
//			String date3a ="18";
//			//dr.performClickOnWebelement("//td[@class='day'][normalize-space()='"+date3a+"']");
//			WebElement adi4a=	driver.findElement(By.xpath("//td[@class='day'][normalize-space()='"+date3a+"']"));
//			actions.click(adi4a).build().perform();
//			//     //td[@class='cw'][normalize-space()='9']  for a week in selected month and year.
//			dr.waitForElementToAppear(2000);
//			
//			
//			dr.performClickOnWebelement("(//th[@class='datepicker-switch' and @colspan='5'])[1]");
//			dr.waitForElementToAppear(1000);
//			dr.performClickOnWebelement("(//th[@colspan='5'])[1]");
//			dr.waitForElementToAppear(1000);
//			String year3b="2024";
//			dr.waitForElementToAppear(1000);
//			dr.performClickOnWebelement("//td[@colspan=\"7\"]//span[normalize-space()='"+year3b+"']");
//			String month3b="Oct";
//			dr.waitForElementToAppear(1000);
//			dr.performClickOnWebelement("//td[@colspan=\"7\"]//span[normalize-space()='"+month3b+"']");
//			dr.waitForElementToAppear(1000);
//			String date3b ="15";
//			//dr.performClickOnWebelement("//td[@class='day'][normalize-space()='"+date3b+"']");
//		WebElement adi4=	driver.findElement(By.xpath("//td[@class='day'][normalize-space()='"+date3b+"']"));
//		actions.click(adi4).build().perform();
//			dr.waitForElementToAppear(3500);
			
			
			
//			//month select     //development under process
//			dr.performClickOnWebelement("(//div[@class='col-auto mobile-none'])//label[2]");
//			//  1->week  2->month  3->period  4->quarter
//			dr.waitForElementToAppear(1600);
//			dr.performClickOnWebelement("(//input[@name='START_DATE'])[1]");
//			WebElement adi=driver.findElement(By.xpath("(//input[@name='START_DATE'])[1]"));
//			actions.click(adi).build().perform();
//			dr.waitForElementToAppear(1200);
//			// select year
//			dr.performClickOnWebelement("(//th[@class='datepicker-switch'])[2]");
//			String year2="2024";
//			dr.waitForElementToAppear(1200);
//			//dr.performClickOnWebelement("//span[@class='year'][normalize-space()='"+year+"']");
//			dr.performClickOnWebelement("//td[@colspan=\"7\"]//span[normalize-space()='"+year2+"']");
//			String month2="Mar";
//			dr.waitForElementToAppear(1200);
//			dr.performClickOnWebelement("//td[@colspan=\"7\"]//span[normalize-space()='"+month2+"']");
//			dr.waitForElementToAppear(3500);
			
			
			
			//Quarter select     
			dr.performClickOnWebelement("(//div[@class='col-auto mobile-none'])//label[4]");
			//  1->week  2->month  3->period  4->quarter
			dr.waitForElementToAppear(1600);
			dr.performClickOnWebelement("(//input[contains(@name,'START_DATE')])[2]");
			WebElement adi3=driver.findElement(By.xpath("(//input[contains(@name,'START_DATE')])[2]"));
			actions.click(adi3).build().perform();
			dr.waitForElementToAppear(1200);
			// select year
			dr.performClickOnWebelement("(//th[@class='datepicker-switch'])[2]");
			String year3="2024";
			dr.waitForElementToAppear(1200);
			//dr.performClickOnWebelement("//span[@class='year'][normalize-space()='"+year+"']");
			dr.performClickOnWebelement("//td[@colspan=\"7\"]//span[normalize-space()='"+year3+"']");
			String month3="Jan";
			dr.waitForElementToAppear(1200);
			dr.performClickOnWebelement("//td[@colspan=\"7\"]//span[normalize-space()='"+month3+"']");
			dr.waitForElementToAppear(3500);		
			
			
	
			   //values
			
			//String Sales=driver.findElement(By.xpath("(//div[@class='sale-details text-nowrap mb-1'])[1]//h5")).getText();		
			String Sales=driver.findElement(By.xpath("(//div[@class='sale-details text-nowrap mb-1'])[1]")).getText();		
			Thread.sleep(2000);
			
			
			
			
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
			String COGS=driver.findElement(By.xpath("//a[@href='#!/PI_COGS_Summary']//div[@class='card widget-hover mb-0 border-t-grey']//div[@class='card-body py-0 px-3 radial-progress-card']//div//div[@class='sale-details text-nowrap mb-1']")).getText();			
			Thread.sleep(2000);
			//String StaffCost=driver.findElement(By.xpath("//a[@href='#!/PI_Staff_Summary']//div[@class='card widget-hover mb-0 border-t-grey']//div[@class='card-body py-0 px-3 radial-progress-card']//div//div[@class='sale-details text-nowrap mb-1']//h5")).getText();
			String StaffCost=driver.findElement(By.xpath("//a[@href='#!/PI_Staff_Summary']//div[@class='card widget-hover mb-0 border-t-grey']//div[@class='card-body py-0 px-3 radial-progress-card']//div//div[@class='sale-details text-nowrap mb-1']")).getText();
			Thread.sleep(2000);
			//String Profit=driver.findElement(By.xpath("//a[@href='#!/PI_Weekly_P_L']//div[@class='card widget-hover mb-0 border-t-grey']//div[@class='card-body py-0 px-3 radial-progress-card']//div//div[@class='sale-details text-nowrap mb-1']//h5")).getText();		
			String Profit=driver.findElement(By.xpath("//a[@href='#!/PI_Weekly_P_L']//div[@class='card widget-hover mb-0 border-t-grey']//div[@class='card-body py-0 px-3 radial-progress-card']//div//div[@class='sale-details text-nowrap mb-1']")).getText();		
			Thread.sleep(2000);
			System.out.println("The Sales is "+Sales);
			System.out.println("The COGS is "+COGS);
			System.out.println("The StaffCost is "+StaffCost);
			System.out.println("The Profit is "+Profit);
			
		
			
			
			



					/*
					System.out.println("*********  Small sales Graph  *********");
					
					
					 WebElement elementSmallSales = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[1]"));
					 Thread.sleep(3000);
				      actions.moveToElement(elementSmallSales).build().perform();
				  
				      Thread.sleep(3000);     
				      actions.moveByOffset(-30, 10).build().perform();//370,y->348
				      Thread.sleep(2000);
				
				      for(int i=1;i<5;i++) {
						
				      	 
							//date
							Thread.sleep(500);
							System.out.println(driver.findElement(By.xpath("((//div[@class='apexcharts-tooltip apexcharts-theme-light'])[1]//div[1])[1]")).getText());
							Thread.sleep(500);
							System.out.println(driver.findElement(By.xpath("((((//div[@class='apexcharts-tooltip apexcharts-theme-light'])[1]//div[1])[2]//div)[1]//span)[2]")).getText());
							Thread.sleep(1000);
						     actions.moveByOffset(25, 0).build().perform();//370,y->348
				      }
					*/



			
			
			
			// Yesterday's Snapshot
			String Ysales=driver.findElement(By.xpath("(//div[@class='card p-0 m-0'])[1]")).getText();			
			Thread.sleep(1000);
			
			/*
			
			String YsalesStrip=driver.findElement(By.xpath("(//div[@class='card p-0 m-0'])[1]//div//div//h6")).getText();			
			Thread.sleep(1000);
			String YsalesLW=driver.findElement(By.xpath("((//div[@class='card p-0 m-0'])[1]//div[2]//span)[2]")).getText();			
			Thread.sleep(1000);
			String YsalesWTD=driver.findElement(By.xpath("((//div[@class='card p-0 m-0'])[1]//div[2]//span)[3]")).getText();			
			Thread.sleep(1000);
			String YsalesLY=driver.findElement(By.xpath("((//div[@class='card p-0 m-0'])[1]//div[2]//span)[5]")).getText();			
			Thread.sleep(1000);
			String YsalesMTD=driver.findElement(By.xpath("((//div[@class='card p-0 m-0'])[1]//div[2]//span)[6]")).getText();			
			Thread.sleep(1000);
			
			System.out.println("The YsalesStrip is "+YsalesStrip);
			System.out.println("The YsalesLW is "+YsalesLW);
			System.out.println("The YsalesWTD is "+YsalesWTD);
			System.out.println("The YsalesLY is "+YsalesLY);
			System.out.println("The YsalesMTD is "+YsalesMTD);
			
			
					The Ysales is Sales
					0
					LW 0%
					WTD 0
					LY 100%
					MTD 0
			
					The YsalesStrip is 0
					The YsalesLW is 0%
					The YsalesWTD is WTD 0
					The YsalesLY is 100%
					The YsalesMTD is MTD 0
			* 
			*/
			
			
			
			
			
			String Ycovers=driver.findElement(By.xpath("(//div[@class='card p-0 m-0'])[2]")).getText();
			Thread.sleep(1000);
			String Yspend=driver.findElement(By.xpath("(//div[@class='card p-0 m-0 CUSTOM_HTH'])")).getText();		
			Thread.sleep(1000);
			String Yservice=driver.findElement(By.xpath("(//div[@class='card p-0 m-0'])[3]")).getText();			
			Thread.sleep(1000);
			String Ydiscount=driver.findElement(By.xpath("(//div[@class='card p-0 m-0'])[4]")).getText();
			Thread.sleep(1000);
			String Yvoids=driver.findElement(By.xpath("(//div[@class='card p-0 m-0'])[5]")).getText();		
			Thread.sleep(1000);
			
			
			System.out.println("The Ysales is "+Ysales);
			System.out.println("The Ycovers is "+Ycovers);
			System.out.println("The Yspend is "+Yspend);
			System.out.println("The Yservice is "+Yservice);
			System.out.println("The Ydiscount is "+Ydiscount);
			System.out.println("The Yvoids is "+Yvoids);
			
	
			
			
			
			Thread.sleep(2000);
			
			
			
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
			
			
			
			
			
			
		
			
			
			// 	*********************** Annual Staff Cost graph ************
			//			********************** date,cy,ly are different in window maximum  *********
			
			System.out.println("*********  Annual Staff Cost  *********");
			String CumulativeAnnualStaffCost=driver.findElement(By.xpath("(//div[@class=\"card-body p-2\"])[4]")).getText();
			System.out.println(CumulativeAnnualStaffCost);
			
			/*
			* 
			*/
			
			String CumulativeAnnualStaffCostNumber=driver.findElement(By.xpath("(//div[@class=\"card-body p-2\"])[4]//h4")).getText();
			Thread.sleep(1000);
			String CumulativeAnnualStaffCostLY=driver.findElement(By.xpath("(//div[@class=\"card-body p-2\"])[4]//div//span")).getText();
			Thread.sleep(1000);
			System.out.println("The CumulativeAnnualStaffCostNumber is "+CumulativeAnnualStaffCostNumber);
			System.out.println("The CumulativeAnnualStaffCostLY is "+CumulativeAnnualStaffCostLY);
			
			
			
			WebElement element9 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[9]"));
			Thread.sleep(3000);
			  actions.moveToElement(element9).click().build().perform();
			
			  Thread.sleep(3000);     
			  actions.moveByOffset(-420, 10).click().build().perform();//370,y->348
			  Thread.sleep(2000);
			
			  for(int i=1;i<13;i++) {
				
			//  	 Thread.sleep(1000);
			//	     actions.moveByOffset(20, 0).click().build().perform();//370,y->348
					//date
					Thread.sleep(500);
					//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[8]")).getText());
					String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[9]")).getText();
					System.out.println(date);
					//cy
					Thread.sleep(500);
					String cy=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[1]//div//div[1]")).getText();
					System.out.println(cy);
					//LY
					Thread.sleep(500);
					String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[2]")).getText();
					System.out.println(ly);
						
					//System.out.println("adi");
			//		
					
					 Thread.sleep(1000);
				     actions.moveByOffset(75, 0).click().build().perform();//370,y->348
			  
			  }	
			  
			
			
			
			  
			
				   
			  
			  // 	*********************** Profitability graph **************
			  
				System.out.println("*********  Profitability  *********");
			
				String CumulativeProfitability=driver.findElement(By.xpath("(//div[@class=\"card-body p-2\"])[5]")).getText();
			System.out.println(CumulativeProfitability);

	
	
	 WebElement element10 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[10]"));
	 Thread.sleep(3000);
      actions.moveToElement(element10).click().build().perform();
  
      Thread.sleep(3000);     
      actions.moveByOffset(-420, 10).click().build().perform();//370,y->348
      Thread.sleep(2000);

      for(int i=1;i<13;i++) {
		
//      	 Thread.sleep(1000);
//		     actions.moveByOffset(20, 0).click().build().perform();//370,y->348
			//date
			Thread.sleep(500);
			//System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[9]")).getText());
			String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[10]")).getText();
			System.out.println(date);
			//cy
			Thread.sleep(500);
			String cy=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[3]")).getText();
			System.out.println(cy);
		//LY
			Thread.sleep(500);
			String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-series-group apexcharts-active'])[4]")).getText();
			System.out.println(ly);
			//System.out.println("adi");
			
			
			 Thread.sleep(1000);
		     actions.moveByOffset(75, 0).click().build().perform();//370,y->348
      
      } 










			
			
			
			//****************************** Annual Sales Graph *******************
			// WebElement element = driver.findElement(By.cssSelector("g.apexcharts-grid:nth-child(3)"));
			System.out.println("*********  Annual Sales  *********");
			
			String CumulativeAnnualSales=driver.findElement(By.xpath("(//div[@class=\"card-body p-2\"])[1]")).getText();
			System.out.println(CumulativeAnnualSales);
			
			
			
			
			WebElement element = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[5]"));
			
			  // Thread.sleep(3000);        
			   Thread.sleep(2000);
			   actions.moveToElement(element).click().build().perform();//370,y->348.....working 100%fine
			  // actions.moveToElement(element).contextClick().build().perform();//370,y->348....also working.
			  // Thread.sleep(3000);
			   Thread.sleep(2000);
			   //System.out.println("dododo");
			
			   
			   
			 //  actions.moveByOffset(-110, 10).contextClick().build().perform();//370,y->348
			   actions.moveByOffset(-420, 10).click().build().perform();//370,y->348
			   Thread.sleep(2000);
			
			   for(int i=1;i<13;i++) {
			
					
			//   	 Thread.sleep(1000);
			//	     actions.moveByOffset(20, 0).click().build().perform();//370,y->348
					//date
					Thread.sleep(500);
					String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[5]")).getText();
					System.out.println(date);
					//cy
					Thread.sleep(500);
					String cy=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-y-group'])[5]")).getText();
					System.out.println(cy);
					//LY
					Thread.sleep(500);
					String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-y-group'])[6]")).getText();
					System.out.println(ly);
					
					//System.out.println("adi");
					
					
					 Thread.sleep(1000);
				     actions.moveByOffset(75, 0).click().build().perform();//370,y->348
			   
			   }	
			
			
			
			
			   
			
			   // 	*********************** COVERS graph **************
			   
				System.out.println("********* C O V E R S  *********");
			
			
				String CumulativeCovers=driver.findElement(By.xpath("(//div[@class=\"card-body p-2\"])[2]")).getText();
				System.out.println(CumulativeCovers);
			
				
				
				
				 WebElement element2 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[6]"));
				 Thread.sleep(3000);
			       actions.moveToElement(element2).click().build().perform();
			   
			       Thread.sleep(3000);     
			       actions.moveByOffset(-420, 10).click().build().perform();//370,y->348
			       Thread.sleep(2000);
			 
			       for(int i=1;i<13;i++) {
					
			//       	 Thread.sleep(1000);
			//		     actions.moveByOffset(20, 0).click().build().perform();//370,y->348
						//date
						Thread.sleep(500);
						String date=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[6]")).getText();
						System.out.println(date);
						//cy
						Thread.sleep(500);
						String cy=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-y-group'])[7]")).getText();
						System.out.println(cy);
						//LY
						Thread.sleep(500);
						String ly=driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-y-group'])[8]")).getText();
						System.out.println(ly);
						//System.out.println("adi");
			//			
						
						 Thread.sleep(1000);
					     actions.moveByOffset(75, 0).click().build().perform();//370,y->348
			       
			       }	
			
			   	
			 
			 
			       
			       
			       
			
			   
			   /*  ************* ABHI TESTING PE HAI HE NHI  *************
			   
						//*****************   Spend Per Head Graph   *****************
			  System.out.println(" ***************** this is for Spend Per Head Graph *****************");
			
			  WebElement element3 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[7]"));
			
					
			       Thread.sleep(2000);
			       actions.moveToElement(element3).click().build().perform();
			
			       
			       Thread.sleep(3000);
			       actions.moveByOffset(-310, 10).click().build().perform();//370,y->348
			       Thread.sleep(3000);
			       actions.moveByOffset(0, 0).doubleClick().build().perform();//370,y->348
			       Thread.sleep(300);
			       actions.moveByOffset(5, 0).doubleClick().build().perform();//370,y->348
			       Thread.sleep(300);
			       actions.moveByOffset(5, 0).doubleClick().build().perform();//370,y->348
			
			       for(int i=1;i<9;i++) {
			       	
			//	        Thread.sleep(350);         //i<8
			//	        actions.moveByOffset(80, 0).click().build().perform();
				      
						
			       	
						//date
						Thread.sleep(300);
						System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[7]")).getText());
						//SPH
						Thread.sleep(300);
						System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-y-group'])[9]")).getText());
						//Avg 4 weeks
						Thread.sleep(300);
						System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-y-group'])[10]")).getText());
						//Avg 13 weeks
						Thread.sleep(300);
						System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-y-group'])[11]")).getText());
						//Avg 26 weeks
						Thread.sleep(300);
						System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-y-group'])[12]")).getText());
						//Avg 52 weeks
						Thread.sleep(300);
						System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-y-group'])[13]")).getText());
						
						System.out.println("adi");
			//			
						
						 Thread.sleep(350);
					     actions.moveByOffset(80, 0).click().build().perform();//370,y->348
					  
			       
			       }
			
			       			*/
			
			       
			       
			//  ***************** Sales By Category   *****************
			System.out.println(" ***************** this is for Sales By Category *****************");
			
			
			//String CumulativeSalesByCategory=driver.findElement(By.xpath("(//div[@class=\"card-body p-2\"])[2]")).getText();
			//System.out.println(CumulativeSalesByCategory);    HAI HE NHI
			
			
			
			
			
			
			// WebElement element4 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[8]"));
			
						System.out.println("*** for WTD  ***");
						 Thread.sleep(750);
						// List<WebElement> element5=driver.findElements(By.xpath("(//*[name()='g'][@class=\"apexcharts-series\"])[14]//*[name()='path']"));
						 List<WebElement> element5=driver.findElements(By.xpath("(//*[name()='g'][@class=\"apexcharts-series\"])[9]//*[name()='path']"));
						
						 for(WebElement ad : element5 ) {
						String value=ad.getAttribute("val");
						System.out.println("Value: " + value);
						}
						   
						   
						   System.out.println("*** for Average 4 weeks  ***");
							  Thread.sleep(750);
							  List<WebElement> element6=driver.findElements(By.xpath("(//*[name()='g'][@class=\"apexcharts-series\"])[10]//*[name()='path']"));
						for(WebElement ad : element6 ) {
							String value=ad.getAttribute("val");
							System.out.println("Value: " + value);
						}
						
						
						System.out.println("*** for Average 13 weeks  ***");
						Thread.sleep(750);
						List<WebElement> element7=driver.findElements(By.xpath("(//*[name()='g'][@class=\"apexcharts-series\"])[11]//*[name()='path']"));
						for(WebElement ad : element7 ) {
						String value=ad.getAttribute("val");
							System.out.println("Value: " + value);
						}
						
						
						System.out.println("*** for Average 52 weeks  ***");
						Thread.sleep(750);
						List<WebElement> element8=driver.findElements(By.xpath("(//*[name()='g'][@class=\"apexcharts-series\"])[12]//*[name()='path']"));
						for(WebElement ad : element8 ) {
						String value=ad.getAttribute("val");
							System.out.println("Value: " + value);
						}
			
			
			      
			
			
			//****************************** COGS Graph *******************
				
			
			
			
			
			   System.out.println("********* COGS  *********");
				
				String CumulativeCOGS=driver.findElement(By.xpath("(//div[@class=\"card-body p-2\"])[3]")).getText();
				System.out.println(CumulativeCOGS);
				
				
				
				WebElement elementcogs = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[8]"));
			
			      // Thread.sleep(3000);        
			       Thread.sleep(2000);
			       actions.moveToElement(elementcogs).click().build().perform();//370,y->348.....working 100%fine
			      Thread.sleep(2000);
			       
			       actions.moveByOffset(-428, 10).click().build().perform();//370,y->348
			       Thread.sleep(2000);
			   
			       for(int i=1;i<=58;i++) {
			       	
			       if(i !=7 && i !=16 && i!=25 && i!=34 && i!=43 && i!=52) {	
			       	//date week range
						Thread.sleep(400);
						//System.out.println(i);
						String dateRange=driver.findElement(By.xpath("//ul[@class='menu-profitability']//li[1]")).getText();
						System.out.println(dateRange);
						//cy
						Thread.sleep(400);
						String cy=driver.findElement(By.xpath("//ul[@class='menu-profitability']//li[2]")).getText();
						System.out.println(cy);
						//LY
						Thread.sleep(400);
						String ly=driver.findElement(By.xpath("//ul[@class='menu-profitability']//li[3]")).getText();
						System.out.println(ly);
						
						
			//			System.out.println("adi");
			       	}	
						
						 Thread.sleep(1000);
					     actions.moveByOffset(15, 0).click().build().perform();//370,y->348
			       
			       }	
			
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
//	 
//	 
}
}
