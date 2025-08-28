package EmployeeAddManuallyFeature;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;

//public class CheckingExcelPhoneNoAlphabet extends UtilityComponent{

//	public CheckingExcelPhoneNoAlphabet(WebDriver driver) {
//		super(driver);
//		// TODO Auto-generated constructor stub
//	}
//
//	public static void main(String[] args) throws IOException {
//			
//		
//		
//		String excelfilename="Book1111";  //Autu20Emp    //CompleteAutomation  //30Rolye //AkashHELP //WiltonsAutomation
//		String excelFilePath="C:\\Users\\Wenodo\\Downloads\\"+excelfilename+".xlsx";
//		//// String excelFilePath="C:\\Users\\Wenodo\\Downloads\\Aaadi\\  *  CompleteAutomation.xlsx"; not working.
//		FileInputStream inputstream=new FileInputStream(excelFilePath);			
//		XSSFWorkbook workbook=new XSSFWorkbook(inputstream);				
//		XSSFSheet sheet= workbook.getSheet("Sheet1");
//		int rows=sheet.getLastRowNum();
//		System.out.println(rows);
//
//		//int cols=sheet.getRow(1).getLastCellNum();
//		//for(int r=1;r<=1;r++) {//1
//		//	XSSFRow row=sheet.getRow(r);r
//						XSSFRow row=sheet.getRow(0);// this will help you to do the execution
//						XSSFCell cell =null;		
//						int colNum=-1;
//						for(int r=1;r<rows;r++) {  //21   //11   //31
//	
//							
////							  colNum = getColumnName(row, "Mobile No");
////							  long NI=iterationAAlong(row, sheet, cell, colNum, rows, r);//							waitForElementToAppear(350);
//	//System.out.println(NI);						    
//							
//		
//							
//
////							 colNum = getColumnName(row, "Start Date*");							
////							 String NI=iterationAAstring(row, sheet, cell, colNum, rows, r);//							waitForElementToAppear(350);
////	System.out.println(NI+"");					    
////			//Exception in thread "main" java.lang.IllegalStateException: Cannot get a STRING value from a NUMERIC cell										
//							
//	
//							
//							
//	// therefore to handle this exception we use try and catch...
//	colNum = getColumnName(row, "Start Date*");
//							 try {
//							 String NIq=iterationAAstring(row, sheet, cell, colNum, rows, r);//							waitForElementToAppear(350);
//	System.out.println(NIq);						    
//							 } 
//							 catch (Exception e) {
////								// TODO: handle exception
////								 long NIq=iterationAAlong(row, sheet, cell, colNum, rows, r);//							waitForElementToAppear(350);
////									System.out.println(NIq+"");						    
//
//								 
//								
//							               
//								 cell=row.getCell(colNum);// adi has taken from iterationAA ();
//								// XSSFRow row = sheet.getRow(1);
//						        XSSFCell celloo = row.getCell(20);
//								 		Date dateValue = celloo.getDateCellValue();
//							            SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");  // Change format if needed
//							            String formattedDate = dateFormat.format(dateValue);
//							            System.out.println("Formatted Date from Excel: " + formattedDate);
//								 
//							}
//				
//
//							 
//							 
//		workbook.close();
//		inputstream.close();
//	}	
//	}		
//}

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class CheckingExcelPhoneNoAlphabet {
	public static void main(String[] args) throws IOException {
		// Path to the Excel file

		String filePath = "C:\\Users\\Wenodo\\Downloads\\Book1111.xlsx";

		// Open the Excel file
		FileInputStream fileInputStream = new FileInputStream(filePath);
		XSSFWorkbook workbook = new XSSFWorkbook(fileInputStream);
		XSSFSheet sheet = workbook.getSheet("Sheet1"); // Change sheet name if needed

		// Fetch row and column (assuming date is in row 1, column 0)
		XSSFRow row = sheet.getRow(3);
		XSSFCell cell = row.getCell(20); // Change column index as per your Excel

		// Check if the cell contains a date
		// if (cell != null && cell.getCellType() == CellType.NUMERIC &&
		// DateUtil.isCellDateFormatted(cell)) {
		// Convert cell value to date
		Date dateValue = cell.getDateCellValue();
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy"); // Change format if needed
		String formattedDate = dateFormat.format(dateValue);
		System.out.println("Formatted Date from Excel: " + formattedDate);
//        } else {
//            System.out.println("Cell does not contain a valid date.");
//        }

		// Close resources
		workbook.close();
		fileInputStream.close();

	}
}
