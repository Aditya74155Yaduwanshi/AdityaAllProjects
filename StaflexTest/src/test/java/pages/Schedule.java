package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;

import browser.Browser;
import locators.Locators;

public class Schedule extends Browser {
	static JavascriptExecutor js = (JavascriptExecutor) driver;
	static Actions action=new Actions(driver);
	public static void clickOnScheduleTab() throws InterruptedException
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].click();", Locators.clickOnScheduleTab());
		Thread.sleep(2500);

	}
	
	public static void searchEmployeeForSchedule(String Employee) throws InterruptedException
	{
		 Actions action=new Actions(driver);
	    Locators.searchEmployeeForSchedule().sendKeys(Employee);;
		Thread.sleep(1000);
		action.sendKeys(Keys.ENTER).build().perform();
		Thread.sleep(3000);

	}
	
	public static void clickEmployeeSchedulePlusIcon() throws InterruptedException
	{		JavascriptExecutor js = (JavascriptExecutor) driver;

	    js.executeScript("arguments[0].click();", Locators.clickEmployeeSchedulePlusIcon());
		Thread.sleep(2000);

	}
	
	public static void schedulePageClearDatePicker() throws InterruptedException
	{
	    Locators.schedulePageClearDatePicker().clear();;
		Thread.sleep(2000);

	}
	
	public static void schedulePageSendEmployeeScheduleDate(String ScheduleDate) throws InterruptedException
	{		 Actions action=new Actions(driver);

	    Locators.schedulePageSendEmployeeScheduleDate().sendKeys(ScheduleDate);;
		action.sendKeys(Keys.ENTER).build().perform();
		Thread.sleep(1000);

	}
	
	public static void schedulePageClickTemplateDropdown() throws InterruptedException
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].click();", Locators.schedulePageClickTemplateDropdown());
		Thread.sleep(1000);

	}
	
	public static void schedulePageSelectTemplate(String ScheduleTemplate) throws InterruptedException
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].click();", Locators.schedulePageSelectTemplate(ScheduleTemplate));
		Thread.sleep(500);

	}
	
	public static void schedulePageClickCommentsTextfield(String ScheduleComments) throws InterruptedException
	{
	    Locators.schedulePageClickCommentsTextfield().sendKeys(ScheduleComments);;
		Thread.sleep(1000);

	}
	
	public static void schedulePageClickRefreshButton() throws InterruptedException
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].click();", Locators.schedulePageClickRefreshButton());
		Thread.sleep(2000);

	}
	
	public static String schedulePageGetTotalCosts() throws InterruptedException
	{
	    String TotalCost=Locators.schedulePageGetTotalCosts().getText();
		Thread.sleep(1000);
		return TotalCost;
	}
	public static String schedulePageGetTotalDuration() throws InterruptedException
	{
	    String TotalCost=Locators.schedulePageGetTotalDuration().getText();
		Thread.sleep(1000);
		return TotalCost;
	}
	
	public static void schedulePageClickSaveButton() throws InterruptedException
	{
		Actions action=new Actions(driver);
	    action.click(Locators.schedulePageClickSaveButton()).build().perform();
		Thread.sleep(1000);

	}
	
	public static int returnTotalHoursInMin(String Duration) {
		
//		String timeText = "12 hours 0 mins";
		String timeText = "1 hour 0 mins";
		
        // Split the string
        String[] parts = timeText.split(" ");

        // Extract hours and minutes
        int hours = Integer.parseInt(parts[0]);
        int minutes = Integer.parseInt(parts[2]);

        // Convert to total minutes
        int totalMinutes = (hours * 60) + minutes;

        System.out.println("Total minutes: " + totalMinutes);
        return totalMinutes;
	
	}
	
	
}
