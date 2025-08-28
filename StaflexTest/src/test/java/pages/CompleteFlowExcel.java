package pages;

import static org.testng.Assert.assertTrue;

import java.awt.HeadlessException;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;

import browser.Browser;
import locators.Locators;

public class CompleteFlowExcel extends Browser {
	public static void main(String[] args)
			throws InterruptedException, HeadlessException, UnsupportedFlavorException, IOException {
		
		String excelfilename = "Book12345";
		String excelFilePath = "C:\\Users\\Wenodo\\Downloads\\" + excelfilename + ".xlsx";
		FileInputStream inputstream = new FileInputStream(excelFilePath);
		XSSFWorkbook workbook = new XSSFWorkbook(inputstream);
		XSSFSheet sheet = workbook.getSheet("Sheet1");
		int rows = sheet.getLastRowNum();
		System.out.println(rows);	
		XSSFRow row = sheet.getRow(0);
		XSSFCell cell = null;
		int colNum = -1;
		String Employee = null;
		float cost = 0;
		float FormulaValue=0;
		
		for (int r = 1; r <=rows; r++) {
			
		System.out.println("the row num is "+r);
		setDriver();
		getUrl("https://testing.wenodo.com");
		LoginPage.sendEmail("anthony@staflexx.com");//adam@staflexx.com
		LoginPage.sendPasswod("Test123");
		LoginPage.clickLoginButton();
		AppSuite.staflexxButton();
		
		try {
		
		Landing.clickManageEmployee();
		Landing.redirectEmployeeList();
		colNum = getColumnName(row, "EmployeeName");
		 Employee=iterationAAstring(row, sheet, cell, colNum, rows, r);
		 System.out.println(Employee);
		//String Employee = "Abhishek M Thakur";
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
			int rowNum = r; int colNumAdi = 12;//9 
			  XSSFRow  row2 = sheet.getRow(rowNum); 
			  XSSFCell	 cell2 = (XSSFCell) row2.createCell(colNumAdi);
			  cell2.setCellValue("Not Include in Schedule	"); 
			  FileOutputStream fos = new FileOutputStream(excelFilePath); 
			  workbook.write(fos);
			System.out.println("*************************************************The Employee name "+ Employee + " dont have permission for 'Include In Schedule'.");
			driver.close();
			continue;
		}
		else {
			
		}

		String workPatternAllocate = EmploymentInfo.workPatternAllocate();
//		System.out.println("Workpattern Fetch from EmploymentInfo page is -> " + workPatternAllocate);
		Wages.clickWagesTab();
		Wages.wagesPageClickOnEditButton();
		//edit paytype from excel.
		Wages.wagesPageClickOnPaytypedropdown();
		colNum = getColumnName(row, "PayTypeExcel");
		String paytypeExcel=iterationAAstring(row, sheet, cell, colNum, rows, r);
		System.out.println(paytypeExcel);
		String PayType=paytypeExcel;
		Wages.wagesPageClickOnselectedPaytypeIndropdown(PayType);
		//String PayType = Wages.PayType();// Salaried
		System.out.println("PayType is ---->>>> " + PayType);
		
	
			
		Wages.wagesPageClearHourlyRateField();/////////
		colNum = getColumnName(row, "HourlyRate");
		float HourlyRateExcel=iterationAAFloat(row, sheet, cell, colNum, rows, r);
		String HourlyRate =HourlyRateExcel+"";//"21070";
		System.out.println("HourlyRate is "+HourlyRate);		
		Wages.wagesPageSendHourlyRate(HourlyRate+"");
		
		Wages.wagesPageClearPensionField();
		colNum = getColumnName(row, "Pension");
		float PensionExcel=iterationAAFloat(row, sheet, cell, colNum, rows, r);
		String Pension =PensionExcel+"";
		System.out.println("Pension is "+Pension);		
		Wages.wagesPageSendPension(Pension+"");

		Wages.wagesPageClearEmployeeNIpercent();
		colNum = getColumnName(row, "NIpercent");
		float NIpercentExcel=iterationAAFloat(row, sheet, cell, colNum, rows, r);
		String NIpercent =NIpercentExcel+"";
		System.out.println("NIpercent is "+NIpercent);		
		Wages.wagesPageSendEmployeeNIpercent(NIpercent+"");

		Wages.wagesPageClearHolidayAccruelPercent();
		colNum = getColumnName(row, "HolidayAccured");
		float HolidayAccuredExcel=iterationAAFloat(row, sheet, cell, colNum, rows, r);
		String HolidayAccured = HolidayAccuredExcel+"";
		System.out.println("HolidayAccured is "+HolidayAccured);
		Wages.wagesPageSendHolidayAccruelPercent(""+HolidayAccured);

		
		
		
		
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
			String ScheduleDateExcel = "Jul 24, 2025";
			  int rowNuma2 = r; int colNumAdia2 = 6; 
			  XSSFRow  row2a2 = sheet.getRow(rowNuma2); 
			  XSSFCell	 cell2a2 = (XSSFCell) row2a2.createCell(colNumAdia2);
			  cell2a2.setCellValue(ScheduleDateExcel); 
			  FileOutputStream fosa2 = new FileOutputStream(excelFilePath); 
			  workbook.write(fosa2);
			Schedule.schedulePageSendEmployeeScheduleDate(ScheduleDateExcel);
			Schedule.schedulePageClickTemplateDropdown();
			String Template = "0 - 1";//Office 1";
			Schedule.schedulePageSelectTemplate(Template);
			String scheduleComment = "testing purpose only";
			Schedule.schedulePageClickCommentsTextfield(scheduleComment);
			Schedule.schedulePageClickRefreshButton();
			String Duration=Schedule.schedulePageGetTotalDuration();
			////String Duration = Approvedduration=((//div[@class="col-xxl-10 col-md-10 col-xl-10 ipad_column_auto"])[2]//span)[3]
//			System.out.println("Duration is -> "+Duration);*************************
			int DurationInt=Schedule.returnTotalHoursInMin(Duration);
//			System.out.println(DurationInt);
			String Totalcost = Schedule.schedulePageGetTotalCosts();
			////String ApprovedTotalCost= Totalcost=(//div[@class="col-xxl col-md col-xl ipad_column_auto"]//span)[3]
//			System.out.println("Total Cost is  " + Totalcost);**********************
			Schedule.schedulePageClickSaveButton();	
			float DurationValidate=DurationInt;
			DurationValidate=DurationValidate/60;
			  int rowNuma1 = r; int colNumAdia1 = 7; 
			  XSSFRow  row2a1 = sheet.getRow(rowNuma1); 
			  XSSFCell	 cell2a1 = (XSSFCell) row2a1.createCell(colNumAdia1);
			  cell2a1.setCellValue(DurationValidate); 
			  FileOutputStream fosa1 = new FileOutputStream(excelFilePath); 
			  workbook.write(fosa1);
			System.out.println(DurationValidate + " is the DurationValidate after /60");
			String amount = Totalcost.replace("£", "").replace(",", "").trim();
		   // float cost=Float.parseFloat(amount);
		     cost=Float.parseFloat(amount);
		    System.out.println("cost(from schedule) in float is "+cost);
		    
		    if(PayType.equalsIgnoreCase("Salaried")) {
		       FormulaValue=basedOnProRateRuleReturnFloat(ProRateRule, PensionValidate, NIValidate, SalaryValidate, WorkPatternContractualDaysValidate, cost);
			   System.out.println("FormulaValue in float is "+FormulaValue);

		    //   Assert.assertTrue(basedOnProRateRule(ProRateRule, PensionValidate, NIValidate, SalaryValidate, WorkPatternContractualDaysValidate, cost));

		        boolean Result =basedOnProRateRule(ProRateRule, PensionValidate, NIValidate, SalaryValidate, WorkPatternContractualDaysValidate, cost);
			    System.out.println();
			    System.out.println("Test Case " + Result);
			    int rowNum = r; int colNumAdi = 10; 
				  XSSFRow  row2 = sheet.getRow(rowNum); 
				  XSSFCell	 cell2 = (XSSFCell) row2.createCell(colNumAdi);
				  cell2.setCellValue(Result); 
				  FileOutputStream fos = new FileOutputStream(excelFilePath); 
				  workbook.write(fos);
		    }
		    else {
		    
		    	 FormulaValue=NewAbhilashFormulaReturnfloat(PayType, SalaryValidate, DurationValidate, NIValidate, PensionValidate, AccuredValidate, cost);
				 System.out.println("FormulaValue in float is "+FormulaValue);

		  //  Assert.assertTrue(NewAbhilashFormula(PayType, SalaryValidate, DurationValidate, NIValidate, PensionValidate, AccuredValidate, cost));
		    boolean Result = NewAbhilashFormula(PayType, SalaryValidate, DurationValidate, NIValidate, PensionValidate, AccuredValidate, cost);
		    System.out.println();
		    System.out.println("Test Case " + Result);
		    int rowNum = r; int colNumAdi = 10; 
			  XSSFRow  row2 = sheet.getRow(rowNum); 
			  XSSFCell	 cell2 = (XSSFCell) row2.createCell(colNumAdi);
			  cell2.setCellValue(Result); 
			  FileOutputStream fos = new FileOutputStream(excelFilePath); 
			  workbook.write(fos);
		    }
		    driver.close();
		    
		    int rowNum = r; int colNumAdi = 8; 
			  XSSFRow  row2 = sheet.getRow(rowNum); 
			  XSSFCell	 cell2 = (XSSFCell) row2.createCell(colNumAdi);
			  cell2.setCellValue(FormulaValue); 
			  FileOutputStream fos = new FileOutputStream(excelFilePath); 
			  workbook.write(fos);
			 
			  XSSFCell	 cell3 = (XSSFCell) row2.createCell(colNumAdi+1);
			  cell3.setCellValue(cost); 
			  FileOutputStream fos2 = new FileOutputStream(excelFilePath); 
			  workbook.write(fos2);
		
		}
		catch (Exception e) {
			
			  int rowNum = r; int colNumAdi = 8; 
			  XSSFRow  row2 = sheet.getRow(rowNum); 
			  XSSFCell	 cell2 = (XSSFCell) row2.createCell(colNumAdi);
			  cell2.setCellValue("error"); 
			  FileOutputStream fos = new FileOutputStream(excelFilePath); 
			  workbook.write(fos);
			 
			  XSSFCell	 cell3 = (XSSFCell) row2.createCell(colNumAdi+1);
			  cell3.setCellValue("error"); 
			  FileOutputStream fos2 = new FileOutputStream(excelFilePath); 
			  workbook.write(fos2);
			System.out.println("*************************************************The Employee name "+ Employee + " is not passed.");
			e.printStackTrace();
			
		}
	}//for loop ends here.
		workbook.close();
		inputstream.close();

	
	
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
	
