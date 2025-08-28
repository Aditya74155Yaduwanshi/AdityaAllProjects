package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import browser.Browser;

public class Locators extends Browser{
	


	public static WebElement loginEmailTextbox () 
	{
		  
		WebElement login_email_textbox = driver.findElement(By.xpath("(//input[@placeholder='E-mail Address'])[1]"));
		return login_email_textbox;

	}

	public static WebElement loginPasswordTextbox () 
	{
		WebElement login_password_textbox = driver.findElement(By.xpath("//*[@id=\"password\"]"));
		return login_password_textbox;

	}

	public static WebElement loginLoginButton()
	{
		WebElement login_login_button = driver.findElement(By.xpath("//*[@id=\"submit\"]"));
		return login_login_button;

	}

	public static WebElement StaflexxButton()
	{
		WebElement StaflexxButton = driver.findElement(By.xpath("//*[@id=\"24\"]/div[2]/a/span"));
		return StaflexxButton;

	}
	
	public static WebElement CashupButton()
	{
		WebElement CashupButton = driver.findElement(By.xpath("//*[@id=\"1\"]/div[2]/a/span"));
		return CashupButton;

	}
	public static WebElement PowerInsightButton()
	{
		WebElement PowerInsightButton = driver.findElement(By.xpath("//*[@id=\"25\"]/div[2]/a/span"));
		return PowerInsightButton;

	}
	
	public static WebElement WefyleButton()
	{
		WebElement WefyleButton = driver.findElement(By.xpath("//*[@id=\"3\"]/div[2]/a/span"));
		return WefyleButton;

	}
	
	public static WebElement Accounting()
	{
		WebElement Accounting = driver.findElement(By.xpath("//*[@id=\"5\"]/div[2]/a/span"));
		return Accounting;

	}
	
	
	public static WebElement Admin()
	{
		WebElement Admin = driver.findElement(By.xpath("//*[@id=\"10\"]/div[2]/a/span"));
		return Admin;

	}
	public static WebElement PurchaseOrder()
	{
		WebElement PurchaseOrder = driver.findElement(By.xpath("//*[@id=\"6\"]/div[2]/a/span"));
		return PurchaseOrder;

	}
	public static WebElement ProfitAndLoss()
	{
		WebElement ProfitAndLoss = driver.findElement(By.xpath("//*[@id=\"11\"]/div[2]/a/span"));
		return ProfitAndLoss;

	}
	
	public static WebElement ApprovalFlow()
	{
		WebElement ApprovalFlow = driver.findElement(By.xpath("//*[@id=\"13\"]/div[2]/a/span"));
		return ApprovalFlow;

	}
	public static WebElement VendorOnboarding()
	{
		WebElement VendorOnboarding = driver.findElement(By.xpath("//*[@id=\"9\"]/div[2]/a/span"));
		return VendorOnboarding;

	}
	public static WebElement RequestForms()
	{
		WebElement RequestForms = driver.findElement(By.xpath("//*[@id=\"14\"]/div[2]/a/span"));
		return RequestForms;

	}
	public static WebElement Dashboard()
	{
		WebElement Dashboard = driver.findElement(By.xpath("//*[@id=\"16\"]/div[2]/a/span"));
		return Dashboard;
		
	}

