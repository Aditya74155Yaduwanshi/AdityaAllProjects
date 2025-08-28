package UzairSales;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import COVERS.UtilityComponentCOVERS;
import COVERS.first;

public class SalesSummary extends UtilityComponentCOVERS {

	public SalesSummary(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver",
				"C:\\\\Users\\\\Wenodo\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");	WebDriver driver=new ChromeDriver();
	driver.get("https://app.wenodo.com/Login/Index");
	driver.manage().window().maximize();
	driver.findElement(By.xpath("(//input[@placeholder='E-mail Address'])[1]"))
	.sendKeys("dashboard@wiltonsholdings.com");//robert@anderson.com  //aditya@momo.com//andrejs@eidnd.com//geraldine@wiltonsholdings.com
	driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("Demo@123"); //Demo@123//demo123
	Thread.sleep(500);
	driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
	Thread.sleep(4000);
	
		
		JavascriptExecutor js =(JavascriptExecutor)driver;
	    WebElement ele451 =driver.findElement(By.xpath("(//div[@id='25']//div[1])[1]"));
	    js.executeScript("arguments[0].click()", ele451);
		Thread.sleep(5000);

		
		 SalesSummary fs=new SalesSummary(driver);
		   //move till covers
		    fs.performClickOnWebelement("(//a[@class='sidebar-link sidebar-title'])[1]");
		    fs.waitForElementToAppear(2000);
		    fs.performClickOnWebelement("//li[20]//ul[1]//a[normalize-space()='Sales Summary']");
		    fs.waitForElementToAppear(2000);
		    fs.performClickOnWebelement("//i[@class='fa-regular fa-expand-wide']");
		    fs.waitForElementToAppear(2000);
		
		    
		    //fetch values----Net
		   String NetSales=  driver.findElement(By.xpath("(//div[@class='widget-content d-block'])[1]//h4")).getText();
		    fs.waitForElementToAppear(500);
		   String NetCovers=  driver.findElement(By.xpath("(//div[@class='widget-content d-block'])[2]//h4")).getText();
		    fs.waitForElementToAppear(500);
		   String NetSPH=  driver.findElement(By.xpath("(//div[@class='widget-content d-block'])[3]//h4")).getText();
		    fs.waitForElementToAppear(500);
		    String NetServiceChargeCollected=  driver.findElement(By.xpath("(//div[@class='widget-content d-block'])[4]//h4")).getText();
		    fs.waitForElementToAppear(500);
		   String NetDiscount=  driver.findElement(By.xpath("(//div[@class='widget-content d-block'])[5]//h4")).getText();
		    fs.waitForElementToAppear(500);
		   String NetVoids=  driver.findElement(By.xpath("(//div[@class='widget-content d-block'])[6]//h4")).getText();
		    fs.waitForElementToAppear(500);
		    
	
		System.out.println(" the values for Net is");
		System.out.println(NetSales);
		System.out.println(NetCovers);
		System.out.println(NetSPH);
		System.out.println(NetServiceChargeCollected);
		System.out.println(NetDiscount);
		System.out.println(NetVoids);
	 
		  Actions actions=new Actions(driver);
		  WebElement element = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-inner apexcharts-graphical'])[1]"));

			
		  // for Sales Trend Graph.
		        Thread.sleep(2000);
		        actions.moveToElement(element).click().build().perform();
		
		        
		        Thread.sleep(3000);
		        actions.moveByOffset(-100, 10).click().build().perform();//370,y->348
		        Thread.sleep(3000);
		        
		        //actions.moveByOffset(25, 0).contextClick().build().perform();//

		        System.out.println(" this is for Sales Trend Graph.");

		        for(int i=1;i<8;i++) {
		        	
//			        Thread.sleep(1000);
//			        actions.moveByOffset(34, 0).click().build().perform();
			      
					
		        	
					//date
					Thread.sleep(500);
					System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[1]")).getText());
					//current
					Thread.sleep(500);
					System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-y-group'])[1]")).getText());
					//budget
					Thread.sleep(500);
					System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-y-group'])[2]")).getText());
					//ly
					Thread.sleep(500);
					System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-y-group'])[3]")).getText());
	
					System.out.println("adi");
			
					 Thread.sleep(1000);
				     actions.moveByOffset(39, 0).click().build().perform();//370,y->348
		        
		        }
		      //  }
		        
		        
		        
