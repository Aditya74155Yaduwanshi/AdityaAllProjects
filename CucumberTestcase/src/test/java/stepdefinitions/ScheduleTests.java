package stepdefinitions;

import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;

public class ScheduleTests extends ReusableMethods {
	
	
	
    @Given("user is on login page")
    public void user_is_on_login_page() {
    	setup();
    }

    @When("user enters valid username and password")
    public void user_enters_valid_username_and_password() throws InterruptedException {
    		login();
    }
//
//    @Then("user is navigated to the home page")
//    public void user_is_navigated_to_the_home_page() throws InterruptedException {
//    	login();
//    }
//    
//@When("user enters invalid username and password")
//public void user_enters_invalid_username_and_password() {
//    // Write code here that turns the phrase above into concrete actions
//	System.out.println("invalid username and password");
//}
//@Then("error message is displayed")
//public void error_message_is_displayed() {
//    // Write code here that turns the phrase above into concrete actions
//	System.out.println("error message ");
//}

    @Then("user clicks on staflexx")
    public void user_clicks_on_staflexx() throws InterruptedException {
    	staflexx();
    }
    @Then("user redirect to Schedule page")
    public void user_redirect_to_schedule_page() throws InterruptedException {
    	waitForElementToAppear(3000); // app slow
		driver.findElement(By.xpath("//li[@ng-click=\"REDIRECTION_PAGE_Fn('HRM_Schedule',24)\"]")).click();
		waitForElementToAppear(3000);
       }
    @Then("select the desired date in which shift is already created and also published")
    public void select_the_desired_date_in_which_shift_is_already_created_and_also_published() throws InterruptedException {
    	driver.findElement(By.xpath("//input[@class=\"form-control week-picker week_range text-center\"]")).click();

		performClickOnWebelement("//input[@class=\"form-control week-picker week_range text-center\"]");
		performClickOnWebelement("(//th[@class=\"datepicker-switch\"])[1]");
		performClickOnWebelement("(//th[@class=\"datepicker-switch\"])[2]");
		String completDate="25/Jul/2025";
		String[] parts = completDate.split("/");
		String date1 = String.valueOf(Integer.parseInt(parts[0]));
		String month1 = parts[1];
		String year1 = parts[2];
		
		String year=year1;//"2025";
		performClickOnWebelement("(//td[@colspan=\"7\"])[2]//span[normalize-space()='"+year+"']");
		String month=month1;//"Jul";
		performClickOnWebelement("(//td[@colspan=\"7\"])[1]//span[normalize-space()='"+month+"']");
		String date=date1;//"8";!=08
		performClickOnWebelement("(//tbody)[1]//td[@class=\"day\"][normalize-space()='"+date+"'] | (//tbody)[1]//td[@class=\"today day\"] [normalize-space()='"+date+"']");
	
    }
    