	public static WebElement P2P()
	{
		WebElement P2P = driver.findElement(By.xpath("//*[@id=\"22\"]/div[2]/a/span"));
		return P2P;

	}
	public static WebElement workPatternAllocate()
	{
		WebElement workPatternAllocate = driver.findElement(By.xpath("(//button[@id=\"searchableWorkPatternButton\"])[1]//span"));
		return workPatternAllocate;

	}
	public static WebElement PayType()
	{
		WebElement PayType = driver.findElement(By.xpath("(//button[@id=\"searchableEmployeeTypeButton\"])[1]//span"));
		return PayType;

	}
	public static WebElement Setting()
	{
		WebElement Setting = driver.findElement(By.xpath("(//a[@class=\"d-block ng-scope\"])[1]"));
		return Setting;

	}
	public static WebElement HRbutton()
	{
		WebElement HRbutton = driver.findElement(By.xpath("//li[@ng-show=\"CheckAdminModuleAccess(24)\"]"));
		return HRbutton;

	}
	public static WebElement WorkPatternbutton()
	{
		WebElement WorkPatternbutton = driver.findElement(By.xpath("//a[@href=\"#!/Work_Pattern\"]"));
		return WorkPatternbutton;

	}
	public static WebElement Resources()
	{
		WebElement Resources = driver.findElement(By.xpath("//*[@id=\"8\"]/div[2]/a/span"));
		return Resources;

	}
	
	public static WebElement clickManageEmployee()
	{
		WebElement clickManageEmployee = driver.findElement(By.xpath("//nav[@id=\"cssmenu\"]//a[text()='Manage Employees']"));
		return clickManageEmployee;

	}
	public static WebElement PaymentFlow()
	{
		WebElement PaymentFlow = driver.findElement(By.xpath("//*[@id=\"12\"]/div[2]/a/span"));
		return PaymentFlow;

	}
	
	public static WebElement redirectEmployeeList()
	{
		WebElement redirectEmployeeList = driver.findElement(By.xpath("//li[@ng-click=\"REDIRECTION_PAGE_Fn('Employee_List',24)\"]"));
		return redirectEmployeeList;

	}
	
	public static WebElement clickEmployeePlaceholder()
	{
		WebElement clickEmployeePlaceholder = driver.findElement(By.xpath("//input[@placeholder=\"Search by Name, Known As, Email ID or Emp ID\"]"));
		return clickEmployeePlaceholder;

	}
	public static WebElement clickEmployeeThreeDots()
	{
		WebElement clickEmployeeThreeDots = driver.findElement(By.xpath("(//tr[@ng-repeat=\"_employee in EMPLOYEE_LIST\"])[1]//td[@ng-class=\"{'bg-light-primary':_employee.IS_SELECTED}\"]//div[@class=\"dropstart\"]"));
		return clickEmployeeThreeDots;

	}
	public static WebElement clickEmployeeView()
	{
		WebElement clickEmployeeView = driver.findElement(By.xpath("(//li[@ng-hide=\"_employee.EMPLOYEE_STATUS_ID==1 && _employee.TIME_SHEETS\"])[1]//a"));
		return clickEmployeeView;

	}
	public static WebElement clickWagesTab()
	{
		WebElement clickWagesTab = driver.findElement(By.xpath("//a[@class=\"nav-link nav-border tab-info\"][normalize-space()=\"Wages\"]"));
		return clickWagesTab;

	}
	public static WebElement clickEmploymentTab()
	{
		WebElement clickWagesTab = driver.findElement(By.xpath("//a[@class=\"nav-link nav-border tab-info\"][normalize-space()=\"Employment Info\"]"));
		return clickWagesTab;

	}
	public static WebElement wagesPageClickOnEditButton()
	{
		WebElement wagesPageClickOnEditButton = driver.findElement(By.xpath("(//button[@ng-click=\"HRM_EDIT_DETAILS()\"])[1]"));
		return wagesPageClickOnEditButton;

	}
	public static WebElement wagesPageClickPayRateField()
	{
		WebElement wagesPageClickPayRateField = driver.findElement(By.xpath("(//button[@id=\"searchableEmployeeTypeButton\"])[1]"));
		return wagesPageClickPayRateField;

	}
	public static WebElement wagesPageSelectPayRateRate()
	{
		WebElement wagesPageSelectPayRateRate = driver.findElement(By.xpath(""));
		return wagesPageSelectPayRateRate;

	}
	public static WebElement wagesPageClearHourlyRateField()
	{
		WebElement wagesPageClearHourlyRateField = driver.findElement(By.xpath("//input[@name=\"HOURLY_RATE0\"]"));
		return wagesPageClearHourlyRateField;

	}
	public static WebElement wagesPageSendHourlyRate()
	{
		WebElement wagesPageSendHourlyRate = driver.findElement(By.xpath("//input[@name=\"HOURLY_RATE0\"]"));
		return wagesPageSendHourlyRate;

	}
	public static String wagesPageSendHourlyRateString()
	{
		String wagesPageSendHourlyRate = "//input[@name=\"HOURLY_RATE0\"]";
		return wagesPageSendHourlyRate;

	}
	public static WebElement wagesPageClearPensionField()
	{
		WebElement wagesPageClearPensionField = driver.findElement(By.xpath("//input[@ng-model=\"WagesSearch.PENSIONS\"]"));
		return wagesPageClearPensionField;

	}
	public static WebElement PaymentList()
	{
		WebElement PaymentList = driver.findElement(By.xpath("//*[@id=\"20\"]/div[2]/a/span"));
		return PaymentList;

	}
	
