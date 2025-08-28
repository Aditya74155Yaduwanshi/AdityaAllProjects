package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;

import browser.Browser;
import locators.Locators;

public class Wages extends Browser{
	static JavascriptExecutor js = (JavascriptExecutor) driver;
	static Actions action=new Actions(driver);
	public static void clickWagesTab() throws InterruptedException
	{			JavascriptExecutor js = (JavascriptExecutor) driver;

	    js.executeScript("arguments[0].click();", Locators.clickWagesTab());
		Thread.sleep(2000);

	}
	public static void wagesPageClickOnPaytypedropdown() throws InterruptedException
	{			

	driver.findElement(By.xpath("(//button[@id=\"searchableEmployeeTypeButton\"])[1]")).click();
	Thread.sleep(1000);

	}
	public static void wagesPageClickOnselectedPaytypeIndropdown(String PayType) throws InterruptedException
	{			
		driver.findElement(By.xpath("(//div[@class=\"dropdown-menu w-100 show\"])//ul//li[normalize-space()='"+PayType+"']")).click();
		Thread.sleep(1000);


	}
	public static void wagesPageClickOnEditButton() throws InterruptedException
	{			JavascriptExecutor js = (JavascriptExecutor) driver;

	    js.executeScript("arguments[0].click();", Locators.wagesPageClickOnEditButton());
		Thread.sleep(1400);

	}
	public static String PayType() throws InterruptedException
	{
		String PayType =Locators.PayType().getText();
		Thread.sleep(1000);
		return PayType;
	}
	public static void wagesPageClickPayTypeField() throws InterruptedException
	{
	    Locators.wagesPageClickPayRateField().click();;
		Thread.sleep(350);

	}
	public static void wagesPageClickPayRateField() throws InterruptedException
	{
	    Locators.wagesPageClickPayRateField().click();;
		Thread.sleep(350);

	}
	public static void wagesPageSelectPayRateRate(String RateValue) throws InterruptedException
	{
	    Locators.wagesPageSendHourlyRate().sendKeys(RateValue);;
		Thread.sleep(500);

	}
	public static void wagesPageClearHourlyRateField() throws InterruptedException
	{
	    Locators.wagesPageClearHourlyRateField().clear();;
		Thread.sleep(350);

	}
	public static void wagesPageSendHourlyRate(String RateValue) throws InterruptedException
	{
	    Locators.wagesPageSendHourlyRate().sendKeys(RateValue);;
		Thread.sleep(500);

	}
	public static void wagesPageClearPensionField() throws InterruptedException
	{
	    Locators.wagesPageClearPensionField().clear();;
		Thread.sleep(350);

	}
	public static void wagesPageSendPension(String Pension) throws InterruptedException
	{
		Locators.wagesPageSendPension().sendKeys(Pension);;
		Thread.sleep(500);

	}
	public static void wagesPageClearEmployeeNIpercent() throws InterruptedException
	{
	    Locators.wagesPageClearEmployeeNIpercent().clear();;
		Thread.sleep(350);

	}
	public static void wagesPageSendEmployeeNIpercent(String EmployersNI) throws InterruptedException
	{
	    Locators.wagesPageSendEmployeeNIpercent().sendKeys(EmployersNI);;
		Thread.sleep(00);

	}
	public static void wagesPageClearHolidayAccruelPercent() throws InterruptedException
	{
	    Locators.wagesPageClearHolidayAccruelPercent().clear();;
		Thread.sleep(350);

	}
	public static void wagesPageSendHolidayAccruelPercent(String HolidayAccural) throws InterruptedException
	{
	    Locators.wagesPageSendHolidayAccruelPercent().sendKeys(HolidayAccural);;
		Thread.sleep(800);

	}

	public static void wagesPageClickWgaesSaveButton() throws InterruptedException
	{			JavascriptExecutor js = (JavascriptExecutor) driver;

	    js.executeScript("arguments[0].click();", Locators.wagesPageClickWgaesSaveButton());
		Thread.sleep(1200);

	}
	public static void wagesPageClickWagesDatePicker() throws InterruptedException
	{
		Locators.wagesPageClickWagesDatePicker().click();
	    //js.executeScript("arguments[0].click();", Locators.wagesPageClickWagesDatePicker());
	    Thread.sleep(450);

	}
	public static void wagesPageClickDatePickerMonth() throws InterruptedException
	{			JavascriptExecutor js = (JavascriptExecutor) driver;

	    js.executeScript("arguments[0].click();", Locators.wagesPageClickDatePickerMonth());
		Thread.sleep(1000);

	}
	public static void wagesPageClickDatePickerYear() throws InterruptedException
	{			JavascriptExecutor js = (JavascriptExecutor) driver;

	    js.executeScript("arguments[0].click();", Locators.wagesPageClickDatePickerYear());
		Thread.sleep(1000);

	}
	public static void wagesPageSendDatePickerYear(String year) throws InterruptedException
	{			JavascriptExecutor js = (JavascriptExecutor) driver;

	    js.executeScript("arguments[0].click();", Locators.wagesPageSendDatePickerYear(year));
		Thread.sleep(1000);

	}
	public static void wagesPageSendDatePickerMonth(String month) throws InterruptedException
	{			JavascriptExecutor js = (JavascriptExecutor) driver;

	    js.executeScript("arguments[0].click();", Locators.wagesPageSendDatePickerMonth(month));
		Thread.sleep(1000);

	}
	public static void wagesPageSendDatePickerDate(String date) throws InterruptedException
	{			JavascriptExecutor js = (JavascriptExecutor) driver;
	Actions action=new Actions(driver);
	    js.executeScript("arguments[0].click();", Locators.wagesPageSendDatePickerDate(date));
		Thread.sleep(1000);
		action.sendKeys(Keys.ENTER).build().perform();
	}
	
	public static void wagesPageSendComments(String comments) throws InterruptedException
	{
	    Locators.wagesPageSendComments().sendKeys(comments);;
		Thread.sleep(1000);

	}
	
	public static void wagesPageClickSubmitButton() throws InterruptedException
	{			JavascriptExecutor js = (JavascriptExecutor) driver;

	    js.executeScript("arguments[0].click();", Locators.wagesPageClickSubmitButton());
		Thread.sleep(2000);

	}
	
	
	
}
