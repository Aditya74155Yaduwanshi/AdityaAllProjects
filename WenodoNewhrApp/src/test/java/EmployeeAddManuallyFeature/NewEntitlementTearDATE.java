package EmployeeAddManuallyFeature;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.*;
import java.io.File;
import java.io.FileInputStream;

import com.aventstack.extentreports.utils.DateUtil;
import com.google.common.collect.Table.Cell;

public class NewEntitlementTearDATE extends UtilityComponent {
		public NewEntitlementTearDATE(WebDriver driver) {	
			super(driver);
		}
		public static void main(String[] args) throws IOException {	
		String excelfilename="WiltonsAutomation30";  //Autu20Emp    //CompleteAutomation  //30Rolye //AkashHELP //WiltonsAutomation
		String excelFilePath="C:\\Users\\Wenodo\\Downloads\\"+excelfilename+".xlsx";
		//// String excelFilePath="C:\\Users\\Wenodo\\Downloads\\Aaadi\\  *  CompleteAutomation.xlsx"; not working.
		FileInputStream inputstream=new FileInputStream(excelFilePath);			
		XSSFWorkbook workbook=new XSSFWorkbook(inputstream);				
		XSSFSheet sheet= workbook.getSheet("Sheet1");
		
		//try {		
		int rows=sheet.getLastRowNum();
		//System.out.println(rows);

		//int cols=sheet.getRow(1).getLastCellNum();
		//for(int r=1;r<=1;r++) {//1
		//	XSSFRow row=sheet.getRow(r);r
						XSSFRow rowaa=sheet.getRow(0);// this will help you to do the execution
						XSSFCell cell =null;		
						int colNum=-1;
						for(int r=1;r<rows;r++) {  //21   //11   //31
							
						/////	try {
					
	/*					
	// therefore to handle this exception we use try and catch...
	colNum = getColumnName(rowaa, "Date of birth");
							
//							 String NIq=iterationAAstring(rowaa, sheet, cell, colNum, rows, r);//							waitForElementToAppear(350);
//	System.out.println(NIq);						    
	rowaa=sheet.getRow(r);
	cell=rowaa.getCell(colNum);
	System.out.println(colNum);
	String variable=cell.getStringCellValue();
	System.out.println(variable);
								
	/*		// TO GET COLUMN NUMBER BY COLUMN NAME..				
//	String excelfilename="WiltonsAutomation30";
//	        String filePath = "C:\\Users\\Wenodo\\Downloads\\"+excelfilename+".xlsx";;  // Provide the correct file path
//	        String sheetName = "Sheet1";             // Provide the correct sheet name
//	        String columnName = "Effective";    //Column 'Date of birth' is at index: 7    // Specify the column name to find
//
//	        int columnIndex = getColumnIndex(filePath, sheetName, columnName);
//
//	        if (columnIndex != -1) {
//	            System.out.println("Column '" + columnName + "' is at index: " + columnIndex);
//	        } else {
//	            System.out.println("Column '" + columnName + "' not found in the sheet.");
//	        }
//	    }
//
//	    public static int getColumnIndex(String filePath, String sheetName, String columnName) {
//	        try {
//	            // Load the Excel file
//	            FileInputStream file = new FileInputStream(new File(filePath));
//	            XSSFWorkbook workbook = new XSSFWorkbook(file);
//	            XSSFSheet sheet = workbook.getSheet(sheetName);
//
//	            // Get the first row (header row)
//	            XSSFRow headerRow = sheet.getRow(0);
//
//	            if (headerRow != null) {
//	                // Loop through the first row to find the column name
//	                for (int col = 0; col < headerRow.getLastCellNum(); col++) {
//	                    XSSFCell cell = headerRow.getCell(col);
//	                    if (cell != null && cell.getCellType() == CellType.STRING) {
//	                        if (cell.getStringCellValue().trim().equalsIgnoreCase(columnName)) {
//	                            workbook.close();
//	                            return col;  // Return the column index if found
//	                        }
//	                    }
//	                }
//	            }
//
//	            workbook.close();
//	        } catch (Exception e) {
//	            e.printStackTrace();
//	        }
//	        return -1; // Return -1 if the column is not found
//	    }					*/
							
			/*  OUR VERSION TO GET COLUMN NUMBER BY COLUMN NAME				
//						String excelfilename="WiltonsAutomation30";
//				        String filePath = "C:\\Users\\Wenodo\\Downloads\\"+excelfilename+".xlsx";;  // Provide the correct file path
//				        String sheetName = "Sheet1";             // Provide the correct sheet name
				        String columnName = "Date of birth";    //Column 'Date of birth' is at index: 7    // Specify the column name to find

				         colNum = getColumnIndex(rowaa,columnName);

						 String NIq=iterationAAstring(rowaa, sheet, cell, colNum, rows, r);//							waitForElementToAppear(350);
							System.out.println(NIq);			        
				        
				        if (colNum != -1) {
				            System.out.println("Column '" + columnName + "' is at index: " + colNum);
				        } else {
				         System.out.println("Column '" + columnName + "' not found in the sheet.");
				        }
				    
						}}
				    public static int getColumnIndex(XSSFRow rowaa,String columnName) {
			            // Get the first row (header row)
				          //  XSSFRow headerRow = sheet.getRow(0);
							int colo=0;
							
				            if (rowaa != null) {
				                // Loop through the first row to find the column name
				                for ( int col = 0; col < rowaa.getLastCellNum(); col++) {
				                    XSSFCell cell = rowaa.getCell(col);
				                    if (cell != null && cell.getCellType() == CellType.STRING) {
				                        if (cell.getStringCellValue().trim().equalsIgnoreCase(columnName)) {
				                           
				                        	colo=col; // Return the column index if found
				                        }
				                    }
				                }
				            }
							return colo;						
							
				    } */
//}			 

//	        // Fetch row and column (assuming date is in row 1, column 0)
//	       // XSSFRow row = sheet.getRow(3);
//			XSSFRow row = sheet.getRow(r);
//		///////	XSSFCell cello = row.getCell(56);  // Change column index as per your Excel	
			
//			colNum = getColumnIndex(rowaa, "Effective");
//			XSSFCell cello = row.getCell(colNum);  // Change column index as per your Excel
//							
			//			System.out.println(colNum);
//			//XSSFCell cello = row.getCell(colNum);  // Change column index as per your Excel

			//  try {
				XSSFRow row = sheet.getRow(r);
	        	colNum = getColumnIndex(rowaa, "Effective");
				XSSFCell cello = row.getCell(colNum); 
	        // Check if the cell contains a date
	        if (cello != null && cello.getCellType() == CellType.NUMERIC ) {
	            // Convert cell value to date
	            Date dateValue = cello.getDateCellValue();
	            SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");  // Change format if needed
	            String formattedDate = dateFormat.format(dateValue);
	            System.out.println("Formatted Date from Excel: " + formattedDate);
	        } 
//	            else {
//	            System.out.println("Cell does not contain a valid date.");
//	        }
					
		}
		
}
		
}		
		
		
		
		