    @Then("select the employee and future date in a current week")
    public void select_the_employee_and_future_date_in_a_current_week() throws InterruptedException {
//    	 LocalDate currentDate = LocalDate.now();
//         System.out.println("Current Date: " + currentDate);
//         String inputDate = ""+currentDate; //"2025-07-21";
//         LocalDate date = LocalDate.parse(inputDate);
//         DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM d, yyyy");
//         String formattedDate = date.format(formatter);
//         System.out.println("Formatted Date: " + formattedDate);

//    	    LocalDate today = LocalDate.now();
//          DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM d, yyyy");
//          String formattedDate = today.format(formatter);
//          System.out.println("Today's Date: " + formattedDate);
    	LocalDate today = LocalDate.now().plusDays(1);// for tomorrow date
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM d, yyyy");
        String formattedDate = today.format(formatter);
        System.out.println("Today's Date: " + formattedDate);

        DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("MMM d, yyyy");
        LocalDate date = LocalDate.parse(formattedDate, formatter1);
        DayOfWeek dayOfWeek = date.getDayOfWeek();
        String dayAbbrev = dayOfWeek.toString().substring(0, 1).toUpperCase() +
                           dayOfWeek.toString().substring(1, 3).toLowerCase();

        System.out.println(dayAbbrev); 
        
//        String Employee="Alexander Annan";
//	 	driver.findElement(By.xpath("//input[@ng-model=\"SEARCH_EMPLOYEE\"]")).sendKeys(Employee);
//		Thread.sleep(1000);
//		action.sendKeys(Keys.ENTER).build().perform();
//		Thread.sleep(2500);
//		WebElement clickEmployeeSchedulePlusIcon = driver.findElement(By.xpath("(//div[@class=\"row w-100 flex-nowrap d-flex g-0 SECONDARYGROUPBY_0\"])[1]//div[@class=\"col-xxl-auto col-xl-auto col-md-auto heading-rota text-nowrap\"]//a"));
//	    js.executeScript("arguments[0].click();", clickEmployeeSchedulePlusIcon);
//		Thread.sleep(2000);
//		WebElement schedulePageClearDatePicker = driver.findElement(By.xpath("//input[@placeholder='Select Date']"));
//		schedulePageClearDatePicker.clear();
//		String ScheduleDateExcel =formattedDate;
//		WebElement schedulePageSendEmployeeScheduleDate = driver.findElement(By.xpath("//input[@placeholder='Select Date']"));
//		schedulePageSendEmployeeScheduleDate.sendKeys(ScheduleDateExcel);;
//		action.sendKeys(Keys.ENTER).build().perform();
//		Thread.sleep(1000);
//        
      
    }   
    
    
    @Then("search for an employee and click for its shift")
    public void search_for_an_employee_and_click_for_its_shift() throws InterruptedException {
    	String Employee="Abraham Lacoudray";
	 	driver.findElement(By.xpath("//input[@ng-model=\"SEARCH_EMPLOYEE\"]")).sendKeys(Employee);
		Thread.sleep(1000);
		action.sendKeys(Keys.ENTER).build().perform();
		Thread.sleep(2500);
		
		String inputDate = "25/Jul/2025";//
	        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("dd/MMM/yyyy");//25/Jul/2025
	        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("MMM d, yyyy");//Jul 25, 2025
	        LocalDate date = LocalDate.parse(inputDate, inputFormatter);
	        String formattedDate = date.format(outputFormatter);
	        System.out.println(formattedDate);
	        
	        DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("MMM d, yyyy");
	        LocalDate date1 = LocalDate.parse(formattedDate, formatter1);
	        DayOfWeek dayOfWeek = date1.getDayOfWeek();
	        String dayAbbrev = dayOfWeek.toString().substring(0, 1).toUpperCase() +
	                           dayOfWeek.toString().substring(1, 3).toLowerCase();

	        System.out.println(dayAbbrev); 
	        
	        
	        
	        
	        
		String day=dayAbbrev;//"Fri";
		Map<String,String> map =new HashMap<String, String>();
		map.put("Mon", "0");
		map.put("Tue", "1");
		map.put("Wed", "2");
		map.put("Thu", "3");
		map.put("Fri", "4");
		map.put("Sat", "5");
		map.put("Sun", "6");
		System.out.println(map.get(day));
		String dayIn=map.get(day);
		
		driver.findElement(By.xpath("(((//div[@ng-on-drop=\"ADD_SHIFT_POPUP_Fn(3, "+dayIn+",_employeeShift, DRAGGED_SHIFT)\"])[2]//div[2])//i)[1]")).click();
		Thread.sleep(800);	
		performClickOnWebelement("//li[@ng-click=\"APPROVE_SHIFT_Fn(_day"+dayIn+"_shift_item)\"]");
		Thread.sleep(1000);	

    }
    
