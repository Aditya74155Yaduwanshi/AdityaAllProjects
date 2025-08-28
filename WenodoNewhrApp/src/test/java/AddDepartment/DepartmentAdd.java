package AddDepartment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import Feeds.CompleteFeeds;
import io.github.bonigarcia.wdm.WebDriverManager;

public class DepartmentAdd {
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

				int longe = driver.findElements(By.xpath(
				//		"//form[@name='DEPARTMENT_FORM']//div[@class=\"col-xxl-3 col-md-3 col-xl-3 ng-scope ng-enter-prepare\"]"))
						"//form[@name=\"DEPARTMENT_FORM\"]//div[@class=\"col-xxl-3 col-md-4 col-xl-3 ng-scope\"]"))
						.size();
				System.out.println(longe);
				Thread.sleep(750);
				Actions act = new Actions(driver);
				//WebElement adi = driver.findElement(By.xpath("//div[@ng-repeat='_department in DEPARTMENTS_LIST']//div//div[@class='input-group']"));
				// on 30 june 2025
				//WebElement adi = driver.findElement(By.xpath("//div[@ng-repeat='_department in DEPARTMENTS_LIST']//div//div[@class='input-group ng-hide']"));
				WebElement adi = driver.findElement(By.xpath("(//input[@class=\"form-control ng-pristine ng-untouched ng-valid ng-empty ng-valid-maxlength\"])[1]"));

				act.sendKeys(adi, "AdiTestD" + i + "").build().perform();
				Thread.sleep(750);
				int Savebutton = longe + 1;
				System.out.println(Savebutton);

				//driver.findElement(By.xpath("//div[@ng-repeat='_department in DEPARTMENTS_LIST']//div//div[@class='input-group']//button[@type='button']"))
				// on 30 june 2025
				//driver.findElement(By.xpath("//div[@ng-repeat='_department in DEPARTMENTS_LIST']//div//div[@class='input-group ng-hide']//button[@type='button']"))
				driver.findElement(By.xpath("(//button[@ng-click=\"HRM_INS_UPD_DEPARTMENTS(GeneralSearch,index,1)\"])"))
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
