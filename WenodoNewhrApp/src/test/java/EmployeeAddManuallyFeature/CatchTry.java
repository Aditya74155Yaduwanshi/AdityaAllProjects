package EmployeeAddManuallyFeature;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;

public class CatchTry extends UtilityComponent {
	public CatchTry(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) throws IOException {

		String excelfilename = "Book1111"; // Autu20Emp //CompleteAutomation //30Rolye //AkashHELP //WiltonsAutomation
		String excelFilePath = "C:\\Users\\Wenodo\\Downloads\\" + excelfilename + ".xlsx";
		//// String excelFilePath="C:\\Users\\Wenodo\\Downloads\\Aaadi\\ *
		//// CompleteAutomation.xlsx"; not working.
		FileInputStream inputstream = new FileInputStream(excelFilePath);
		XSSFWorkbook workbook = new XSSFWorkbook(inputstream);
		XSSFSheet sheet = workbook.getSheet("Sheet1");

		// try {

		int rows = sheet.getLastRowNum();
		System.out.println(rows);

		// int cols=sheet.getRow(1).getLastCellNum();
		// for(int r=1;r<=1;r++) {//1
		// XSSFRow row=sheet.getRow(r);r
		XSSFRow rowaa = sheet.getRow(0);// this will help you to do the execution
		XSSFCell cell = null;
		int colNum = -1;
		for (int r = 1; r < rows; r++) { // 21 //11 //31

			try {

				// therefore to handle this exception we use try and catch...
				colNum = getColumnName(rowaa, "Start Date*");

				String NIq = iterationAAstring(rowaa, sheet, cell, colNum, rows, r);// waitForElementToAppear(350);
				System.out.println(NIq);

				workbook.close();
				inputstream.close();
			}

			catch (Exception e) {
				// TODO: handle exception

				// Fetch row and column (assuming date is in row 1, column 0)
				// XSSFRow row = sheet.getRow(3);
				XSSFRow row = sheet.getRow(r);
				XSSFCell cello = row.getCell(20); // Change column index as per your Excel

				// Check if the cell contains a date
				// if (cell != null && cell.getCellType() == CellType.NUMERIC &&
				// DateUtil.isCellDateFormatted(cell)) {
				// Convert cell value to date
				Date dateValue = cello.getDateCellValue();
				SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy"); // Change format if needed
				String formattedDate = dateFormat.format(dateValue);
				System.out.println("Formatted Date from Excel: " + formattedDate);
//	        } else {
//	            System.out.println("Cell does not contain a valid date.");
//	        }

			}

		}

	}

}