    @Then("user select employee and desired date in which there is a bank holiday and verify that status is displaying as expected")
    public void user_select_employee_and_desired_date_in_which_there_is_a_bank_holiday_and_verify_that_status_is_displaying_as_expected() throws InterruptedException {
    		driver.findElement(By.xpath("//input[@class=\"form-control week-picker week_range text-center\"]")).click();
    		performClickOnWebelement("//input[@class=\"form-control week-picker week_range text-center\"]");
    		performClickOnWebelement("(//th[@class=\"datepicker-switch\"])[1]");
    		performClickOnWebelement("(//th[@class=\"datepicker-switch\"])[2]");
    		String completDate="25/Aug/2025";
    		String[] parts = completDate.split("/");
    		String date1 = String.valueOf(Integer.parseInt(parts[0]));
    		String month1 = parts[1];
    		String year1 = parts[2];
    		
    		String year=year1;//"2025";
    		performClickOnWebelement("(//td[@colspan=\"7\"])[2]//span[normalize-space()='"+year+"']");
    		String month=month1;//"Jul";
    		performClickOnWebelement("(//td[@colspan=\"7\"])[1]//span[normalize-space()='"+month+"']");
    		String date=date1;//"8";!=08
    		performClickOnWebelement("(//tbody)[1]//td[@class=\"day\"][normalize-space()='"+date+"'] | (//tbody)[1]//td[@class=\"today day\"] [normalize-space()='"+date+"']");
    	 
    		Thread.sleep(700);
    		String Employee="Abraham Lacoudray";
    	 	driver.findElement(By.xpath("//input[@ng-model=\"SEARCH_EMPLOYEE\"]")).sendKeys(Employee);
    		Thread.sleep(1000);
    		action.sendKeys(Keys.ENTER).build().perform();
    		Thread.sleep(2500);
    		
    		String inputDate = completDate;
            DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("dd/MMM/yyyy");//25/Jul/2025
            DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("MMM d, yyyy");//Jul 25, 2025
            LocalDate date11 = LocalDate.parse(inputDate, inputFormatter);
            String formattedDate = date11.format(outputFormatter);
            System.out.println(formattedDate);
            
            DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("MMM d, yyyy");
            LocalDate date12 = LocalDate.parse(formattedDate, formatter1);
            DayOfWeek dayOfWeek = date12.getDayOfWeek();
            String dayAbbrev = dayOfWeek.toString().substring(0, 1).toUpperCase() +
                               dayOfWeek.toString().substring(1, 3).toLowerCase();

            System.out.println(dayAbbrev); 
                  
    	String day=dayAbbrev;//"Fri";
    	Map<String,String> map =new HashMap<String, String>();
    	map.put("Mon", "0");
    	map.put("Tue", "1");
    	map.put("Wed", "2");
    	map.put("Thu", "3");
    	map.put("Fri", "4");
    	map.put("Sat", "5");
    	map.put("Sun", "6");
    	System.out.println(map.get(day));
    	String dayIn=map.get(day);
    	
    	String bankHoliday=driver.findElement(By.xpath("(//span[@ng-show=\"!EXCEPTION_VIEW && _employeeShift.day"+dayIn+"_shift_count==0 && _employeeShift.day"+dayIn+"_IS_BANK_HOLIDAY!=0\"])[2]")).getText();
    	Thread.sleep(1000);	
    	System.out.println(bankHoliday);
    	String statusOfBank="Bank Holiday";
    	Assert.assertEquals(statusOfBank, bankHoliday);
    }
  
    @Then("the promt message is displayed you cannot approve a future date shift.")
    public void the_promt_message_is_displayed_you_cannot_approve_a_future_date_shift() {
    	//You cannot approve a future date shift
    	String promtMessage=driver.findElement(By.xpath("//div[@class=\"toast-message\"]")).getText();
    	System.out.println(promtMessage);
    	Assert.assertEquals(promtMessage.trim(), "You cannot approve a future date shift");
    }
  

	@Then("select the desired date which is higher than the termination date of an selected employee.")
	public void select_the_desired_date_which_is_higher_than_the_termination_date_of_an_selected_employee() throws InterruptedException {
		String Employee="Alina Korobeinykova";
	 	driver.findElement(By.xpath("//input[@ng-model=\"SEARCH_EMPLOYEE\"]")).sendKeys(Employee);
		Thread.sleep(1000);
		action.sendKeys(Keys.ENTER).build().perform();
		Thread.sleep(2500);
		WebElement clickEmployeeSchedulePlusIcon = driver.findElement(By.xpath("(//div[@class=\"row w-100 flex-nowrap d-flex g-0 SECONDARYGROUPBY_0\"])[1]//div[@class=\"col-xxl-auto col-xl-auto col-md-auto heading-rota text-nowrap\"]//a"));
	    js.executeScript("arguments[0].click();", clickEmployeeSchedulePlusIcon);
		Thread.sleep(2000);
		WebElement schedulePageClearDatePicker = driver.findElement(By.xpath("//input[@placeholder='Select Date']"));
		schedulePageClearDatePicker.clear();
		String ScheduleDateExcel = "Dec 8, 2025";
		WebElement schedulePageSendEmployeeScheduleDate = driver.findElement(By.xpath("//input[@placeholder='Select Date']"));
		schedulePageSendEmployeeScheduleDate.sendKeys(ScheduleDateExcel);;
		action.sendKeys(Keys.ENTER).build().perform();
		Thread.sleep(1000);
		
	}

