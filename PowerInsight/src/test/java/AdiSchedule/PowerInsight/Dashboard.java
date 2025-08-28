package AdiSchedule.PowerInsight;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.openqa.selenium.interactions.Actions;

public class Dashboard {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				"C:\\\\Users\\\\Wenodo\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");	WebDriver driver=new ChromeDriver();
	driver.get("https://app.wenodo.com");
	driver.manage().window().maximize();
	driver.findElement(By.xpath("(//input[@placeholder='E-mail Address'])[1]"))
	.sendKeys("dashboard@farmgirl.com");//robert@anderson.com  //aditya@momo.com//andrejs@eidnd.com//geraldine@wiltonsholdings.com
	driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("demo123"); //Demo@123//demo123
	Thread.sleep(500);
	driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
	Thread.sleep(5000);
	
		
		JavascriptExecutor js =(JavascriptExecutor)driver;
	    WebElement ele451 =driver.findElement(By.xpath("(//div[@id='25']//div[1])[1]"));
	    js.executeScript("arguments[0].click()", ele451);
	
		Thread.sleep(5000);
		
		
		
		
		
		
		
//		List<WebElement> points = driver.findElements(By.cssSelector(".apexcharts-series path"));
//		for (WebElement point : points) {
//		    System.out.println(point.getAttribute("d")); // Path data of the line
//		}

		
		
		
		
		
		
		
		
		System.out.println(driver.findElement(By.xpath("(//div[@class='sale-details text-nowrap mb-1'])[1]//h5")).getText());
		
		
		Thread.sleep(2000);
		System.out.println(driver.findElement(By.xpath("//a[@href='#!/PI_COGS_Summary']//div[@class='card widget-hover mb-0 border-t-grey']//div[@class='card-body py-0 px-3 radial-progress-card']//div//div[@class='sale-details text-nowrap mb-1']//h5")).getText());
		
		
		Thread.sleep(2000);
		System.out.println(driver.findElement(By.xpath("//a[@href='#!/PI_Weekly_P_L']//div[@class='card widget-hover mb-0 border-t-grey']//div[@class='card-body py-0 px-3 radial-progress-card']//div//div[@class='sale-details text-nowrap mb-1']//h5")).getText());
		
		
		Thread.sleep(2000);
		System.out.println(driver.findElement(By.xpath("//a[@href='#!/PI_Staff_Summary']//div[@class='card widget-hover mb-0 border-t-grey']//div[@class='card-body py-0 px-3 radial-progress-card']//div//div[@class='sale-details text-nowrap mb-1']//h5")).getText());
			
		Thread.sleep(2000);
		
		
		
		//Co-ordinate of Annual sales
		//Thread.sleep(2000);
		js.executeScript("window.scrollBy(0,350)");
		Thread.sleep(4000);
		Actions act=new Actions(driver);
		//act.moveByOffset(0, 0).contextClick().build().perform();

		
		
		
		
		
		
//		 // Find the element
//        WebElement element = driver.findElement(By.xpath("//h5[normalize-space()='56,696']")); // Change locator as needed
//
//        // Get X and Y offset of the element
//        Point elementLocation = element.getLocation();
//        int xOffset = elementLocation.getX();
//        int yOffset = elementLocation.getY();
//
//        System.out.println("Element X Offset: " + xOffset);//328
//        System.out.println("Element Y Offset: " + yOffset);//265
//		
		
		
		
		
		
		
		
		
		
//	
//
//		        // Get window size
//		        Dimension screenSize = driver.manage().window().getSize();
//		        int windowWidth = screenSize.getWidth();
//		        int windowHeight = screenSize.getHeight();
//
//		        // Calculate offset values (center of screen)
//		        int xOffset = windowWidth / 2;
//		        int yOffset = windowHeight / 2;
//
//		        System.out.println("Offset Values -> X: " + xOffset + ", Y: " + yOffset);
//
//		        // Create Actions class instance
//		        Actions actions = new Actions(driver);
//
//		        // Move the mouse to the center of the screen
//		    //   actions.moveByOffset(365, yOffset).contextClick().build().perform();
//
//		        Thread.sleep(3000);
//		        actions.moveByOffset(560, yOffset).contextClick().build().perform();//370,y->348//last560
////		        Thread.sleep(3000);
////		        actions.moveByOffset(5, 0).build().perform();//370,y->348
////		        Thread.sleep(3000);
////		        actions.moveByOffset(5, 0).build().perform();//370,y->348  
////		        Thread.sleep(3000);
////		        actions.moveByOffset(5, 0).build().perform();//370,y->348 
////		        Thread.sleep(3000);
////		        actions.moveByOffset(5, 0).build().perform();//370,y->348//may
////		        Thread.sleep(3000); 
////		        actions.moveByOffset(5, 0).build().perform();//370,y->348//june
////		      

		
//		
		
		
		
		
		
		
		
		
		
		
		
		//Annual Sales
		for(int i=1;i<5;i++) {
		Thread.sleep(4000);
		
		Actions actions = new Actions(driver);
        Thread.sleep(2000);
        int xoffset=370;
        int yoffset=348;
        actions.moveByOffset(xoffset, yoffset).click().build().perform();//370,y->348


		//date
		Thread.sleep(500);
		System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-title'])[5]")).getText());
		//cy
		Thread.sleep(500);
		System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-y-group'])[5]")).getText());
		//LY
		Thread.sleep(500);
		System.out.println(driver.findElement(By.xpath("(//div[@class='apexcharts-tooltip-y-group'])[6]")).getText());
	
		System.out.println("adi");
		}	
	
	
	/*
	 	10,121
		47,721
		734
		Jan
		CY: 182,734
		LY: 157,878
		adi
	 */
	
	
	
	
	
	
	
	}

}
