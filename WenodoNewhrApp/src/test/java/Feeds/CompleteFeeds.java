package Feeds;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import EmployeeAddManuallyFeature.UtilityComponent;
import io.github.bonigarcia.wdm.WebDriverManager;

public class CompleteFeeds extends UtilityComponent{

	public CompleteFeeds(WebDriver driver) {
		super(driver);
	}


public static void main(String[] args) throws InterruptedException {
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
		
		//Feeds                     
//		driver.findElement(By.xpath("//li[@ng-class=\"{'active':'#!/'+'Feeds'==CURRENT_PATH,'': '#!/'+'Feeds'!=CURRENT_PATH}\"]"
//				+ "//a[normalize-space()='Feeds']")).click();
		//mn.performClickOnWebelement("//nav[@id='cssmenu']//li//a[normalize-space()='Feeds']");
	
		
		////        W O R K I N G
//		mn.waitForElementToAppear(2000);
//		mn.waitForElementToAppear(2000);
//		mn.performClickOnWebelement("//li[@ng-click=\"REDIRECTION_PAGE_Fn('EmpReports',24)\"]");
//		mn.waitForElementToAppear(3000);
//		mn.waitForElementToAppear(2000);
//		mn.waitForElementToAppear(2000);
//		mn.performClickOnWebelement("//li[@ng-click=\"REDIRECTION_PAGE_Fn('Feeds',24)\"]");
//		mn.waitForElementToAppear(3000);
//		mn.waitForElementToAppear(2000);
//		mn.waitForElementToAppear(2000);
//		mn.performClickOnWebelement("(//li[@ng-click=\"REDIRECTION_PAGE_Fn('HRM_My_Leaves',24)\"])");
//		mn.waitForElementToAppear(3000);
//		mn.waitForElementToAppear(2000);
//		mn.waitForElementToAppear(2000);
//		mn.performClickOnWebelement("//li[@ng-click=\"REDIRECTION_PAGE_Fn('HRM_Schedule',24)\"]");
//		mn.waitForElementToAppear(3000);
//		mn.waitForElementToAppear(2000);
//		mn.waitForElementToAppear(2000);
//		mn.performClickOnWebelement("//li[@ng-click=\"REDIRECTION_PAGE_Fn('Employee_List',24)\"]");
//		mn.waitForElementToAppear(3000);
//		mn.waitForElementToAppear(2000);
//		mn.waitForElementToAppear(2000);
		mn.performClickOnWebelement("//li[@ng-click=\"REDIRECTION_PAGE_Fn('Feeds',24)\"]");
		mn.waitForElementToAppear(2000);		
//		WebElement adi=    driver.findElement(By.xpath("//li[@ng-click=\"REDIRECTION_PAGE_Fn('Employee_List',24)\"]"));
//		Actions act= new Actions(driver);
//		act.click(adi);
//		act.doubleClick(adi);
//		mn.waitForElementToAppear(3000);

		
		waitForElementToAppear(3000);
		mn.performClickOnWebelement("//div[@class=\"col-xxl-auto col-xl-auto col-md-auto ms-auto \"]//button[normalize-space()='Add New']");
		mn.waitForElementToAppear(1000);
		driver.findElement(By.xpath("//input[@placeholder='Enter title']")).sendKeys("AutomationTestingFeeds 14July2025");
		mn.waitForElementToAppear(1000);
		driver.findElement(By.xpath("//button[@id='searchableFeedButton']")).click();		
		String FeedType="Announcement";  //Announcement  //Memo  //General
		mn.waitForElementToAppear(1000);
		mn.performClickOnWebelement("//ul[@id='dropdownList']//li//span[normalize-space()='"+ FeedType +"']");	
		// Sites...Departments...Positions...Employee......later when i get the Original data...
			
		mn.waitForElementToAppear(1000);
		driver.findElement(By.xpath("//textarea[@name='COMMENT']")).sendKeys("AutomationFeedsTab");		
	  	String filePath5 = System.getProperty("user.dir") + "/src/test/java/ProfilePicFolder/user image.jpg";
		mn.waitForElementToAppear(1000);
		driver.findElement(By.xpath("//input[@id='FEED_ID']")).sendKeys(filePath5);		
		mn.waitForElementToAppear(1000);
		driver.findElement(By.xpath("//button[normalize-space()='Submit'][@ng-click=\"HRM_INS_UPD_FEEDS()\"]")).click();	
		mn.waitForElementToAppear(500);
		mn.waitForElementToAppear(500);
		String PromptMessage=driver.findElement(By.xpath("//div[@class='toast-message']")).getText();
		System.out.println(PromptMessage);  
		Assert.assertEquals(PromptMessage, "Save successfully");

		
}	
}
