package stepdefinitions;

import java.awt.HeadlessException;
import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ReusableMethods {
	static WebDriver driver;
	JavascriptExecutor js;
	Actions action;
	
	public void setup() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		js = (JavascriptExecutor) driver;
		action =new Actions(driver);
		driver.get("https://testing.wenodo.com");//https://testing.wenodo.com
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();			
	}
	
	public void login() throws InterruptedException {
		driver.findElement(By.xpath("(//input[@placeholder='E-mail Address'])[1]"))
		.sendKeys("sophie@wiltonsholdings.com");//adam@staflexx.com not valid  Ayesha@support.com
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("Test123");//Test123 //Demo@321
		Thread.sleep(500);
		driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
		Thread.sleep(3500);
	}

	public void staflexx() throws InterruptedException {
		driver.findElement(By.xpath("//*[@id=\"24\"]/div[2]/a/span")).click();
		Thread.sleep(700);
	}
	
	public void performClickOnWebelement(String xpathlocator) throws InterruptedException {
		// System.out.println("inside");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement ele451 = driver.findElement(By.xpath(xpathlocator));
		js.executeScript("arguments[0].click()", ele451);
		Thread.sleep(1000);
		// System.out.println("outside");
	}
	
	public  void waitForElementToAppear(int ms) throws InterruptedException {
		Thread.sleep(ms);
	}
	
	
	public int convertStringToMinute(String time) {
		String timeStr = time;//"18:45";
		String[] parts = timeStr.split(":");
		int hours = Integer.parseInt(parts[0]);
		int minutes = Integer.parseInt(parts[1]);
		int totalMinutes = (hours * 60) + minutes;
		//System.out.println("Total Minutes: " + totalMinutes);
		return totalMinutes ;
		}
	
	
	public String convertminIntoHoursAndMin(int totalmin) {
		int totalMinutes = totalmin;//109;
		int hours = totalMinutes / 60;
		int minutes = totalMinutes % 60;
		String result = hours + " hours " + minutes + " mins";
		//System.out.println(result);
		return result;
		}
	
	public static void startTimeCompleteFlow(String startTime, WebDriver driver) throws InterruptedException {
		String values = null;
		// String startTime="6:00";
		String[] startTimeArray = startTime.split(":");
		String startTime1st = startTimeArray[0];
		String startTime2nd = startTimeArray[1];
		int startTime1stint = Integer.parseInt(startTime1st);
		int startTime2ndint = Integer.parseInt(startTime2nd);
		HashMap<Integer, String> adi = new HashMap();
		adi.put(00, "-90 & 40");
		adi.put(01, "-30 & 40");
		adi.put(02, "30 & 40");
		adi.put(03, "100 & 40");
		adi.put(04, "-90 & 65");
		adi.put(05, "-30 & 65");
		adi.put(06, "30 & 65");
		adi.put(07, "100 & 65");
		adi.put(8, "-90 & 95");
		adi.put(9, "-30 & 95");
		adi.put(10, "30 & 95");
		adi.put(11, "100 & 95");
		adi.put(12, "-90 & 120");
		adi.put(13, "-30 & 120");
		adi.put(14, "30 & 120");
		adi.put(15, "100 & 120");
		adi.put(16, "-90 & 145");
		adi.put(17, "-30 & 145");
		adi.put(18, "30 & 145");
		adi.put(19, "100 & 145");
		adi.put(20, "-90 & 175");
		adi.put(21, "-30 & 175");
		adi.put(22, "30 & 175");
		adi.put(23, "100 & 175");
		if (adi.containsKey(startTime1stint)) {
			// System.out.println(adi.get(startTime1stint));
			values = adi.get(startTime1stint);
		}
		String[] a = values.split("&");
		String a0 = a[0].trim();
		String a1 = a[1].trim();
		int startTime1x = Integer.parseInt(a0);
		int startTime1y = Integer.parseInt(a1);
		Actions actions = new Actions(driver);
		Thread.sleep(1000);
		actions.moveByOffset(startTime1x, startTime1y).click().build().perform();
		Thread.sleep(1000);
		actions.moveByOffset(-startTime1x, -startTime1y).build().perform();
		HashMap<Integer, String> adi2 = new HashMap();
		adi2.put(00, "-90 & 40");
		adi2.put(05, "-30 & 40");
		adi2.put(10, "30 & 40");
		adi2.put(15, "100 & 40");
		adi2.put(20, "-90 & 65");
		adi2.put(25, "-30 & 65");
		adi2.put(30, "30 & 65");
		adi2.put(35, "100 & 65");
		adi2.put(40, "-90 & 95");
		adi2.put(45, "-30 & 95");
		adi2.put(50, "30 & 95");
		adi2.put(55, "100 & 95");
		if (adi2.containsKey(startTime2ndint)) {
			values = adi2.get(startTime2ndint);
		}
		String[] b = values.split("&");
		String b0 = b[0].trim();
		String b1 = b[1].trim();
		int startTime2x = Integer.parseInt(b0);
		int startTime2y = Integer.parseInt(b1);
		Thread.sleep(1000);
		actions.moveByOffset(startTime2x, startTime2y).click().build().perform();
		Thread.sleep(1000);
		actions.moveByOffset(-startTime2x, -startTime2y).build().perform();
	}
	
	public static void endTimeCompleteFlow(String startTime, WebDriver driver) throws InterruptedException {
		String values = null;
		// String startTime="6:00";
		String[] startTimeArray = startTime.split(":");
		String startTime1st = startTimeArray[0];
		String startTime2nd = startTimeArray[1];
		int startTime1stint = Integer.parseInt(startTime1st);
		int startTime2ndint = Integer.parseInt(startTime2nd);
		HashMap<Integer, String> adi = new HashMap();
		adi.put(00, "660 & 300");
		adi.put(01, "720 & 300");
		adi.put(02, "780 & 300");
		adi.put(03, "850 & 300");
		adi.put(04, "660 & 325");
		adi.put(05, "720 & 325");
		adi.put(06, "780 & 325");
		adi.put(07, "850 & 325");
		adi.put(8, "660 & 355");
		adi.put(9, "720 & 355");
		adi.put(10, "780 & 355");
		adi.put(11, "850 & 355");
		adi.put(12, "660 & 380");
		adi.put(13, "720 & 380");
		adi.put(14, "780 & 380");
		adi.put(15, "850 & 380");
		adi.put(16, "660 & 405");
		adi.put(17, "720 & 405");
		adi.put(18, "780 & 405");
		adi.put(19, "850 & 405");
		adi.put(20, "660 & 435");
		adi.put(21, "720 & 435");
		adi.put(22, "780 & 435");
		adi.put(23, "850 & 435");
		if (adi.containsKey(startTime1stint)) {
			values = adi.get(startTime1stint);
		}

		String[] a = values.split("&");
		String a0 = a[0].trim();
		String a1 = a[1].trim();
		int startTime1x = Integer.parseInt(a0);
		int startTime1y = Integer.parseInt(a1);
		Actions actions = new Actions(driver);
		Thread.sleep(1000);
		actions.moveByOffset(startTime1x, startTime1y).click().build().perform();
		Thread.sleep(1000);
		actions.moveByOffset(-startTime1x, -startTime1y).build().perform();
		HashMap<Integer, String> adi2 = new HashMap();
		adi2.put(00, "660 & 300");
		adi2.put(05, "720 & 300");
		adi2.put(10, "780 & 300");
		adi2.put(15, "850 & 300");
		adi2.put(20, "660 & 325");
		adi2.put(25, "720 & 325");
		adi2.put(30, "780 & 325");
		adi2.put(35, "850 & 325");
		adi2.put(40, "660 & 355");
		adi2.put(45, "720 & 355");
		adi2.put(50, "780 & 355");
		adi2.put(55, "850 & 355");
		if (adi2.containsKey(startTime2ndint)) {
			values = adi2.get(startTime2ndint);
		}
		String[] b = values.split("&");
		String b0 = b[0].trim();
		String b1 = b[1].trim();
		int startTime2x = Integer.parseInt(b0);
		int startTime2y = Integer.parseInt(b1);
		Thread.sleep(1000);
		actions.moveByOffset(startTime2x, startTime2y).click().build().perform();
		Thread.sleep(1000);
		actions.moveByOffset(-startTime2x, -startTime2y).build().perform();
	
	}
	
	public static String copyTextInClipbaord(String xpath) throws InterruptedException, HeadlessException, UnsupportedFlavorException, IOException {
		 
		 WebElement element = driver.findElement(By.xpath(xpath));	    
		 Actions actions = new Actions(driver);
		 JavascriptExecutor js = (JavascriptExecutor) driver;
//		 js.executeScript("window.scrollBy(0,250);");
        Thread.sleep(1000);
		 js.executeScript("arguments[0].click();", element);
        Thread.sleep(1000);
        actions.moveToElement(element).doubleClick().build().perform();
        Thread.sleep(1000);
        actions.keyDown(Keys.CONTROL).sendKeys("a").sendKeys("c").keyUp(Keys.CONTROL).build().perform();
        String copiedText = (String) Toolkit.getDefaultToolkit()
               .getSystemClipboard().getData(DataFlavor.stringFlavor);
       // System.out.println("Copied Text: " + copiedText);
        return copiedText;
	}
	
	
}