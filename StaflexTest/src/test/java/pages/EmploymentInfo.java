package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.interactions.Actions;

import browser.Browser;
import locators.Locators;

public class EmploymentInfo extends Browser {
	static JavascriptExecutor js = (JavascriptExecutor) driver;
	static Actions action=new Actions(driver);	
	public static void clickEmploymentTab() throws InterruptedException
	{			JavascriptExecutor js = (JavascriptExecutor) driver;

	    js.executeScript("arguments[0].click();", Locators.clickEmploymentTab());
		Thread.sleep(2000);

	}
	public static void selectDesiredWorkPattern(String workPatternAllocate) throws InterruptedException {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		try{
			for(int i=1;i<=60;i++) {
				Thread.sleep(1800);
				driver.findElement(By.xpath("//td[@colspan=\"14\"]//button[@ng-click=\"LAZY_LOAD_HRM_GET_WORK_PATTERNS()\"]")).click();
			}
		}
		catch (Exception e) {
		}
//		Thread.sleep(1500);
		Thread.sleep(1000);
		int size=driver.findElements(By.xpath("//tr[@ng-repeat=\"_workPattern in WORK_PATTERNS_LIST\"]")).size();
		//System.out.println(size);
		for(int i=1;i<=size;i++) {
			String workPattern=driver.findElement(By.xpath("(//tr[@ng-repeat=\"_workPattern in WORK_PATTERNS_LIST\"])["+i+"]//td[1]")).getText();
			Thread.sleep(300);
			if(workPattern.equals(workPatternAllocate)) {
				System.out.println("Workpattern select in WorkPatternPage "+workPattern);
				performClickOnElement("((//tr[@ng-repeat=\"_workPattern in WORK_PATTERNS_LIST\"])["+i+"])//td[@class=\"text-center\"]//button");
				Thread.sleep(500);
				performClickOnElement("(((//tr[@ng-repeat=\"_workPattern in WORK_PATTERNS_LIST\"])["+i+"])//td[@class=\"text-center\"]//ul//li)[1]");
				Thread.sleep(500);
				break;
			}
		}
		
		
		js.executeScript("window.scrollTo(0, 0);");
		Thread.sleep(1000);

	}
	public static String workPatternAllocate() throws InterruptedException
	{
		String workPatternAllocate =Locators.workPatternAllocate().getText();
		Thread.sleep(1500);
		return workPatternAllocate;
	}
	public static void Setting() throws InterruptedException
	{			JavascriptExecutor js = (JavascriptExecutor) driver;

	    js.executeScript("arguments[0].click();", Locators.Setting());
		Thread.sleep(1800);

	}
	public static void HRbutton() throws InterruptedException
	{			JavascriptExecutor js = (JavascriptExecutor) driver;

	    js.executeScript("arguments[0].click();", Locators.HRbutton());
		Thread.sleep(1500);

	}
	public static void WorkPatternbutton() throws InterruptedException
	{			JavascriptExecutor js = (JavascriptExecutor) driver;

	    js.executeScript("arguments[0].click();", Locators.WorkPatternbutton());
		Thread.sleep(1500);

	}
	
	

	
}
