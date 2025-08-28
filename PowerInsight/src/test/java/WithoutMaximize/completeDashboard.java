package WithoutMaximize;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import COVERS.UtilityComponentCOVERS;

public class completeDashboard extends UtilityComponentCOVERS {

	public completeDashboard(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}


	public static void main(String[] args) throws InterruptedException {
		 
        System.setProperty("webdriver.chrome.driver",
				"C:\\\\Users\\\\Wenodo\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");	WebDriver driver=new ChromeDriver();
	driver.get("https://app.wenodo.com");
	//driver.manage().window().maximize();
	driver.findElement(By.xpath("(//input[@placeholder='E-mail Address'])[1]"))
	.sendKeys("dashboard@BVCGroup.com");//dashboard@BVCGroup.com  //dashboard@farmgirl.com
	driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("demo123"); //Demo@123//demo123
	Thread.sleep(500);
	driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
	Thread.sleep(5000);
	
		
		JavascriptExecutor js =(JavascriptExecutor)driver;
	    WebElement ele451 =driver.findElement(By.xpath("(//div[@id='25']//div[1])[1]"));
	    js.executeScript("arguments[0].click()", ele451);
	    
	    
		Thread.sleep(5000);
		try {
		driver.findElement(By.xpath("//i[@class='fa-regular fa-expand-wide']")).click(); //Demo@123//demo123
		}
		catch (Exception e) {
			// TODO: handle exception
		}
			System.out.println();
		Thread.sleep(2000);

		    //values

		String Sales=driver.findElement(By.xpath("(//div[@class='sale-details text-nowrap mb-1'])[1]//h5")).getText();		
		Thread.sleep(2000);
		String COGS=driver.findElement(By.xpath("//a[@href='#!/PI_COGS_Summary']//div[@class='card widget-hover mb-0 border-t-grey']//div[@class='card-body py-0 px-3 radial-progress-card']//div//div[@class='sale-details text-nowrap mb-1']//h5")).getText();			
		Thread.sleep(2000);
		String StaffCost=driver.findElement(By.xpath("//a[@href='#!/PI_Staff_Summary']//div[@class='card widget-hover mb-0 border-t-grey']//div[@class='card-body py-0 px-3 radial-progress-card']//div//div[@class='sale-details text-nowrap mb-1']//h5")).getText();
		Thread.sleep(2000);
		String Profit=driver.findElement(By.xpath("//a[@href='#!/PI_Weekly_P_L']//div[@class='card widget-hover mb-0 border-t-grey']//div[@class='card-body py-0 px-3 radial-progress-card']//div//div[@class='sale-details text-nowrap mb-1']//h5")).getText();		
		Thread.sleep(2000);
		System.out.println("The Sales is "+Sales);
		System.out.println("The COGS is "+COGS);
		System.out.println("The StaffCost is "+StaffCost);
		System.out.println("The Profit is "+Profit);

		Actions actions = new Actions(driver);
		
		
		
		
		
		js.executeScript("window.scrollBy(0,550)");//350
		//Thread.sleep(4000);
		Thread.sleep(2000);

//****************************** Annual Sales Graph *******************
		// WebElement element = driver.findElement(By.cssSelector("g.apexcharts-grid:nth-child(3)"));
		System.out.println("*********  Annual Sales  *********");
		 WebElement element = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[5]"));

	       // Thread.sleep(3000);        
	        Thread.sleep(2000);
	        actions.moveToElement(element).click().build().perform();//370,y->348.....working 100%fine
	       // actions.moveToElement(element).contextClick().build().perform();//370,y->348....also working.
	       // Thread.sleep(3000);
	        Thread.sleep(2000);
	        System.out.println("dododo");
	   
	        
	        
	      //  actions.moveByOffset(-110, 10).contextClick().build().perform();//370,y->348
	        actions.moveByOffset(-360, 10).click().build().perform();//370,y->348
	        Thread.sleep(2000);
        
	        for(int i=1;i<13;i++) {
    
				
//	        	 Thread.sleep(1000);
//			     actions.moveByOffset(20, 0).click().build().perform();//370,y->348
				//date
				Thread.sleep(500);
				System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[5]")).getText());
				//cy
				Thread.sleep(500);
				System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-y-group'])[5]")).getText());
				//LY
				Thread.sleep(500);
				System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-y-group'])[6]")).getText());
		//	
				System.out.println("adi");
//				
				
				 Thread.sleep(1000);
			     actions.moveByOffset(65, 0).click().build().perform();//370,y->348
	        
	        }	
	        
	        
      
	        
	      
	        
	        // 	*********************** COVERS graph **************
	        
			System.out.println("********* C O V E R S  *********");

			 WebElement element2 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[6]"));
			 Thread.sleep(3000);
		        actions.moveToElement(element2).click().build().perform();
	        
		        Thread.sleep(3000);     
		        actions.moveByOffset(-360, 10).click().build().perform();//370,y->348
		        Thread.sleep(2000);
	      
		        for(int i=1;i<13;i++) {
				
//		        	 Thread.sleep(1000);
//				     actions.moveByOffset(20, 0).click().build().perform();//370,y->348
					//date
					Thread.sleep(500);
					System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[6]")).getText());
					//cy
					Thread.sleep(500);
					System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-y-group'])[7]")).getText());
					//LY
					Thread.sleep(500);
					System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-y-group'])[8]")).getText());
			//	
					System.out.println("adi");
//					
					
					 Thread.sleep(1000);
				     actions.moveByOffset(65, 0).click().build().perform();//370,y->348
		        
		        }	
    
    //*****************   Spend Per Head Graph   *****************
		   System.out.println(" ***************** this is for Spend Per Head Graph *****************");
    
		   WebElement element3 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[7]"));

				
		        Thread.sleep(2000);
		        actions.moveToElement(element3).click().build().perform();
		
		        Thread.sleep(3000);
		        actions.moveByOffset(-310, 10).click().build().perform();//370,y->348
		        
		        // because error in spend per head graph after clicking mon,values are not displaying
		        // tryied click, contextClick, doubleClick. 
		        // Even tryied reverse from mondat to tuesday(value shown) then reverse monday(but only for
		        //  monday is not shown in ****** WITHOUT MAXIMIZE  *******)
		        Thread.sleep(3000);
		        actions.moveByOffset(0, 0).doubleClick().build().perform();//370,y->348
		        Thread.sleep(300);
		        actions.moveByOffset(5, 0).doubleClick().build().perform();//370,y->348
		        Thread.sleep(300);
		        actions.moveByOffset(5, 0).doubleClick().build().perform();//370,y->348

		        
		        
		        for(int i=1;i<9;i++) {
		        	
//			        Thread.sleep(350);         //i<8
//			        actions.moveByOffset(80, 0).click().build().perform();
			      
					
		        	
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
    
    
    
		//  ***************** Sales By Category   *****************
        System.out.println(" ***************** this is for Sales By Category *****************");

		 // WebElement element4 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[8]"));

        System.out.println("*** for WTD  ***");
		  Thread.sleep(750);
		  List<WebElement> element5=driver.findElements(By.xpath("(//*[name()='g'][@class=\"apexcharts-series\"])[14]//*[name()='path']"));
    for(WebElement ad : element5 ) {
    	String value=ad.getAttribute("val");
    	System.out.println("Value: " + value);
    }
		    
		    
		    System.out.println("*** for Average 4 weeks  ***");
			  Thread.sleep(750);
			  List<WebElement> element6=driver.findElements(By.xpath("(//*[name()='g'][@class=\"apexcharts-series\"])[15]//*[name()='path']"));
		for(WebElement ad : element6 ) {
			String value=ad.getAttribute("val");
			System.out.println("Value: " + value);
		}
		
		
		System.out.println("*** for Average 13 weeks  ***");
		Thread.sleep(750);
		List<WebElement> element7=driver.findElements(By.xpath("(//*[name()='g'][@class=\"apexcharts-series\"])[16]//*[name()='path']"));
		for(WebElement ad : element7 ) {
		String value=ad.getAttribute("val");
		System.out.println("Value: " + value);
		}
		
		
		System.out.println("*** for Average 52 weeks  ***");
		Thread.sleep(750);
		List<WebElement> element8=driver.findElements(By.xpath("(//*[name()='g'][@class=\"apexcharts-series\"])[17]//*[name()='path']"));
		for(WebElement ad : element8 ) {
		String value=ad.getAttribute("val");
		System.out.println("Value: " + value);
		}


    
    
    
    /*
     
The Sales is 231,692
The COGS is 67,798
The StaffCost is 23,922
The Profit is 139,972
*********  Annual Sales  *********
dododo
Jan
CY: 904,117
LY: 774,486
adi
Feb
CY: 873,202
LY: 812,865
adi
Mar
CY: 780,862
LY: 732,737
adi
Apr
CY: 231,590
LY: 803,641
adi
May
CY: 0
LY: 939,223
adi
Jun
CY: 0
LY: 963,738
adi
Jul
CY: 0
LY: 1,003,746
adi
Aug
CY: 0
LY: 1,088,000
adi
Sep
CY: 0
LY: 931,489
adi
Oct
CY: 0
LY: 1,021,079
adi
Nov
CY: 0
LY: 1,044,090
adi
Dec
CY: 0
LY: 870,584
adi
********* C O V E R S  *********
Jan
CY: 47,758
LY: 43,615
adi
Feb
CY: 48,198
LY: 45,442
adi
Mar
CY: 37,284
LY: 45,499
adi
Apr
CY: 7,982
LY: 47,118
adi
May
CY: 0
LY: 53,310
adi
Jun
CY: 0
LY: 53,904
adi
Jul
CY: 0
LY: 54,256
adi
Aug
CY: 0
LY: 56,356
adi
Sep
CY: 0
LY: 52,715
adi
Oct
CY: 0
LY: 57,099
adi
Nov
CY: 0
LY: 54,913
adi
Dec
CY: 0
LY: 53,792
adi
 ***************** this is for Spend Per Head Graph *****************
Thu
SPH: 40
Avg 4 Weeks: 32
Avg 13 Weeks: 27
Avg 26 Weeks: 24
Avg 52 Weeks: 23
adi
Tue
SPH: 37
Avg 4 Weeks: 30
Avg 13 Weeks: 26
Avg 26 Weeks: 23
Avg 52 Weeks: 22
adi
Wed
SPH: 40
Avg 4 Weeks: 33
Avg 13 Weeks: 27
Avg 26 Weeks: 23
Avg 52 Weeks: 23
adi
Wed
SPH: 40
Avg 4 Weeks: 33
Avg 13 Weeks: 27
Avg 26 Weeks: 23
Avg 52 Weeks: 23
adi
Thu
SPH: 40
Avg 4 Weeks: 32
Avg 13 Weeks: 27
Avg 26 Weeks: 24
Avg 52 Weeks: 23
adi
Fri
SPH: 37
Avg 4 Weeks: 31
Avg 13 Weeks: 25
Avg 26 Weeks: 23
Avg 52 Weeks: 22
adi
Sat
SPH: 26
Avg 4 Weeks: 24
Avg 13 Weeks: 21
Avg 26 Weeks: 20
Avg 52 Weeks: 20
adi
Sun
SPH: 29
Avg 4 Weeks: 25
Avg 13 Weeks: 21
Avg 26 Weeks: 21
Avg 52 Weeks: 20
adi
 ***************** this is for Sales By Category *****************
*** for WTD  ***
Value: 194939
Value: 31568
Value: 2725
Value: 2931
Value: -470
*** for Average 4 weeks  ***
Value: 143548
Value: 20663
Value: 3580
Value: 3349
Value: 629
*** for Average 13 weeks  ***
Value: 172167
Value: 26891
Value: 2482
Value: 5021
Value: 785
*** for Average 52 weeks  ***
Value: 181514
Value: 32669
Value: 1023
Value: 4732
Value: 809
 
     
     */
	
	
	
	
	
	
	
	
	
	}
}