	@Then("The prompt message is displayed regarding shift not created after termination")
	public void the_prompt_message_is_displayed_regarding_shift_not_created_after_termination() {
		 System.out.println("write now prompt message is not displays");
		    Assert.assertTrue(false);
		
	}
    
    
    
	@Then("select the desired date which is less than the hiring date of an selected employee.")
	public void select_the_desired_date_which_is_less_than_the_hiring_date_of_an_selected_employee() {
	   System.out.println("but now Date picker se month-2 ki shift nhi lga skte.");
	   Assert.assertTrue(false);
	}
	@Then("The prompt message is displayed regarding shift not created before hiring date")
	public void the_prompt_message_is_displayed_regarding_shift_not_created_before_hiring_date() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	
	
	@Then("select the employee and create a shift for a date in which shift is already created.")
	public void select_the_employee_and_create_a_shift_for_a_date_in_which_shift_is_already_created() throws InterruptedException {
		String Employee="Abraham Lacoudray";
	 	driver.findElement(By.xpath("//input[@ng-model=\"SEARCH_EMPLOYEE\"]")).sendKeys(Employee);
		Thread.sleep(1000);
		action.sendKeys(Keys.ENTER).build().perform();
		Thread.sleep(2500);
		WebElement clickEmployeeSchedulePlusIcon = driver.findElement(By.xpath("(//div[@class=\"row w-100 flex-nowrap d-flex g-0 SECONDARYGROUPBY_0\"])[1]//div[@class=\"col-xxl-auto col-xl-auto col-md-auto heading-rota text-nowrap\"]//a"));
	    js.executeScript("arguments[0].click();", clickEmployeeSchedulePlusIcon);
		Thread.sleep(2000);
		WebElement schedulePageClearDatePicker = driver.findElement(By.xpath("//input[@placeholder='Select Date']"));
		schedulePageClearDatePicker.clear();
		String ScheduleDateExcel = "Dec 8, 2025";
		WebElement schedulePageSendEmployeeScheduleDate = driver.findElement(By.xpath("//input[@placeholder='Select Date']"));
		schedulePageSendEmployeeScheduleDate.sendKeys(ScheduleDateExcel);;
		action.sendKeys(Keys.ENTER).build().perform();
		Thread.sleep(1000);

	}
	@Then("fill the details and click on save")
	public void fill_the_details_and_click_on_save() throws InterruptedException {
		WebElement schedulePageClickTemplateDropdown = driver.findElement(By.xpath("(//a[contains(@ng-class,\"{'disabled':VIEW_MODE}\")])[4]//span[@class=\"select-label\"][@id=\"select_label\"]"));
		js.executeScript("arguments[0].click();",schedulePageClickTemplateDropdown);
		Thread.sleep(1000);
		String Template = "Office 1";
		WebElement schedulePageSelectTemplate = driver.findElement(By.xpath("//li[contains(@class,'dropdown w-100 show')]//ul[@id='divNewNotifications']//li//span[normalize-space()='"+ Template + "']"));
		js.executeScript("arguments[0].click();", schedulePageSelectTemplate);
		Thread.sleep(500);
		WebElement schedulePageClickSaveButton = driver.findElement(By.xpath("//button[contains(@class,'btn btn-primary my-2 ng-binding')][normalize-space()='Save']"));
		action.click(schedulePageClickSaveButton).build().perform();
		Thread.sleep(1000);
		
	}
	


	@Then("the message is displayed that the following employees have an overlapping shift.")
	public void the_message_is_displayed_that_the_following_employees_have_an_overlapping_shift() {
		String OverlappingMessage=driver.findElement(By.xpath("(//h6[@class=\"text-center pb-2 fw-500\"])[1]")).getText();
	    Assert.assertEquals(OverlappingMessage.trim(), "The following employees have an overlapping shift.");
	    System.out.println(OverlappingMessage);
	}