	public static WebElement wagesPageSendPension()
	{
		WebElement wagesPageSendPension = driver.findElement(By.xpath("//input[@ng-model=\"WagesSearch.PENSIONS\"]"));
		return wagesPageSendPension;

	}
	public static String wagesPageSendPensionString()
	{
		String wagesPageSendPension = "//input[@ng-model=\"WagesSearch.PENSIONS\"]";
		return wagesPageSendPension;

	}
	public static WebElement Reporting()
	{
		WebElement Reporting = driver.findElement(By.xpath("//*[@id=\"18\"]/div[2]/a/span"));
		return Reporting;
	
	}
	public static WebElement Budget()
	{
		WebElement Budget = driver.findElement(By.xpath("//*[@id=\"19\"]/div[2]/a/span"));
		return Budget;
	
	}
	public static WebElement wagesPageClearEmployeeNIpercent()
	{
		WebElement wagesPageClearEmployeeNIpercent = driver.findElement(By.xpath("//input[@ng-model=\"WagesSearch.EMPLOYER_NI_PRCNT\"]"));
		return wagesPageClearEmployeeNIpercent;

	}
	public static WebElement wagesPageSendEmployeeNIpercent()
	{
		WebElement wagesPageSendEmployeeNIpercent = driver.findElement(By.xpath("//input[@ng-model=\"WagesSearch.EMPLOYER_NI_PRCNT\"]"));
		return wagesPageSendEmployeeNIpercent;

	}
	public static String wagesPageSendEmployeeNIpercentString()
	{
		String wagesPageSendEmployeeNIpercent = "//input[@ng-model=\"WagesSearch.EMPLOYER_NI_PRCNT\"]";
		return wagesPageSendEmployeeNIpercent;

	}
	public static WebElement wagesPageClearHolidayAccruelPercent()
	{
		WebElement wagesPageClearHolidayAccruelPercent = driver.findElement(By.xpath("//input[@ng-model=\"WagesSearch.HOLIDAY_ACCRUEL_PRCNT\"]"));
		return wagesPageClearHolidayAccruelPercent;

	}
	
	public static WebElement wagesPageSendHolidayAccruelPercent()
	{
		WebElement wagesPageSendHolidayAccruelPercent = driver.findElement(By.xpath("//input[@ng-model=\"WagesSearch.HOLIDAY_ACCRUEL_PRCNT\"]"));
		return wagesPageSendHolidayAccruelPercent;

	}
	public static String wagesPageSendHolidayAccruelPercentString()
	{
		String wagesPageSendHolidayAccruelPercent = "//input[@ng-model=\"WagesSearch.HOLIDAY_ACCRUEL_PRCNT\"]";
		return wagesPageSendHolidayAccruelPercent;

	}
	
