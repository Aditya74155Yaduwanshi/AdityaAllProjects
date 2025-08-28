package COVERS;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class first extends UtilityComponentCOVERS{
	  public first(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) throws InterruptedException {
	      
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

		    
		   first fs=new first(driver);
		   //move till covers
		    fs.performClickOnWebelement("(//a[@class='sidebar-link sidebar-title'])[1]");
		    fs.waitForElementToAppear(1200);
		    fs.performClickOnWebelement("//li[20]//ul[1]//a[normalize-space()='Covers']");
		    fs.waitForElementToAppear(1500);
		    fs.performClickOnWebelement("//i[@class='fa-regular fa-expand-wide']");
		    fs.waitForElementToAppear(2000);
		    
		    
		    //select filter.
		    fs.performClickOnWebelement("//a[@title='Filter']");
		    fs.waitForElementToAppear(2000);
		    
		    //set site and date range
		    fs.performClickOnWebelement("//div[@class='mb-3']//a[@class='text-limitations cursor-pointer']//span[@id='select_label']");
		    fs.waitForElementToAppear(1500);
		    fs.performClickOnWebelement("//li[@class='dropdown w-100 show']//ul[@id='divNewNotifications']//span[@class='fs-12'][1]");
		    fs.waitForElementToAppear(1500);
		    String sitename="WILTONS";
		  
		    fs.performClickOnWebelement("//li[@class='dropdown w-100 show']//ul[@id='divNewNotifications']//span[normalize-space()='"+sitename+"']");
		    fs.waitForElementToAppear(1500);
		    fs.performClickOnWebelement("//li[@class='dropdown w-100 show']//button[@class='btn btn-xs btn-primary'][normalize-space()='Apply']");
		    fs.waitForElementToAppear(1500);
		    
		    Actions act=new Actions(driver);
		    WebElement adi=driver.findElement(By.xpath("//div[@class='modal-content']//input[@class='form-control week-picker-copy']"));
		    act.click(adi).build().perform();
		    // fs.performClickOnWebelement("//div[@class='modal-content']//input[@class='form-control week-picker-copy']");
		    fs.waitForElementToAppear(2000);
		    fs.performClickOnWebelement("(//tr)[28]//td[4]");
		    fs.waitForElementToAppear(1500); 
		    
		    		    
		    
		    fs.performClickOnWebelement("//div[@class='modal-content']//button[normalize-space()='Close']");
		    fs.waitForElementToAppear(2500); 
		    
		    //graphs
		    WebElement element = driver.findElement(By.xpath("(//*[name()='g'][@class='apexcharts-inner apexcharts-graphical'])[1]"));

			 // Get X and Y coordinates
		        Point location = element.getLocation();
		        int x = location.getX(); // X offset
		        int y = location.getY(); // Y offset

		        // Print coordinates
		        System.out.println("X coordinate: " + x);//365
		        System.out.println("Y coordinate: " + y);//641
		    
		    
		        Thread.sleep(3000);
		        act.moveToElement(element).click().build().perform();
		        
		        
		        
		        
		        /*
		         *  to check that its click in the centre of the graph and its working as expected.
		         X coordinate: 168
				 Y coordinate: 354
		         */
}
}