	@Then("user select employee and desired date in which he applied the leave and check that the leave status is displaying as expected")
	public void user_select_employee_and_desired_date_in_which_he_applied_the_leave_and_check_that_the_leave_status_is_displaying_as_expected() throws InterruptedException {
		driver.findElement(By.xpath("//input[@class=\"form-control week-picker week_range text-center\"]")).click();
		performClickOnWebelement("//input[@class=\"form-control week-picker week_range text-center\"]");
		performClickOnWebelement("(//th[@class=\"datepicker-switch\"])[1]");
		performClickOnWebelement("(//th[@class=\"datepicker-switch\"])[2]");
		String completDate="24/Jul/2025";
		String[] parts = completDate.split("/");
		String date1 = String.valueOf(Integer.parseInt(parts[0]));
		String month1 = parts[1];
		String year1 = parts[2];
		
		String year=year1;//"2025";
		performClickOnWebelement("(//td[@colspan=\"7\"])[2]//span[normalize-space()='"+year+"']");
		String month=month1;//"Jul";
		performClickOnWebelement("(//td[@colspan=\"7\"])[1]//span[normalize-space()='"+month+"']");
		String date=date1;//"8";!=08
		performClickOnWebelement("(//tbody)[1]//td[@class=\"day\"][normalize-space()='"+date+"'] | (//tbody)[1]//td[@class=\"today day\"] [normalize-space()='"+date+"']");
	 
		Thread.sleep(700);
		String Employee="Abraham Lacoudray";
	 	driver.findElement(By.xpath("//input[@ng-model=\"SEARCH_EMPLOYEE\"]")).sendKeys(Employee);
		Thread.sleep(1000);
		action.sendKeys(Keys.ENTER).build().perform();
		Thread.sleep(2500);
		
		String inputDate = completDate;
        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("dd/MMM/yyyy");//25/Jul/2025
        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("MMM d, yyyy");//Jul 25, 2025
        LocalDate date11 = LocalDate.parse(inputDate, inputFormatter);
        String formattedDate = date11.format(outputFormatter);
        System.out.println(formattedDate);
        
        DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("MMM d, yyyy");
        LocalDate date12 = LocalDate.parse(formattedDate, formatter1);
        DayOfWeek dayOfWeek = date12.getDayOfWeek();
        String dayAbbrev = dayOfWeek.toString().substring(0, 1).toUpperCase() +
                           dayOfWeek.toString().substring(1, 3).toLowerCase();

        System.out.println(dayAbbrev); 
              
	String day=dayAbbrev;//"Fri";
	Map<String,String> map =new HashMap<String, String>();
	map.put("Mon", "0");
	map.put("Tue", "1");
	map.put("Wed", "2");
	map.put("Thu", "3");
	map.put("Fri", "4");
	map.put("Sat", "5");
	map.put("Sun", "6");
	System.out.println(map.get(day));
	String dayIn=map.get(day);
	
	String leaveStatus=driver.findElement(By.xpath("(//span[@ng-show=\"!EXCEPTION_VIEW && _employeeShift.day"+dayIn+"_shift_count==0 && _employeeShift.day"+dayIn+"_IS_ON_LEAVE!=0\"])[2]")).getText();
	Thread.sleep(1000);	
	System.out.println(leaveStatus);
	String appliedLeave="Maternity Leave";
	Assert.assertEquals(appliedLeave, leaveStatus);
	}


@Given("User successfully login into Staflexx with valid access (show wage = ON)")
public void user_successfully_login_into_staflexx_with_valid_access_show_wage_on() throws InterruptedException {
	setup();
	login();
	staflexx();
}
@Given("is on Schedule Page.")
public void is_on_schedule_page() throws InterruptedException {
	waitForElementToAppear(3000); // app slow
	driver.findElement(By.xpath("//li[@ng-click=\"REDIRECTION_PAGE_Fn('HRM_Schedule',24)\"]")).click();
	waitForElementToAppear(3000);
}
@Then("User should be able to see shifts of searched employee")
public void user_should_be_able_to_see_shifts_of_searched_employee() throws InterruptedException {
	driver.findElement(By.xpath("//input[@class=\"form-control week-picker week_range text-center\"]")).click();
	performClickOnWebelement("//input[@class=\"form-control week-picker week_range text-center\"]");
	performClickOnWebelement("(//th[@class=\"datepicker-switch\"])[1]");
	performClickOnWebelement("(//th[@class=\"datepicker-switch\"])[2]");
	String completDate="24/Jul/2025";//"8/Jul/2025";
	String[] parts = completDate.split("/");
	String date1 = String.valueOf(Integer.parseInt(parts[0]));
	String month1 = parts[1];
	String year1 = parts[2];
	
	String year=year1;//"2025";
	performClickOnWebelement("(//td[@colspan=\"7\"])[2]//span[normalize-space()='"+year+"']");
	String month=month1;//"Jul";
	performClickOnWebelement("(//td[@colspan=\"7\"])[1]//span[normalize-space()='"+month+"']");
	String date=date1;//"8";!=08
	performClickOnWebelement("(//tbody)[1]//td[@class=\"day\"][normalize-space()='"+date+"'] | (//tbody)[1]//td[@class=\"today day\"] [normalize-space()='"+date+"']");
 
	Thread.sleep(700);
	String Employee="Aaliyah Automation Hegde";
 	driver.findElement(By.xpath("//input[@ng-model=\"SEARCH_EMPLOYEE\"]")).sendKeys(Employee);
	Thread.sleep(1000);
	action.sendKeys(Keys.ENTER).build().perform();
	Thread.sleep(2500);
}
@Then("the row total should display sum of scheduled wage cost.")
public void the_row_total_should_display_sum_of_scheduled_wage_cost() throws InterruptedException {
    double totalrowSum=0;
    boolean flag=false;
	int size=driver.findElements(By.xpath("//a[@class=\"schedule_dropdown HIDEINPDF\"]//i[@class=\"fa-solid fa-ellipsis-vertical\"]")).size();
	for(int i=1;i<=size;i++) {	
	performClickOnWebelement("(//a[@class=\"schedule_dropdown HIDEINPDF\"]//i[@class=\"fa-solid fa-ellipsis-vertical\"])["+i+"]");
	//performClickOnWebelement("(//ul[@class=\"dropdown-menu dropdown-block dropdown-menu-end show\"]//li)[2]//a");
	performClickOnWebelement("(//ul[@class=\"dropdown-menu dropdown-block dropdown-menu-end show\"]//li)[3]//a");
	//performClickOnWebelement("//i[@class=\"fa-light fa-refresh\"]"); for refresh no need.
	Thread.sleep(750);
	String TotalcostinString=driver.findElement(By.xpath("//span[@class=\"span-head d-block ng-binding\"]")).getText();
	String amount = TotalcostinString.replace("£", "").replace(",", "").trim();
	System.out.println("the individual total cost is : "+amount);
	double amountInDouble=Double.parseDouble(amount);
	double ourValue = Math.round(amountInDouble * 100f) / 100f;
	totalrowSum=totalrowSum+ourValue;
	//performClickOnWebelement("//button[@class=\"btn btn-light my-2\"]");
	performClickOnWebelement("(//div[@class=\"modal-header\"]//button[@class=\"btn-close\"])[3]");
	Thread.sleep(750);
	flag=true;
	}
	
	System.out.println("the totalrowSum from our side is : "+totalrowSum);
	float totalrowSumourValue = Math.round(totalrowSum * 100f) / 100f;
	System.out.println("the totalrowSumourValue from our side is : "+totalrowSumourValue);
	String totalrowSumourValueInString=totalrowSumourValue+"";
	if(flag==false) {
		totalrowSumourValueInString="0.00";
		System.out.println("flag value "+totalrowSumourValueInString);
	}
	String TotalcostrowInSchedule=driver.findElement(By.xpath("((//div[@class=\"col-xxl-1 col-xl-1 col-md-1 sm-heading-rota\"])[2]//span)[1]")).getText();
	String TotalcostrowInScheduleinString = TotalcostrowInSchedule.replace("£", "").replace(",", "").trim();
	System.out.println("the TotalcostrowInSchedule from our Schedule is : "+TotalcostrowInScheduleinString);
	Assert.assertEquals(TotalcostrowInScheduleinString, totalrowSumourValueInString);
	
	}

	
	@Then("User should be able to see shifts of given employee")
	public void user_should_be_able_to_see_shifts_of_given_employee() throws InterruptedException {
		driver.findElement(By.xpath("//input[@class=\"form-control week-picker week_range text-center\"]")).click();
		performClickOnWebelement("//input[@class=\"form-control week-picker week_range text-center\"]");
		performClickOnWebelement("(//th[@class=\"datepicker-switch\"])[1]");
		performClickOnWebelement("(//th[@class=\"datepicker-switch\"])[2]");
		String completDate="3/Jul/2025";//"8/Jul/2025"pe null;
		String[] parts = completDate.split("/");
		String date1 = String.valueOf(Integer.parseInt(parts[0]));
		String month1 = parts[1];
		String year1 = parts[2];
		
		String year=year1;//"2025";
		performClickOnWebelement("(//td[@colspan=\"7\"])[2]//span[normalize-space()='"+year+"']");
		String month=month1;//"Jul";
		performClickOnWebelement("(//td[@colspan=\"7\"])[1]//span[normalize-space()='"+month+"']");
		String date=date1;//"8";!=08
		performClickOnWebelement("(//tbody)[1]//td[@class=\"day\"][normalize-space()='"+date+"'] | (//tbody)[1]//td[@class=\"today day\"] [normalize-space()='"+date+"']");
	 
		Thread.sleep(700);
		String Employee="Aaliyah Automation Hegde";
	 	driver.findElement(By.xpath("//input[@ng-model=\"SEARCH_EMPLOYEE\"]")).sendKeys(Employee);
		Thread.sleep(1000);
		action.sendKeys(Keys.ENTER).build().perform();
		Thread.sleep(2500);
	}