	public static WebElement wagesPageClickWgaesSaveButton()
	{
		WebElement wagesPageClickWgaesSaveButton = driver.findElement(By.xpath("//button[@ng-click=\"HRM_INS_UPD_EMPLOYEE_WAGES()\"]"));
		return wagesPageClickWgaesSaveButton;

	}
	public static WebElement Validations()
	{
		WebElement Validations = driver.findElement(By.xpath("//*[@id=\"21\"]/div[2]/a/span"));
		return Validations;

	}
	public static WebElement IncludeInSchedule()
	{
		WebElement IncludeInSchedule = driver.findElement(By.xpath("(//button[@id=\"searchableEmployeeTypeButton\"])[2]"));
		return IncludeInSchedule;

	}
	public static WebElement WorkPatterntype()
	{
		WebElement WorkPatterntype = driver.findElement(By.xpath("//span[@class=\"select-label ng-binding\"]"));
		return WorkPatterntype;

	}
	public static WebElement TotalHours() {
		WebElement TotalHours = driver.findElement(By.xpath("//div[@class=\"total_Hours\"]//span"));
		return TotalHours;
	}
	public static WebElement TotalHoursforweek() {
		WebElement TotalHours = driver.findElement(By.xpath("//input[@name=\"TOTAL_HOURS\"]"));
		return TotalHours;
	}
	public static WebElement TotalHoursforShiftweek() {
		WebElement TotalHours = driver.findElement(By.xpath("//input[@name=\"CONTRACTUAL_NUMBER_OF_SHIFTS\"]"));
		return TotalHours;
	}
	public static WebElement SelectedCalender()
	{
		WebElement SelectedCalender = driver.findElement(By.xpath("(//a[@class=\"text-limitations cursor-pointer\"])[2]//span//span"));
		return SelectedCalender;

	}
	public static WebElement ProRateRule()
	{
		WebElement ProRateRule = driver.findElement(By.xpath("(//a[@class=\"text-limitations cursor-pointer\"])[3]//span//span"));
		return ProRateRule;

	}
	public static WebElement wagesPageClickWagesDatePicker()
	{
		WebElement wagesPageClickWagesDatePicker = driver.findElement(By.xpath("//input[@name=\"EFFECTIVE_DATE\"]"));
		return wagesPageClickWagesDatePicker;

	}
	
	public static WebElement wagesPageClickDatePickerMonth()
	{
		WebElement wagesPageClickDatePickerMonth = driver.findElement(By.xpath("//th[@class='datepicker-switch' and @colspan='5']"));
		return wagesPageClickDatePickerMonth;

	}
	public static WebElement wagesPageClickDatePickerYear()
	{
		WebElement wagesPageClickDatePickerYear = driver.findElement(By.xpath("(//th[@class='datepicker-switch' and @colspan='5'])[2]"));
		return wagesPageClickDatePickerYear;

	}
	public static WebElement wagesPageSendDatePickerYear(String year)
	{
		WebElement wagesPageSendDatePickerYear = driver.findElement(By.xpath("//td[@colspan=\"7\"]//span[normalize-space()='"+year+"']"));
		return wagesPageSendDatePickerYear;

	}
	public static WebElement wagesPageSendDatePickerMonth(String month)
	{
		WebElement wagesPageSendDatePickerMonth = driver.findElement(By.xpath("//td[@colspan=\"7\"]//span[normalize-space()='"+month+"']"));
		return wagesPageSendDatePickerMonth;

	}
	public static WebElement wagesPageSendDatePickerDate(String date)
	{
		WebElement wagesPageSendDatePickerDate = driver.findElement(By.xpath("//td[@class='day'][normalize-space()='"+date+"'] | //td[@class='highlighted day'][normalize-space()='"+date+"'] | //td[@class='today day'][normalize-space()='"+date+"'] | //td[@class='active day'][normalize-space()='"+date+"'] | //td[@class='today active day'][normalize-space()='"+date+"']"));
		return wagesPageSendDatePickerDate;

	}
	public static WebElement HumanResourceButton()
	{
		WebElement HumanResourceButton = driver.findElement(By.xpath("//*[@id=\"2\"]/div[2]/a/span"));
		return HumanResourceButton;

	}
	public static WebElement Invoicing()
	{
		WebElement Invoicing = driver.findElement(By.xpath("//*[@id=\"8\"]/div[2]/a/span"));
		return Invoicing;

	}
	