		        // for Covers & Spend Trend Graph.
		        WebElement element2 = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-inner apexcharts-graphical'])[2]"));

				
		        Thread.sleep(2000);
		        actions.moveToElement(element2).click().build().perform();
		
		        
		        Thread.sleep(3000);
		        actions.moveByOffset(-105, 10).click().build().perform();//370,y->348
		        Thread.sleep(3000);
		        System.out.println(" this is for Covers & Spend Trend Graph.");
		        for(int i=1;i<8;i++) {
		        	
			        Thread.sleep(1000);
			        actions.moveByOffset(30, 0).click().build().perform();
			      
					
		        	
					//date
					Thread.sleep(500);
					System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[2]")).getText());
					//covers
					Thread.sleep(500);
					System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-y-group'])[4]")).getText());
					//SPH
					Thread.sleep(500);
					System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-y-group'])[5]")).getText());
					//LY covers
					Thread.sleep(500);
					System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-y-group'])[6]")).getText());
	
					System.out.println("adi");
//					
					
//					 Thread.sleep(1000);
//				     actions.moveByOffset(17, 0).click().build().perform();//370,y->348
		        
		        }
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        
		        

		        
		        
		        
		        
		        
		        
		        
		        
		
		
		    fs.waitForElementToAppear(1500);  
		    fs.performClickOnWebelement("//span[@class='switch-state bg-primary']");
		    fs.waitForElementToAppear(2500);
		
		
		 //fetch values----Gross
		   String GrossSales=  driver.findElement(By.xpath("(//div[@class='widget-content d-block'])[1]//h4")).getText();
		    fs.waitForElementToAppear(1000);
		   String GrossCovers=  driver.findElement(By.xpath("(//div[@class='widget-content d-block'])[2]//h4")).getText();
		    fs.waitForElementToAppear(1000);
		   String GrossSPH=  driver.findElement(By.xpath("(//div[@class='widget-content d-block'])[3]//h4")).getText();
		    fs.waitForElementToAppear(1000);
		    String GrossServiceChargeCollected=  driver.findElement(By.xpath("(//div[@class='widget-content d-block'])[4]//h4")).getText();
		    fs.waitForElementToAppear(1000);
		   String GrossDiscount=  driver.findElement(By.xpath("(//div[@class='widget-content d-block'])[5]//h4")).getText();
		    fs.waitForElementToAppear(1000);
		   String GrossVoids=  driver.findElement(By.xpath("(//div[@class='widget-content d-block'])[6]//h4")).getText();
		    fs.waitForElementToAppear(1000); 
		    
		System.out.println(" the values for Gross is");
		System.out.println(GrossSales);
		System.out.println(GrossCovers);
		System.out.println(GrossSPH);
		System.out.println(GrossServiceChargeCollected);
		System.out.println(GrossDiscount);
		System.out.println(GrossVoids);
	 
		
		
		
		
		
		
		
		
		
		
		
		
		
	/*    CONVERT STRING INTO int or double....to do mathematical calculation.
	 
		String aaa="2,535";
      String removeChar=",";
      String result = aaa.replace(String.valueOf(removeChar), "");

		int ad=Integer.parseInt(result);
		//double ad =Double.parseDouble(result); // *********** Working. so,PARSE INTO DOUBLE************
		System.out.println(aaa);
		System.out.println("String hai --> "+result);
		System.out.println("Number hai --> "+ad);
		
		String aaa2="82.2";
//	      String removeChar=",";
//	      String result = aaa.replace(String.valueOf(removeChar), "");

			//int ad2=Integer.parseInt(aaa2); not converting decimal value.
		double ad2 =Double.parseDouble(aaa2);
			System.out.println(aaa2);
			System.out.println("String hai --> "+aaa2);
			System.out.println("Decimal hai --> "+ad2);
		
			//System.out.println("Total sum of integer and double is -> "+ ad +ad2); Adi have you forgot basics.
			double adsum=ad+ad2;
			System.out.println("Total sum of integer and double is -> "+ adsum);
	
					*/
		
		
		
		
		
		
		
		
		
		
		
		/*
		 Console
the values for Net is
195,150
2,306
84.6
35,174
2,704
3,483
 this is for Sales Trend Graph.
03 Apr
Current: 37,205
Budget: 0
LY: 24,118
adi
01 Apr
Current: 33,599
Budget: 0
LY: 0
adi
02 Apr
Current: 35,422
Budget: 0
LY: 16,990
adi
03 Apr
Current: 37,205
Budget: 0
LY: 24,118
adi
04 Apr
Current: 39,325
Budget: 0
LY: 25,170
adi
05 Apr
Current: 23,035
Budget: 0
LY: 24,186
adi




adi
 this is for Covers & Spend Trend Graph.
02 Apr
Covers: 469
SPH: 76
LY Covers: 194
adi
01 Apr
Covers: 369
SPH: 91
LY Covers: 0
adi
02 Apr
Covers: 469
SPH: 76
LY Covers: 194
adi
03 Apr
Covers: 435
SPH: 86
LY Covers: 286
adi
04 Apr
Covers: 440
SPH: 89
LY Covers: 333
adi
06 Apr
Covers: 0
SPH: 0
LY Covers: 255
adi
06 Apr
Covers: 0
SPH: 0
LY Covers: 255
adi
 the values for Gross is
234,179
2,306
101.6
35,174
2,704
3,483

		 
		 
		 */

 }

}