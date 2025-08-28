package pages;

import java.awt.HeadlessException;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;

import org.testng.Assert;

import browser.Browser;
import locators.Locators;

public class FetchWageDetailAndVerifyWithShiftTotalCost extends Browser{
	public static void main(String[] args) throws InterruptedException, IOException, HeadlessException, UnsupportedFlavorException {
	
		setDriver();
		getUrl("https://testing.wenodo.com");
		LoginPage.sendEmail("sophie@wiltonsholdings.com");
		LoginPage.sendPasswod("Test123");
		LoginPage.clickLoginButton();
		AppSuite.staflexxButton();
		Landing.clickManageEmployee();
		Landing.redirectEmployeeList();
		String Employee = "Andrejs Cickans";//Alexander Annan";
		Landing.clickEmployeePlaceholder(Employee);
		Landing.clickEmployeeThreeDots();
		Landing.clickEmployeeView();
		Wages.clickWagesTab();
		Wages.wagesPageClickOnEditButton();
		String HourlyRate = copyTextInClipbaord
		(Locators.wagesPageSendHourlyRateString()); //"365";
		Wages.wagesPageSendHourlyRate(HourlyRate+"");
		System.out.println("HourlyRate is "+HourlyRate);
		String Pension =copyTextInClipbaord
		(Locators.wagesPageSendPensionString()); // "3"
		System.out.println("Pension is "+Pension);
		String NIpercent =copyTextInClipbaord
		(Locators.wagesPageSendEmployeeNIpercentString()); //"15";
		System.out.println("NIpercent is "+NIpercent);
		String HolidayAccured = copyTextInClipbaord
		(Locators.wagesPageSendHolidayAccruelPercentString());//"12.07";
		System.out.println("HolidayAccured is "+HolidayAccured);
		Schedule.clickOnScheduleTab();
		Schedule.searchEmployeeForSchedule(Employee);
		Schedule.clickEmployeeSchedulePlusIcon();
		Schedule.schedulePageClearDatePicker();
		String ScheduleDateExcel = "Jul 28, 2025";
		Schedule.schedulePageSendEmployeeScheduleDate(ScheduleDateExcel);
		Schedule.schedulePageClickTemplateDropdown();
		String Template = "Office 1";
		Schedule.schedulePageSelectTemplate(Template);
		String scheduleComment = "testing purpose only";
		Schedule.schedulePageClickCommentsTextfield(scheduleComment);
		Schedule.schedulePageClickRefreshButton();
		String Totalcost = Schedule.schedulePageGetTotalCosts();
		System.out.println("Total Cost is  " + Totalcost);
		Schedule.schedulePageClickSaveButton();	
		float SalaryValidate=Float.parseFloat(HourlyRate);
		float NIValidate=Float.parseFloat(NIpercent);
		float PensionValidate=Float.parseFloat(Pension);
		String amount = Totalcost.replace("£", "").trim();
	    float cost=Float.parseFloat(amount);
	    System.out.println(cost);
		Assert.assertTrue(value(SalaryValidate, NIValidate, PensionValidate, cost));
		System.out.println("FetchWageDetailAndVerifyWithShiftTotalCost class working as expected");
		}
	
		public static boolean value(float salaryValidate,float nIValidate,float pensionValidate,float cost){		
			float salary=salaryValidate;// 365;
			float ni=nIValidate;//15;
			float pension=pensionValidate;//3;
			float rule = 260;
			float totalcost=cost;//1.66;
			float extractedShiftCost = salary / rule;
			extractedShiftCost += (extractedShiftCost * (ni/100)) + (extractedShiftCost * (pension/100));			
			float ourValue = Math.round(extractedShiftCost * 100f) / 100f;
			System.out.println("ourValue upto 2 decimal is "+ourValue);	
			boolean result;
			if (ourValue == totalcost)
			 	//1.65 = 1.65
				result = true;
			else
				result = false;
	
			return result;


		}
	
	
	
}
