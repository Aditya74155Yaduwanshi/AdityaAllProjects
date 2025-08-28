package pages;

import java.awt.HeadlessException;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import browser.Browser;
import locators.Locators;

public class FetchEmploymentPageWorkPatternAndWorkPatternsAll extends Browser {

	public static void main(String[] args)
			throws InterruptedException, HeadlessException, UnsupportedFlavorException, IOException {
		setDriver();
		getUrl("https://testing.wenodo.com");
		LoginPage.sendEmail("adam@staflexx.com");
		LoginPage.sendPasswod("Test123");
		LoginPage.clickLoginButton();
		AppSuite.staflexxButton();
		Landing.clickManageEmployee();
		Landing.redirectEmployeeList();
		String Employee = "Abigail Holt";//"Abhishek M Thakur";//"Aditya M Reddy";
		Landing.clickEmployeePlaceholder(Employee);
		Landing.clickEmployeeThreeDots();
		Landing.clickEmployeeView();
		EmploymentInfo.clickEmploymentTab();
		Wages.wagesPageClickOnEditButton();
		// "Hours Per Week 260 Rule" for Hours per week. for salaried
		// "Shifts Per Week 260 Rule" for Shifts per week.
		// "Shifts Per Day 260 Rule" for "Shifts per day".
		String workPatternAllocate = EmploymentInfo.workPatternAllocate();
		System.out.println("Workpattern Fetch from EmploymentInfo page is -> " + workPatternAllocate);
		Wages.clickWagesTab();
		Wages.wagesPageClickOnEditButton();
		String PayType = Wages.PayType();// Salaried
		System.out.println("PayType is ---->>>> " + PayType);
		String HourlyRate = copyTextInClipbaord(Locators.wagesPageSendHourlyRateString());
		Wages.wagesPageSendHourlyRate(HourlyRate + "");
		System.out.println("HourlyRate is ---->>>> " + HourlyRate);
		String Pension = copyTextInClipbaord(Locators.wagesPageSendPensionString());
		System.out.println("Pension is ---->>>> " + Pension);
		String NIpercent = copyTextInClipbaord(Locators.wagesPageSendEmployeeNIpercentString());
		System.out.println("NIpercent is -> " + NIpercent);
		String HolidayAccured = copyTextInClipbaord(Locators.wagesPageSendHolidayAccruelPercentString());
		System.out.println("HolidayAccured is -> " + HolidayAccured);
		float SalaryValidate=Float.parseFloat(HourlyRate);
		float NIValidate=Float.parseFloat(NIpercent);
		float PensionValidate=Float.parseFloat(Pension);
		float AccuredValidate=Float.parseFloat(HolidayAccured);
		
		if (PayType.equalsIgnoreCase("Salaried")) {
			EmploymentInfo.Setting();
			EmploymentInfo.HRbutton();
			EmploymentInfo.WorkPatternbutton();
			EmploymentInfo.selectDesiredWorkPattern(workPatternAllocate);
			String WorkPatternType = WorkPatternPage.WorkPatternType();
			System.out.println("fetch WorkPatternType -> " + WorkPatternType);
			String SelectedCalender = WorkPatternPage.SelectedCalender();
//			String TotalHoursOrShifts;
//			String Contractualhoursperweek; // only for Shift per day
//			String Contractualnumberofshifts; // for Shifts per week
//			System.out.println("fetch SelectedCalender -> " + SelectedCalender);
			String ProRateRule = WorkPatternPage.ProRateRule();
			System.out.println("fetch ProRateRule  -> " + ProRateRule);
//			String WorkPatternTiltle = copyTextInClipbaordElement(Locators.WorkPatternTiltle());
//			System.out.println("fetch WorkPatternTiltle -> " + WorkPatternTiltle);
//
//			if (WorkPatternType.trim().equals("Hours per day") || WorkPatternType.trim().equals("Shifts per day")) {
//				TotalHoursOrShifts = WorkPatternPage.TotalHoursForDayOne();
//				System.out.println("fetch TotalHoursOrShifts -> " + TotalHoursOrShifts);
//
//				System.out.println("if part executed");
//				String WorkPatternMonday = copyTextInClipbaordElement(Locators.WorkPatternMonday());
//				System.out.println("fetch WorkPatternMonday -> " + WorkPatternMonday);
//				String WorkPatternTuesday = copyTextInClipbaordElement(Locators.WorkPatternTuesday());
//				System.out.println("fetch WorkPatternTuesday -> " + WorkPatternTuesday);
//				String WorkPatternWednesday = copyTextInClipbaordElement(Locators.WorkPatternWednesday());
//				System.out.println("fetch WorkPatternWednesday -> " + WorkPatternWednesday);
//				String WorkPatternThursday = copyTextInClipbaordElement(Locators.WorkPatternThursday());
//				System.out.println("fetch WorkPatternThursday -> " + WorkPatternThursday);
//				String WorkPatternFriday = copyTextInClipbaordElement(Locators.WorkPatternFriday());
//				System.out.println("fetch WorkPatternFriday -> " + WorkPatternFriday);
//				String WorkPatternSaturday = copyTextInClipbaordElement(Locators.WorkPatternSaturday());
//				System.out.println("fetch WorkPatternSaturday -> " + WorkPatternSaturday);
//				String WorkPatternSunday = copyTextInClipbaordElement(Locators.WorkPatternSunday());
//				System.out.println("fetch WorkPatternSunday  -> " + WorkPatternSunday);
//				if (WorkPatternType.trim().equals("Shifts per day")) {
//					Contractualhoursperweek = copyTextInClipbaordElement(Locators.WorkPatternContractualDays());
//					System.out.println("fetch Contractualhoursperweek  -> " + Contractualhoursperweek);
//				}
//			}
//
//			else if (WorkPatternType.trim().equals("Shifts per week")) {
//				Contractualnumberofshifts = copyTextInClipbaordElement(Locators.TotalHoursforShiftweek());
//				System.out.println("fetch Contractualnumberofshifts -> " + Contractualnumberofshifts);
//
//				String WorkPatternMonday = WorkPatternPage.weekMondayCheckbox();
//				System.out.println("fetch WorkPatternMonday -> " + WorkPatternMonday);
//				String WorkPatternTuesday = WorkPatternPage.weekTuesdayCheckbox();
//				System.out.println("fetch WorkPatternTuesday -> " + WorkPatternTuesday);
//				String WorkPatternWednesday = WorkPatternPage.weekWednedayCheckbox();
//				System.out.println("fetch WorkPatternWednesday -> " + WorkPatternWednesday);
//				String WorkPatternThursday = WorkPatternPage.weekThursdayCheckbox();
//				System.out.println("fetch WorkPatternThursday -> " + WorkPatternThursday);
//				String WorkPatternFriday = WorkPatternPage.weekFridayCheckbox();
//				System.out.println("fetch WorkPatternFriday -> " + WorkPatternFriday);
//				String WorkPatternSaturday = WorkPatternPage.weekSaturdayCheckbox();
//				System.out.println("fetch WorkPatternSaturday -> " + WorkPatternSaturday);
//				String WorkPatternSunday = WorkPatternPage.weekSundayCheckbox();
//				System.out.println("fetch WorkPatternSunday  -> " + WorkPatternSunday);
//			} 
//			else {// "Hours per week" .
//				TotalHoursOrShifts = copyTextInClipbaordElement(Locators.TotalHoursforweek());
//				System.out.println("fetch TotalHoursOrShifts -> " + TotalHoursOrShifts);
//
//				String WorkPatternMonday = WorkPatternPage.weekMondayCheckbox();
//				System.out.println("fetch WorkPatternMonday -> " + WorkPatternMonday);
//				String WorkPatternTuesday = WorkPatternPage.weekTuesdayCheckbox();
//				System.out.println("fetch WorkPatternTuesday -> " + WorkPatternTuesday);
//				String WorkPatternWednesday = WorkPatternPage.weekWednedayCheckbox();
//				System.out.println("fetch WorkPatternWednesday -> " + WorkPatternWednesday);
//				String WorkPatternThursday = WorkPatternPage.weekThursdayCheckbox();
//				System.out.println("fetch WorkPatternThursday -> " + WorkPatternThursday);
//				String WorkPatternFriday = WorkPatternPage.weekFridayCheckbox();
//				System.out.println("fetch WorkPatternFriday -> " + WorkPatternFriday);
//				String WorkPatternSaturday = WorkPatternPage.weekSaturdayCheckbox();
//				System.out.println("fetch WorkPatternSaturday -> " + WorkPatternSaturday);
//				String WorkPatternSunday = WorkPatternPage.weekSundayCheckbox();
//				System.out.println("fetch WorkPatternSunday  -> " + WorkPatternSunday);
//			}
			String WorkPatternContractualDays = copyTextInClipbaordElement(Locators.WorkPatternContractualDays());
			System.out.println("fetch WorkPatternContractualDays  -> " + WorkPatternContractualDays);
			float WorkPatternContractualDaysValidate=Float.parseFloat(WorkPatternContractualDays);

		    basedOnProRateRule(ProRateRule, PensionValidate, NIValidate, SalaryValidate, WorkPatternContractualDaysValidate);

		
		
		} 
		
		
		
		else {
			System.out.println("formula");
			Schedule.clickOnScheduleTab();
			Schedule.searchEmployeeForSchedule(Employee);
			Schedule.clickEmployeeSchedulePlusIcon();
			Schedule.schedulePageClearDatePicker();
			String ScheduleDateExcel = "Jul 28, 2025";
			Schedule.schedulePageSendEmployeeScheduleDate(ScheduleDateExcel);
			Schedule.schedulePageClickTemplateDropdown();
			String Template = "0 - 1";//Office 1";
			Schedule.schedulePageSelectTemplate(Template);
			String scheduleComment = "testing purpose only";
			Schedule.schedulePageClickCommentsTextfield(scheduleComment);
			Schedule.schedulePageClickRefreshButton();
			String Duration=Schedule.schedulePageGetTotalDuration();
			System.out.println("Duration is -> "+Duration);
			int DurationInt=Schedule.returnTotalHoursInMin(Duration);
			System.out.println(DurationInt);
			String Totalcost = Schedule.schedulePageGetTotalCosts();
			System.out.println("Total Cost is  " + Totalcost);
			Schedule.schedulePageClickSaveButton();	
			float DurationValidate=DurationInt;
			DurationValidate=DurationValidate/60;
			System.out.println(DurationValidate + " is the DurationValidate after /60");
			String amount = Totalcost.replace("£", "").trim();
		    float cost=Float.parseFloat(amount);
		    System.out.println("cost(from schedule) in float is "+cost);
		    Assert.assertTrue(NewAbhilashFormula(PayType, SalaryValidate, DurationValidate, NIValidate, PensionValidate, AccuredValidate, cost));
			
		}
		
		
	}
	
	
	
	
	
	
	
	
	
	
	public static boolean NewAbhilashFormula(String Paytype, float Rate,float Duration,float Ni,float Pension,float Accured,float cost){		
		boolean flag = false;
		if(Paytype.trim().equals("Hourly Rate"))
		{
			float HourlyRate = Rate;//12.21
//			Start Time = 09:00AM;
//			End Time = 10:00AM;
//			Duration = End time - Start Time; // numeric (60/100) answer in duration (1hour) convert into numeric = 1 hours
			float duration=Duration;//1
			float ni=Ni; //13.8
			float pension=Pension; //3
			float accured=Accured; //12.07
			float totalcost=cost;		
			float BaseSalary = HourlyRate * duration; //12.21*1 = 12.21
			float EmployerCost = (BaseSalary + (BaseSalary*(ni/100)) + (BaseSalary*(pension/100))) * (1+(accured/100));
			float ourValue = Math.round(EmployerCost * 100f) / 100f;
			System.out.println("ourValue upto 2 decimal is "+ourValue);	
			if(ourValue == totalcost)
			{
				flag=true;
			}
			else
				flag = false;
		}
		
		else if(Paytype.trim().equals("Shift Rate")) {
			float ShiftRate = Rate;
			float duration=Duration;
			float ni=Ni; 
			float pension=Pension;
			float accured=Accured; 
			float totalcost=cost;		
			float BaseSalary =ShiftRate;
			float EmployerCost = (BaseSalary + (BaseSalary*(ni/100)) + (BaseSalary*(pension/100))) * (1+(accured/100));
			float ourValue = Math.round(EmployerCost * 100f) / 100f;
			System.out.println("ourValue upto 2 decimal is "+ourValue);	
			if(ourValue == totalcost)
			{
				flag=true;
			}
			else
				flag = false;
		}
		
		else if(Paytype.trim().equals("Daily Rate")) {
			float DailyRate = Rate;
			float duration=Duration;
			float ni=Ni; 
			float pension=Pension;
			float accured=Accured; 
			float totalcost=cost;		
			float BaseSalary =DailyRate;
			float EmployerCost = (BaseSalary + (BaseSalary*(ni/100)) + (BaseSalary*(pension/100))) * (1+(accured/100));
			float ourValue = Math.round(EmployerCost * 100f) / 100f;
			System.out.println("ourValue upto 2 decimal is "+ourValue);	
			if(ourValue == totalcost)
			{
				flag=true;
			}
			else
				flag = false;
		}
		
		
		return flag;
	}
	
	
	public static void basedOnProRateRule(String ProRateRule, float PensionValidate, float NIValidate, float SalaryValidate,float WorkPatternContractualDaysValidate) {
		String settingproRateRule=ProRateRule;
//		settingproRateRule  = "260 Rule";
//		settingproRateRule  = "365 Rule";
//		settingproRateRule  = "WDR Rule";
		
		String[] a = settingproRateRule.split(" ");
		settingproRateRule = a[0];
		System.out.println(settingproRateRule);
		
	    float annualActualSalary = SalaryValidate;//1000f;
	    float pension = PensionValidate;//3f;
	    float ni = NIValidate;//13.8f;
		float totalWeeks = 52.14286f;
		float WorkPatternContractualDays =WorkPatternContractualDaysValidate;// 7;
		float dailyEmployerCost;
	    
		if(settingproRateRule == "260" || settingproRateRule == "365")
		{
			int proRateRule = Integer.parseInt(settingproRateRule);
			float dailyActualSalary = annualActualSalary / proRateRule;
			dailyEmployerCost = dailyActualSalary + (dailyActualSalary * (pension/100)) + (dailyActualSalary * (ni/100));
		}
		else
		{

			float CDIAYAPWP = totalWeeks * WorkPatternContractualDays;
			Float dailyActualSalary = annualActualSalary / CDIAYAPWP ;
			dailyEmployerCost = dailyActualSalary + (dailyActualSalary * (pension/100)) + (dailyActualSalary * (ni/100));

		}

	
		System.out.println("settingproRateRule = " +settingproRateRule);
		System.out.println("annualActualSalary = "+annualActualSalary);
		System.out.println("pension = "+pension);
		System.out.println("ni = "+ni);
		System.out.println("totalWeeks = "+totalWeeks);
		System.out.println("dailyEmployerCost = "+dailyEmployerCost);
	}
		

		
	
	
	
	
	
}
