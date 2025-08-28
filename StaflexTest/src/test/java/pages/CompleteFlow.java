package pages;

import static org.testng.Assert.assertTrue;

import java.awt.HeadlessException;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.testng.Assert;

import browser.Browser;
import locators.Locators;

public class CompleteFlow extends Browser {
	public static void main(String[] args)
			throws InterruptedException, HeadlessException, UnsupportedFlavorException, IOException {
		setDriver();
		getUrl("https://testing.wenodo.com");
		LoginPage.sendEmail("anthony@staflexx.com");//adam@staflexx.com
		LoginPage.sendPasswod("Test123");
		LoginPage.clickLoginButton();
		AppSuite.staflexxButton();
		Landing.clickManageEmployee();
		Landing.redirectEmployeeList();
		String Employee = "Max Holmes";//"Abhishek M Thakur";//"Aditya M Reddy";
		Landing.clickEmployeePlaceholder(Employee);
		Landing.clickEmployeeThreeDots();
		Landing.clickEmployeeView();
		EmploymentInfo.clickEmploymentTab();
		Wages.wagesPageClickOnEditButton();
	
		Thread.sleep(1000);
		String includeInSchedule=Locators.IncludeInSchedule().getText();
		System.out.println(includeInSchedule);
		Thread.sleep(1000);
		if(includeInSchedule.trim().equalsIgnoreCase("No")) {
		
			System.out.println("*************************************************The Employee name "+ Employee + " dont have permission for 'Include In Schedule'.");
			driver.close();
		
		}
		else {
			
		}
		
		String workPatternAllocate = EmploymentInfo.workPatternAllocate();
//		System.out.println("Workpattern Fetch from EmploymentInfo page is -> " + workPatternAllocate);
		Wages.clickWagesTab();
		Wages.wagesPageClickOnEditButton();
		String PayType = Wages.PayType();// Salaried
		System.out.println("PayType is ---->>>> " + PayType);
		
		
	
		
		
		String HourlyRate =copyTextInClipbaord(Locators.wagesPageSendHourlyRateString());//"106"; //copyTextInClipbaord(Locators.wagesPageSendHourlyRateString());
//		Wages.wagesPageClearHourlyRateField();/////////
//		String HourlyRate ="1000";//"21070";
//		Wages.wagesPageSendHourlyRate(HourlyRate+"");
//		System.out.println("HourlyRate is "+HourlyRate);/////////
		
		
		
		System.out.println("HourlyRate is ---->>>> " + HourlyRate);
		String Pension = copyTextInClipbaord(Locators.wagesPageSendPensionString());
		System.out.println("Pension is ---->>>> " + Pension);
		String NIpercent = copyTextInClipbaord(Locators.wagesPageSendEmployeeNIpercentString());
		System.out.println("NIpercent is -> " + NIpercent);
		String HolidayAccured = copyTextInClipbaord(Locators.wagesPageSendHolidayAccruelPercentString());
		System.out.println("HolidayAccured is -> " + HolidayAccured);
		
		
		
		
		//to save wages/////////////
		
		Wages.wagesPageClickWgaesSaveButton();
		Wages.wagesPageClickWagesDatePicker();
		Wages.wagesPageClickDatePickerMonth();
		Wages.wagesPageClickDatePickerYear();
//		colNum = getColumnName(row, "ModifiedDateExcel");
//		String ModifiedDateExcel=iterationAAstring(row, sheet, cell, colNum, rows, r);
//		System.out.println(ModifiedDateExcel);		
//		String[] parts = ModifiedDateExcel.split("/");
//        String ModifiedDateExcel1 =String.valueOf(Integer.parseInt(parts[0])); // Removes leading 0..  //parts[0];
//        System.out.println(ModifiedDateExcel1);        
//        String startmonthexcel = parts[1];
//        String startyearexcel = parts[2];		
		String year = "2025";
		String month = "Jul";
		String date = "9";
//        String year=startyearexcel;
//		String month=startmonthexcel;
//		String date=ModifiedDateExcel1;		
		Wages.wagesPageSendDatePickerYear(year);
		Wages.wagesPageSendDatePickerMonth(month);
		Wages.wagesPageSendDatePickerDate(date);
//		colNum = getColumnName(row, "wageComment");
//		String wageComment=iterationAAstring(row, sheet, cell, colNum, rows, r);
		String wageComment = "checking the flow of wages for testing";
		Wages.wagesPageSendComments(wageComment);
		Wages.wagesPageClickSubmitButton();
		
		////////////////////////////
		
		
		
		
		
		
		float SalaryValidate=Float.parseFloat(HourlyRate);
		float NIValidate=Float.parseFloat(NIpercent);
		float PensionValidate=Float.parseFloat(Pension);
		float AccuredValidate=Float.parseFloat(HolidayAccured);
		
		
		String WorkPatternType = null;
		String SelectedCalender = null;
		String ProRateRule = null ;
		String WorkPatternContractualDays = null;
		float WorkPatternContractualDaysValidate =0.0f;
		if (PayType.equalsIgnoreCase("Salaried")) {
			EmploymentInfo.Setting();
			EmploymentInfo.HRbutton();
			EmploymentInfo.WorkPatternbutton();
			EmploymentInfo.selectDesiredWorkPattern(workPatternAllocate);
			 WorkPatternType = WorkPatternPage.WorkPatternType();
//			System.out.println("fetch WorkPatternType -> " + WorkPatternType);
			 SelectedCalender = WorkPatternPage.SelectedCalender();

			 ProRateRule = WorkPatternPage.ProRateRule();
//			System.out.println("fetch ProRateRule  -> " + ProRateRule);
	
		    WorkPatternContractualDays = copyTextInClipbaordElement(Locators.WorkPatternContractualDays());
//			System.out.println("fetch WorkPatternContractualDays  -> " + WorkPatternContractualDays);
			WorkPatternContractualDaysValidate=Float.parseFloat(WorkPatternContractualDays);


			} 
		
		
		
		
			Schedule.clickOnScheduleTab();
			Schedule.searchEmployeeForSchedule(Employee);
			Schedule.clickEmployeeSchedulePlusIcon();
			Schedule.schedulePageClearDatePicker();
			String ScheduleDateExcel = "Jul 23, 2025";
			Schedule.schedulePageSendEmployeeScheduleDate(ScheduleDateExcel);
			Schedule.schedulePageClickTemplateDropdown();
			String Template = "0 - 1";//Office 1";
			Schedule.schedulePageSelectTemplate(Template);
			String scheduleComment = "testing purpose only";
			Schedule.schedulePageClickCommentsTextfield(scheduleComment);
			Schedule.schedulePageClickRefreshButton();
			String Duration=Schedule.schedulePageGetTotalDuration();
//			System.out.println("Duration is -> "+Duration);
			int DurationInt=Schedule.returnTotalHoursInMin(Duration);
//			System.out.println(DurationInt);
			String Totalcost = Schedule.schedulePageGetTotalCosts();
//			System.out.println("Total Cost is  " + Totalcost);
			Schedule.schedulePageClickSaveButton();	
			float DurationValidate=DurationInt;
			DurationValidate=DurationValidate/60;
//			System.out.println(DurationValidate + " is the DurationValidate after /60");
			String amount = Totalcost.replace("£", "").replace(",", "").trim();
		    float cost=Float.parseFloat(amount);
		    System.out.println("cost(from schedule) in float is "+cost);
		    
		    if(PayType.equalsIgnoreCase("Salaried")) {
		        Assert.assertTrue(basedOnProRateRule(ProRateRule, PensionValidate, NIValidate, SalaryValidate, WorkPatternContractualDaysValidate, cost));

		        boolean Result =basedOnProRateRule(ProRateRule, PensionValidate, NIValidate, SalaryValidate, WorkPatternContractualDaysValidate, cost);
			    System.out.println();
			    System.out.println("Test Case " + Result);
		    }
		    else {
		    
		    
		    Assert.assertTrue(NewAbhilashFormula(PayType, SalaryValidate, DurationValidate, NIValidate, PensionValidate, AccuredValidate, cost));
		    boolean Result = NewAbhilashFormula(PayType, SalaryValidate, DurationValidate, NIValidate, PensionValidate, AccuredValidate, cost);
		    System.out.println();
		    System.out.println("Test Case " + Result);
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
//			System.out.println(BaseSalary + "Base Salary");
			float EmployerCost = (BaseSalary + (BaseSalary*(ni/100)) + (BaseSalary*(pension/100))) * (1+(accured/100));
			float ourValue = Math.round(EmployerCost * 100f) / 100f;
//			System.out.println("ourValue upto 2 decimal is "+ourValue);	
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
	
	
	public static boolean basedOnProRateRule(String ProRateRule, float PensionValidate, float NIValidate, float SalaryValidate,float WorkPatternContractualDaysValidate, float cost) {
		String settingproRateRule=ProRateRule;
//		settingproRateRule  = "260 Rule";
//		settingproRateRule  = "365 Rule";
//		settingproRateRule  = "WDR Rule";
		
		String[] a = settingproRateRule.split(" ");
		settingproRateRule = a[0];
		System.out.println(settingproRateRule);
		
		boolean flag=false;
		float totalcost=cost;
	    float annualActualSalary = SalaryValidate;//1000f;
	    float pension = PensionValidate;//3f;
	    float ni = NIValidate;//13.8f;
		float totalWeeks = 52f;
		float WorkPatternContractualDays =WorkPatternContractualDaysValidate;// 7;
		float dailyEmployerCost;
	    
		
		if(settingproRateRule.equals("260") || settingproRateRule.equals("365"))
		{
			System.out.println("inside 260 or 365 rule funtion");
//			int proRateRule = Integer.parseInt(settingproRateRule);
			float proRateRule = Integer.parseInt(settingproRateRule);
			float dailyActualSalary = annualActualSalary / proRateRule;
			
			System.out.println(dailyActualSalary + "dailyActualSalary");
			System.out.println((dailyActualSalary * (pension/100)) + "(dailyActualSalary * (pension/100))");
			System.out.println((dailyActualSalary * (ni/100)) + "(dailyActualSalary * (ni/100))");
			
			dailyEmployerCost = dailyActualSalary + (dailyActualSalary * (pension/100)) + (dailyActualSalary * (ni/100));
			System.out.println(dailyEmployerCost + "dailyEmployerCost");
			float ourValue = Math.round(dailyEmployerCost * 100f) / 100f;
			System.out.println("Rounding off our value till 2 decimal places "+ourValue);	
			if(ourValue == totalcost)
			{
				flag=true;
			}
			else
				flag = false;
		}
		
		
		
		else
		{
			System.out.println("inside WDR rule funtion");

			float CDIAYAPWP = totalWeeks * WorkPatternContractualDays;
			float dailyActualSalary = annualActualSalary / CDIAYAPWP ;
			dailyEmployerCost = dailyActualSalary + (dailyActualSalary * (pension/100)) + (dailyActualSalary * (ni/100));
			float ourValue = Math.round(dailyEmployerCost * 100f) / 100f;
			System.out.println("ourValue upto 2 decimal is "+ourValue);	
			if(ourValue == totalcost)
			{
				flag=true;
			}
			else
				flag = false;
		}
			
		

		
		System.out.println("settingproRateRule = " +settingproRateRule);
		System.out.println("annualActualSalary = "+annualActualSalary);
		System.out.println("pension = "+pension);
		System.out.println("ni = "+ni);
		System.out.println("totalWeeks = "+totalWeeks);
		System.out.println("dailyEmployerCost = "+dailyEmployerCost);
		
		return flag;
	}
		

		
	
	
	

}
