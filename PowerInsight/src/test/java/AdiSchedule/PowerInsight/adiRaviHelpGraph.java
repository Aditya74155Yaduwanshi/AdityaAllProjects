package AdiSchedule.PowerInsight;


	import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.util.List;
	public class adiRaviHelpGraph  {
//	public class ApexChartsAutomation {
	    public static void main(String[] args) throws InterruptedException {
	      
	        System.setProperty("webdriver.chrome.driver",
					"C:\\\\Users\\\\Wenodo\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");	WebDriver driver=new ChromeDriver();
		driver.get("https://app.wenodo.com");
		driver.manage().window().maximize();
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

			    
			js.executeScript("window.scrollBy(0,350)");
			Thread.sleep(4000);
//	        Thread.sleep(2000);

			// WebElement element = driver.findElement(By.cssSelector("g.apexcharts-grid:nth-child(3)"));
			System.out.println("*********  Annual Sales  *********");
			 WebElement element = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[5]"));

			
		        Actions actions = new Actions(driver);
		        Thread.sleep(3000);
		        actions.moveToElement(element).click().build().perform();//370,y->348.....working 100%fine
		       // actions.moveToElement(element).contextClick().build().perform();//370,y->348....also working.
		        Thread.sleep(3000);
		        System.out.println("dododo");
		   
		        
		        
		      //  actions.moveByOffset(-110, 10).contextClick().build().perform();//370,y->348
		        actions.moveByOffset(-118, 10).click().build().perform();//370,y->348
		        Thread.sleep(2000);
		  //or
//		        for(int i=1;i<6;i++) {
//		        	actions.moveByOffset(-18, 0).click().build().perform();
//		        	 Thread.sleep(1000);
//		        	 System.out.println("reverse");
//		        }
//		        
		        
		        
		        
		        
		        
		        
		        
		        for(int i=1;i<13;i++) {
//			        Thread.sleep(1000);
//			        actions.moveByOffset(20, 0).click().build().perform();//370,y->348
	    		
		        
		        
		        
		        
			     
					
//		        	 Thread.sleep(1000);
//				     actions.moveByOffset(20, 0).click().build().perform();//370,y->348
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
				     actions.moveByOffset(22, 0).click().build().perform();//370,y->348
		        
		        }	
		        
		        
	/*	
	 * 
	 *         X coordinate: 365
Y coordinate: 641
dododo
Jan
CY: 182,734
LY: 157,878
adi
Feb
CY: 193,805
LY: 173,895
adi
Mar
CY: 243,757
LY: 198,170
adi
Apr
CY: 0
LY: 200,193
adi
May
CY: 0
LY: 221,522
adi
Jun
CY: 0
LY: 230,596
adi
Jul
CY: 0
LY: 229,862
adi
Aug
CY: 0
LY: 243,646
adi
Sep
CY: 0
LY: 206,708
adi
Oct
CY: 0
LY: 238,996
adi
Nov
CY: 0
LY: 223,311
adi
Dec
CY: 0
LY: 222,435
adi
		*/        
		        
		      
		        
		        // 	*********************** C O V E R S  **************
		        
				System.out.println("********* C O V E R S  *********");

				 WebElement element2 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-grid'])[6]"));
				 Thread.sleep(3000);
			        actions.moveToElement(element2).click().build().perform();
		        
			        Thread.sleep(3000);     
			        actions.moveByOffset(-118, 10).click().build().perform();//370,y->348
			        Thread.sleep(2000);
		      
			        for(int i=1;i<13;i++) {
					
//			        	 Thread.sleep(1000);
//					     actions.moveByOffset(20, 0).click().build().perform();//370,y->348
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
					     actions.moveByOffset(22, 0).click().build().perform();//370,y->348
			        
			        }	
	    
	    
	    
	    
	    
	    
	    
	/*
	 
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
Nov
CY: 0
LY: 1,044,090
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
 
	 *     
	 */
	    
	    
	    
	    
	    
	    
	    
	    
	    }
	    }
	