	public static WebElement Inventory()
	{
		WebElement Inventory = driver.findElement(By.xpath("//*[@id=\"4\"]/div[2]/a/span"));
		return Inventory;

	}

	public static WebElement wagesPageSendComments()
	{
		WebElement wagesPageSendComments = driver.findElement(By.xpath("//textarea[@name=\"EFFECTIVE_COMMENTS\"]"));
		return wagesPageSendComments;

	}
	public static WebElement wagesPageClickSubmitButton()
	{
		WebElement wagesPageClickSubmitButton = driver.findElement(By.xpath("//button[@ng-click=\"HRM_CLICK_EFFICTIVE_DATE(EmploymentInfo)\"]"));
		return wagesPageClickSubmitButton;

	}
	
	public static WebElement clickOnScheduleTab()
	{
		WebElement clickOnScheduleTab = driver.findElement(By.xpath("//li[@ng-click=\"REDIRECTION_PAGE_Fn('HRM_Schedule',24)\"]"));
		return clickOnScheduleTab;

	}
	public static WebElement searchEmployeeForSchedule()
	{
		WebElement searchEmployeeForSchedule = driver.findElement(By.xpath("//input[@ng-model=\"SEARCH_EMPLOYEE\"]"));
		return searchEmployeeForSchedule;

	}
	public static WebElement clickEmployeeSchedulePlusIcon()
	{
		WebElement clickEmployeeSchedulePlusIcon = driver.findElement(By.xpath("(//div[@class=\"row w-100 flex-nowrap d-flex g-0 SECONDARYGROUPBY_0\"])[1]//div[@class=\"col-xxl-auto col-xl-auto col-md-auto heading-rota text-nowrap\"]//a"));
		return clickEmployeeSchedulePlusIcon;

	}
	public static WebElement schedulePageClearDatePicker()
	{
		WebElement schedulePageClearDatePicker = driver.findElement(By.xpath("//input[@placeholder='Select Date']"));
		return schedulePageClearDatePicker;

	}
	public static WebElement schedulePageSendEmployeeScheduleDate()
	{
		WebElement schedulePageSendEmployeeScheduleDate = driver.findElement(By.xpath("//input[@placeholder='Select Date']"));
		return schedulePageSendEmployeeScheduleDate;

	}
	public static WebElement schedulePageClickTemplateDropdown()
	{
		WebElement schedulePageClickTemplateDropdown = driver.findElement(By.xpath("(//a[contains(@ng-class,\"{'disabled':VIEW_MODE}\")])[4]//span[@class=\"select-label\"][@id=\"select_label\"]"));
		return schedulePageClickTemplateDropdown;

	}
	public static WebElement schedulePageSelectTemplate(String Template)
	{
		WebElement schedulePageSelectTemplate = driver.findElement(By.xpath("//li[contains(@class,'dropdown w-100 show')]//ul[@id='divNewNotifications']//li//span[normalize-space()='"+ Template + "']"));
		return schedulePageSelectTemplate;

	}
	public static WebElement schedulePageClickCommentsTextfield()
	{
		WebElement schedulePageClickCommentsTextfield = driver.findElement(By.xpath("//textarea[contains(@class,'mb-0 scrollbar-wrapper ng-pristine ng-untouched ng-valid ng-empty ng-valid-maxlength')]"));
		return schedulePageClickCommentsTextfield;

	}
	public static WebElement schedulePageClickRefreshButton()
	{
		WebElement schedulePageClickRefreshButton = driver.findElement(By.xpath("//div[@class=\"col-xxl-auto col-md-auto col-xl-auto\"]//div[@ng-show=\"SHOW_REFRESH_WAGE\"]"));
		return schedulePageClickRefreshButton;

	}
	public static WebElement schedulePageGetTotalCosts()
	{
		WebElement schedulePageGetTotalCosts = driver.findElement(By.xpath("(//div[@class=\"col-xxl col-md col-xl ipad_column_auto\"]//span)[2]"));
		return schedulePageGetTotalCosts;

	}
	public static WebElement schedulePageGetTotalDuration()
	{
		WebElement schedulePageGetTotalDuration = driver.findElement(By.xpath("((//div[@class=\"col-xxl-10 col-md-10 col-xl-10 ipad_column_auto\"])[2]//span)[2]"));
		return schedulePageGetTotalDuration;

	}
	public static WebElement schedulePageClickSaveButton()
	{
		WebElement schedulePageClickSaveButton = driver.findElement(By.xpath("//button[contains(@class,'btn btn-primary my-2 ng-binding')][normalize-space()='Save']"));
		return schedulePageClickSaveButton;

	}
	
	
	
	
	public static WebElement WorkPatternTiltle()
	{
		WebElement schedulePageClickSaveButton = driver.findElement(By.xpath("//input[@name=\"TITLE\"]"));
		return schedulePageClickSaveButton;

	}
	public static WebElement WorkPatternMonday()
	{
		WebElement schedulePageClickSaveButton = driver.findElement(By.xpath("//input[@name=\"MON\"][@ng-model=\"WorkPatternsSearch[day.day]\"]"));
		return schedulePageClickSaveButton;

	}
	public static WebElement WorkPatternTuesday()
	{
		WebElement schedulePageClickSaveButton = driver.findElement(By.xpath("//input[@name=\"TUE\"][@ng-model=\"WorkPatternsSearch[day.day]\"]"));
		return schedulePageClickSaveButton;

	}
	public static WebElement WorkPatternWednesday()
	{
		WebElement schedulePageClickSaveButton = driver.findElement(By.xpath("//input[@name=\"WED\"][@ng-model=\"WorkPatternsSearch[day.day]\"]"));
		return schedulePageClickSaveButton;

	}
	public static WebElement WorkPatternThursday()
	{
		WebElement schedulePageClickSaveButton = driver.findElement(By.xpath("//input[@name=\"THU\"][@ng-model=\"WorkPatternsSearch[day.day]\"]"));
		return schedulePageClickSaveButton;

	}
	public static WebElement WorkPatternFriday()
	{
		WebElement schedulePageClickSaveButton = driver.findElement(By.xpath("//input[@name=\"FRI\"][@ng-model=\"WorkPatternsSearch[day.day]\"]"));
		return schedulePageClickSaveButton;

	}
	public static WebElement WorkPatternSaturday()
	{
		WebElement schedulePageClickSaveButton = driver.findElement(By.xpath("//input[@name=\"SAT\"][@ng-model=\"WorkPatternsSearch[day.day]\"]"));
		return schedulePageClickSaveButton;

	}
	public static WebElement WorkPatternSunday()
	{
		WebElement schedulePageClickSaveButton = driver.findElement(By.xpath("//input[@name=\"SUN\"][@ng-model=\"WorkPatternsSearch[day.day]\"]"));
		return schedulePageClickSaveButton;

	}
	public static WebElement WorkPatternContractualDays()
	{
		WebElement WorkPatternContractualDays = driver.findElement(By.xpath("//input[@name=\"CONTRACTUAL_NUMBER_OF_DAYS\"]"));
		return WorkPatternContractualDays;

	}
	public static WebElement Contractualhoursperweek()
	{
		WebElement Contractualhoursperweek = driver.findElement(By.xpath("//input[@name=\"CONTRACTUAL\"]"));
		return Contractualhoursperweek;

	}
	
	
	
}
