package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.interactions.Actions;

import browser.Browser;
import locators.Locators;

public class WorkPatternPage extends Browser{
	static JavascriptExecutor js = (JavascriptExecutor) driver;
	static Actions action=new Actions(driver);
	
	public static String WorkPatternType() throws InterruptedException
	{
		String WorkPatternType=Locators.WorkPatterntype().getText();
		Thread.sleep(1000);
		return WorkPatternType;
	}
	
	public static String TotalHoursForDayOne() throws InterruptedException
	{
		String TotalHours=Locators.TotalHours().getText();
		Thread.sleep(1000);
		return TotalHours;
	}
	public static String TotalHoursForWeekOne() throws InterruptedException
	{
		String TotalHours=Locators.TotalHours().getText();
		Thread.sleep(1000);
		return TotalHours;
	}
	public static String SelectedCalender() throws InterruptedException
	{
		String SelectedCalender=Locators.SelectedCalender().getText();
		Thread.sleep(1000);
		return SelectedCalender;
	}
	
	public static String ProRateRule() throws InterruptedException
	{
		String ProRateRule=Locators.ProRateRule().getText();
		Thread.sleep(1000);
		return ProRateRule;
	}
	public static String weekMondayCheckbox() throws InterruptedException
	{
		Thread.sleep(1000);
		String Checkbox=Locators.WorkPatternMonday().getAttribute("class");
			if(Checkbox.contains("ng-pristine")) {
			    return "Checked";
			}
			else
			{
				return "Unchecked";
			}
	}
	public static String weekTuesdayCheckbox() throws InterruptedException
	{
		Thread.sleep(1000);
		String Checkbox=Locators.WorkPatternTuesday().getAttribute("class");
			if(Checkbox.contains("ng-pristine")) {
			    return "Checked";
			}
			else
			{
				return "Unchecked";
			}
	}
	public static String weekWednedayCheckbox() throws InterruptedException
	{
		Thread.sleep(1000);
		String Checkbox=Locators.WorkPatternWednesday().getAttribute("class");
			if(Checkbox.contains("ng-pristine")) {
			    return "Checked";
			}
			else
			{
				return "Unchecked";
			}
	}
	public static String weekThursdayCheckbox() throws InterruptedException
	{
		Thread.sleep(1000);
		String Checkbox=Locators.WorkPatternThursday().getAttribute("class");
			if(Checkbox.contains("ng-pristine")) {
			    return "Checked";
			}
			else
			{
				return "Unchecked";
			}
	}
	public static String weekFridayCheckbox() throws InterruptedException
	{
		Thread.sleep(1000);
		String Checkbox=Locators.WorkPatternFriday().getAttribute("class");
			if(Checkbox.contains("ng-pristine")) {
			    return "Checked";
			}
			else
			{
				return "Unchecked";
			}
	}
	public static String weekSaturdayCheckbox() throws InterruptedException
	{
		Thread.sleep(1000);
		String Checkbox=Locators.WorkPatternSaturday().getAttribute("class");
			if(Checkbox.contains("ng-pristine")) {
			    return "Checked";
			}
			else
			{
				return "Unchecked";
			}
	}
	public static String weekSundayCheckbox() throws InterruptedException
	{
		Thread.sleep(1000);
		String Checkbox=Locators.WorkPatternSunday().getAttribute("class");
			if(Checkbox.contains("ng-pristine")) {
			    return "Checked";
			}
			else
			{
				return "Unchecked";
			}
	}
	
	
	
	
	
	
//	Thread.sleep(10000);
//	String mon=driver.findElement(By.xpath("//input[@name=\"MON\"][@ng-model=\"WorkPatternsSearch[day.day]\"]")).getAttribute("class");
//	System.out.println("mon class is " + mon);
//	if(mon.contains("ng-pristine")) {
//		System.out.println("mon is checked");
//	}
//	else {
//		System.out.println("mon is unchecked");
//	}
//	String TUE=driver.findElement(By.xpath("//input[@name=\"TUE\"][@ng-model=\"WorkPatternsSearch[day.day]\"]")).getAttribute("class");
//	System.out.println("TUE class is " + TUE);
//	if(TUE.contains("ng-pristine")) {
//		System.out.println("TUE is checked");
//	}
//	else {
//		System.out.println("TUE is unchecked");
//	}
//	String SAT=driver.findElement(By.xpath("//input[@name=\"SAT\"][@ng-model=\"WorkPatternsSearch[day.day]\"]")).getAttribute("class");
//	System.out.println("SAT class is " + SAT);
//	if(SAT.contains("ng-pristine")) {
//		System.out.println("SAT is checked");
//	}
//	else {
//		System.out.println("SAT is unchecked");
//	}
//	String SUN=driver.findElement(By.xpath("//input[@name=\"SUN\"][@ng-model=\"WorkPatternsSearch[day.day]\"]")).getAttribute("class");
//	System.out.println("SUN class is " + SUN);
//	if(SUN.contains("ng-pristine")) {
//		System.out.println("SUN is checked");
//	}
//	else {
//		System.out.println("SUN is unchecked");
//	}
}
