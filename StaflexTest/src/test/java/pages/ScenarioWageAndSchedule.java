package pages;

import java.awt.HeadlessException;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.Assert;

import browser.Browser;
import locators.Locators;

public class ScenarioWageAndSchedule extends Browser {
	public static void main(String[] args) throws InterruptedException, IOException, HeadlessException, UnsupportedFlavorException {

//		String excelfilename = "ScenarioWageAndSchedule";
//		String excelFilePath = "C:\\Users\\Wenodo\\Downloads\\" + excelfilename + ".xlsx";
//		FileInputStream inputstream = new FileInputStream(excelFilePath);
//		XSSFWorkbook workbook = new XSSFWorkbook(inputstream);
//		XSSFSheet sheet = workbook.getSheet("Sheet1");
//		int rows = sheet.getLastRowNum();
//		System.out.println(rows);	
//		XSSFRow row = sheet.getRow(0);
//		XSSFCell cell = null;
//		int colNum = -1;
//		for (int r = 1; r < 2; r++) {				
		setDriver();
		getUrl("https://testing.wenodo.com");
		LoginPage.sendEmail("sophie@wiltonsholdings.com");
		LoginPage.sendPasswod("Test123");
		LoginPage.clickLoginButton();
		AppSuite.staflexxButton();
		Landing.clickManageEmployee();
		Landing.redirectEmployeeList();
//		colNum = getColumnName(row, "Employee");
//		String Employee=iterationAAstring(row, sheet, cell, colNum, rows, r);
		String Employee = "Andrejs Cickans";//Alexander Annan";
		Landing.clickEmployeePlaceholder(Employee);
		Landing.clickEmployeeThreeDots();
		Landing.clickEmployeeView();
		Wages.clickWagesTab();
		Wages.wagesPageClickOnEditButton();
		//Wages.wagesPageClearHourlyRateField();
//		colNum = getColumnName(row, "HourlyRate");
//		long HourlyRate=iterationAAlong(row, sheet, cell, colNum, rows, r);
		String HourlyRate = copyTextInClipbaord
		(Locators.wagesPageSendHourlyRateString()); //"365";//"15";
		Wages.wagesPageSendHourlyRate(HourlyRate+"");
		System.out.println("HourlyRate is "+HourlyRate);
		//Wages.wagesPageClearPensionField();
//		colNum = getColumnName(row, "Pension");
//		long Pension=iterationAAlong(row, sheet, cell, colNum, rows, r);
		String Pension =copyTextInClipbaord
				(Locators.wagesPageSendPensionString()); // "3"
		System.out.println("Pension is "+Pension);
		//Wages.wagesPageSendPension(Pension+"");
		//Wages.wagesPageClearEmployeeNIpercent();
//		colNum = getColumnName(row, "NIpercent");
//		long NIpercent=iterationAAlong(row, sheet, cell, colNum, rows, r);
		String NIpercent =copyTextInClipbaord
				(Locators.wagesPageSendEmployeeNIpercentString()); //"15";// "20";
		System.out.println("NIpercent is "+NIpercent);
		//Wages.wagesPageSendEmployeeNIpercent(NIpercent+"");
		//Wages.wagesPageClearHolidayAccruelPercent();
//		colNum = getColumnName(row, "HolidayAccured");
//		double HolidayAccured=iterationAAlong(row, sheet, cell, colNum, rows, r);
		String HolidayAccured = copyTextInClipbaord
				(Locators.wagesPageSendHolidayAccruelPercentString()); // "12.07";
		System.out.println("HolidayAccured is "+HolidayAccured);
		//Wages.wagesPageSendHolidayAccruelPercent(""+HolidayAccured);
		//Wages.wagesPageClickWgaesSaveButton();
		//Wages.wagesPageClickWagesDatePicker();
		//Wages.wagesPageClickDatePickerMonth();
		//Wages.wagesPageClickDatePickerYear();
//		colNum = getColumnName(row, "ModifiedDateExcel");
//		String ModifiedDateExcel=iterationAAstring(row, sheet, cell, colNum, rows, r);
//		System.out.println(ModifiedDateExcel);		
//		String[] parts = ModifiedDateExcel.split("/");
//        String ModifiedDateExcel1 =String.valueOf(Integer.parseInt(parts[0])); // Removes leading 0..  //parts[0];
//        System.out.println(ModifiedDateExcel1);        
//        String startmonthexcel = parts[1];
//        String startyearexcel = parts[2];		
		//String year = "2025";
		//String month = "Jul";
		//String date = "20";
//        String year=startyearexcel;
//		String month=startmonthexcel;
//		String date=ModifiedDateExcel1;		
		//Wages.wagesPageSendDatePickerYear(year);
		//Wages.wagesPageSendDatePickerMonth(month);
		//Wages.wagesPageSendDatePickerDate(date);
//		colNum = getColumnName(row, "wageComment");
//		String wageComment=iterationAAstring(row, sheet, cell, colNum, rows, r);
		//String wageComment = "checking the flow of wages for testing";
		//Wages.wagesPageSendComments(wageComment);
		//Wages.wagesPageClickSubmitButton();
		Schedule.clickOnScheduleTab();
		Schedule.searchEmployeeForSchedule(Employee);
		Schedule.clickEmployeeSchedulePlusIcon();
		Schedule.schedulePageClearDatePicker();
//		colNum = getColumnName(row, "ScheduleDateExcel");
//		String ScheduleDateExcel=iterationAAstring(row, sheet, cell, colNum, rows, r);
		String ScheduleDateExcel = "Jul 28, 2025";
		Schedule.schedulePageSendEmployeeScheduleDate(ScheduleDateExcel);
		Schedule.schedulePageClickTemplateDropdown();
//		colNum = getColumnName(row, "Template");
//		String Template=iterationAAstring(row, sheet, cell, colNum, rows, r);
		String Template = "Office 1";
		Schedule.schedulePageSelectTemplate(Template);
//		colNum = getColumnName(row, "scheduleComment");
//		String scheduleComment=iterationAAstring(row, sheet, cell, colNum, rows, r);
		String scheduleComment = "testing purpose only";
		Schedule.schedulePageClickCommentsTextfield(scheduleComment);
		Schedule.schedulePageClickRefreshButton();
		String Totalcost = Schedule.schedulePageGetTotalCosts();
		System.out.println("Total Cost is  " + Totalcost);
		Schedule.schedulePageClickSaveButton();
		
		
		float SalaryValidate=Float.parseFloat(HourlyRate);
		float NIValidate=Float.parseFloat(NIpercent);
		float PensionValidate=Float.parseFloat(Pension);
//		int [] TotalcostValidate=Totalcost.split(" ");
//		int TotalcostValid=(TotalcostValidate[1]);
		
		
	      String amount = Totalcost.replace("£", "").trim();
	      float cost=Float.parseFloat(amount);
	      System.out.println(cost);
		Assert.assertTrue(value(SalaryValidate, NIValidate, PensionValidate, cost));

		}
	
	
	
	
	public static boolean value(float salaryValidate,float nIValidate,float pensionValidate,float cost){

//	int salary=Salary; //365
//	int ni=NI; //15
//	int pension=Pension; //3
//	int rule = 260;// 260
//	float totalcost=cost;// 1.65
//	int extractedShiftCost = salary / rule;// 360/265 = 1.40
//	extractedShiftCost = extractedShiftCost + (extractedShiftCost * (ni/100)) + (extractedShiftCost * (pension/100));
//	// 1.40 = 1.40 + 0.21 + 0.042
//	// 1.65 = extractedShiftCost
//	System.out.println("inside method "+extractedShiftCost);
	
		
		float salary=salaryValidate;// 365;
		float ni=nIValidate;//15;
		float pension=pensionValidate;//3;
		float rule = 260;
		float totalcost=cost;//1.66;
//		float idk = 365f/260f;
//		System.out.println(idk);
		float extractedShiftCost = salary / rule;
		//System.out.println(extractedShiftCost);
		extractedShiftCost += (extractedShiftCost * (ni/100)) + (extractedShiftCost * (pension/100));
		//System.out.println("inside method "+extractedShiftCost);
		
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
	
	

}
