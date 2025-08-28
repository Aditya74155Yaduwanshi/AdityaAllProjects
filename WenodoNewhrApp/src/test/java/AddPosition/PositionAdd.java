package AddPosition;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import Feeds.CompleteFeeds;
import io.github.bonigarcia.wdm.WebDriverManager;

public class PositionAdd {
	public static void main(String[] args) throws InterruptedException {

		for (int i = 2; i <= 2; i++) {
			try {

				WebDriverManager.chromedriver().setup();
				WebDriver driver = new ChromeDriver();
				driver.get("https://testing.wenodo.com");
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				driver.manage().window().maximize();	
				CompleteFeeds mn=new CompleteFeeds(driver);
				JavascriptExecutor js = (JavascriptExecutor) driver;			
				driver.findElement(By.xpath("(//input[@placeholder='E-mail Address'])[1]"))
				.sendKeys("sophie@wiltonsholdings.com");
				driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("Test123");
				Thread.sleep(500);
				driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
				mn.waitForElementToAppear(3500);
				driver.findElement(By.xpath("//*[@id=\"24\"]/div[2]/a/span")).click();
				mn.waitForElementToAppear(3000);

				driver.findElement(By.xpath("//body/div[@id='pageWrapper']/div[@class='page-header']/div[@class='h"
						+ "eader-wrapper row']/div[@class='nav-right col-x"
						+ "xl-2 col-xl-2 col-md-2 col-2 p-0 ms-auto desktop-view']/ul[@class='nav-menus']/li[1]"))
						.click();
				Thread.sleep(750);
				driver.findElement(By.xpath("//a[@class='sidebar-link sidebar-title']")).click();
				Thread.sleep(750);

				driver.findElement(By.xpath("(//a[normalize-space()='General'])[1]")).click();

				Thread.sleep(750);
	
				js.executeScript("window.scrollBy(0,160)");
//				js.executeScript("window.scrollBy(0,560)");

				int longe = driver.findElements(By.xpath(
						"//form[@name=\"POSITION_FORM\"]//div[@class=\"col-xxl-3 col-md-4 col-xl-3 ng-scope\"]"))
						.size();
				System.out.println(longe);
				Thread.sleep(750);
				Actions act = new Actions(driver);
				WebElement adi = driver.findElement(By.xpath(
						"(//input[@class=\"form-control ng-pristine ng-untouched ng-valid ng-empty ng-valid-maxlength\"])[2]"));

				System.out.println(adi);
				Thread.sleep(550);
				act.sendKeys(adi, "AdiPosition" + i).build().perform();
				Thread.sleep(500);
				driver.findElement(By.xpath(
						"(//button[@ng-click=\"HRM_INS_UPD_POSITIONS(GeneralSearch,index,1)\"])"))
						.click();
				Thread.sleep(2500);
				driver.quit();

			}
			catch (Exception e) {
				System.out.println("catch adi");

				e.printStackTrace(); // */
			}
		}

	}
}