	public static float NewAbhilashFormulaReturnfloat(String Paytype, float Rate,float Duration,float Ni,float Pension,float Accured,float cost){		
		boolean flag = false;
		float ourValue = 0;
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
			 ourValue = Math.round(EmployerCost * 100f) / 100f;
//			System.out.println("ourValue upto 2 decimal is "+ourValue);	
			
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
			 ourValue = Math.round(EmployerCost * 100f) / 100f;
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
			ourValue = Math.round(EmployerCost * 100f) / 100f;
			System.out.println("ourValue upto 2 decimal is "+ourValue);	
			
		
		
		return ourValue;
	}
		
		return ourValue;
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
		

	public static float basedOnProRateRuleReturnFloat(String ProRateRule, float PensionValidate, float NIValidate, float SalaryValidate,float WorkPatternContractualDaysValidate, float cost) {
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
			
			return ourValue;
		}
		
		
		
		else
		{
			System.out.println("inside WDR rule funtion");

			float CDIAYAPWP = totalWeeks * WorkPatternContractualDays;
			float dailyActualSalary = annualActualSalary / CDIAYAPWP ;
			dailyEmployerCost = dailyActualSalary + (dailyActualSalary * (pension/100)) + (dailyActualSalary * (ni/100));
			float ourValue = Math.round(dailyEmployerCost * 100f) / 100f;
			System.out.println("ourValue upto 2 decimal is "+ourValue);	
			
			
		

		
		System.out.println("settingproRateRule = " +settingproRateRule);
		System.out.println("annualActualSalary = "+annualActualSalary);
		System.out.println("pension = "+pension);
		System.out.println("ni = "+ni);
		System.out.println("totalWeeks = "+totalWeeks);
		System.out.println("dailyEmployerCost = "+dailyEmployerCost);
		
		return ourValue;
		}		
		}
	public static String iterationAAstring(XSSFRow row, XSSFSheet sheet, XSSFCell cell, int colNum, int rows, int r) {
		
		row = sheet.getRow(r);
		cell = row.getCell(colNum);
		String variable = cell.getStringCellValue();
		return variable;
	}
	public static int getColumnName(XSSFRow row, String Adicolumn) {
		
		int colNum = -1;
		for (int i = 0; i < row.getLastCellNum(); i++) {
			if (row.getCell(i).getStringCellValue().trim().equalsIgnoreCase(Adicolumn)) {
				colNum = i;
			}
		}
		return colNum;
	}
	
	public static long iterationAAlong(XSSFRow row, XSSFSheet sheet, XSSFCell cell, int colNum, int rows, int r) {
		row = sheet.getRow(r);
		cell = row.getCell(colNum);

		long variable = (long) cell.getNumericCellValue();
		return variable;
	}
	
	public static float iterationAAFloat(XSSFRow row, XSSFSheet sheet, XSSFCell cell, int colNum, int rows, int r) {
		row = sheet.getRow(r);
		cell = row.getCell(colNum);

		float variable = (float) cell.getNumericCellValue();
		return variable;
	}
	

}