	@Then("the actual row total should display sum of actual wage cost.")
	public void the_actual_row_total_should_display_sum_of_actual_wage_cost() throws InterruptedException {

	    double totalrowSumActual=0;
	    boolean flag=false;
		int size=driver.findElements(By.xpath("//a[@class=\"schedule_dropdown HIDEINPDF\"]//i[@class=\"fa-solid fa-ellipsis-vertical\"]")).size();
		for(int i=1;i<=size;i++) {	
		performClickOnWebelement("(//a[@class=\"schedule_dropdown HIDEINPDF\"]//i[@class=\"fa-solid fa-ellipsis-vertical\"])["+i+"]");
		performClickOnWebelement("(//ul[@class=\"dropdown-menu dropdown-block dropdown-menu-end show\"]//li)[3]//a");
		//performClickOnWebelement("//i[@class=\"fa-light fa-refresh\"]");
		Thread.sleep(750);
		try {
		String TotalcostinString=driver.findElement(By.xpath("((//div[@class=\"col-xxl col-md col-xl ipad_column_auto\"])[1]//span)[3]")).getText();
		String amount = TotalcostinString.replace("£", "").replace(",", "").trim();
		System.out.println("the individual total cost is : "+amount);
		double amountInDouble=Double.parseDouble(amount);
		double ourValue = Math.round(amountInDouble * 100f) / 100f;
		totalrowSumActual=totalrowSumActual+ourValue;
		}catch (Exception e) {
		}
		performClickOnWebelement("(//div[@class=\"modal-header\"]//button[@class=\"btn-close\"])[3]");
		Thread.sleep(750);
		flag=true;
		}
		
		System.out.println("the totalrowSum from our side is : "+totalrowSumActual);
		float totalrowSumActualourValue = Math.round(totalrowSumActual * 100f) / 100f;
		System.out.println("the totalrowSumourValue from our side is : "+totalrowSumActualourValue);
		String totalrowSumActualourValueInString=totalrowSumActualourValue+"";
		if(flag==false) {
			totalrowSumActualourValueInString="0.00";
			System.out.println("flag value "+totalrowSumActualourValueInString);
		}
		String TotalcostrowInActualSchedule=driver.findElement(By.xpath("((//div[@class=\"col-xxl-1 col-xl-1 col-md-1 sm-heading-rota\"])[2]//span)[2]")).getText();
		String TotalcostrowInActualScheduleinString = TotalcostrowInActualSchedule.replace("£", "").replace(",", "").trim();
		System.out.println("the TotalcostrowInSchedule from our Schedule is : "+TotalcostrowInActualScheduleinString);
		Assert.assertEquals(TotalcostrowInActualScheduleinString, totalrowSumActualourValueInString);
		
		 
	}

	



    
    
    




}
