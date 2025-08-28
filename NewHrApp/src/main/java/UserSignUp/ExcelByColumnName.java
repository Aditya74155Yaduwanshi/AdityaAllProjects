package UserSignUp;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelByColumnName {
	public static void main(String[] args) throws IOException {
		
	
	String excelFilePath="C:\\Users\\Wenodo\\Downloads\\Employees2.xlsx";
	FileInputStream inputstream=new FileInputStream(excelFilePath);			
	XSSFWorkbook workbook=new XSSFWorkbook(inputstream);				
	XSSFSheet sheet= workbook.getSheet("Sheet1");
	int rows=sheet.getLastRowNum();
//	int cols=sheet.getRow(1).getLastCellNum();
//	for(int r=6;r<rows;r++) {
//		
//		
//		XSSFRow row=sheet.getRow(r);
//	
//		XSSFCell cell0=row.getCell(1);
//		String vname=cell0.getStringCellValue();
//		
	
		XSSFRow row=sheet.getRow(0);
		XSSFCell cell =null;
		
		
		int colNum=-1;
//		for(int i=0;i<row.getLastCellNum();i++) {
//			if(row.getCell(i).getStringCellValue().trim().equals("Additional Contact Email")) {
//				colNum=i;
//			}
//		}		
		 
//		for(int r=1;r<rows;r++) {///////////////////////////////////////////////////////////
//
//		row=sheet.getRow(r);
//		cell=row.getCell(colNum);
//		
//		String variable=cell.getStringCellValue();
//		System.out.println(variable);	
//		}
		for(int r=1;r<=rows;r++) {///////////////////////////////////////////////////////////
	
		// Selenium starts here
			
		colNum = getColumnName(row, "Email");
	    String aaa=	iterationAAstring(row, sheet, cell, colNum, rows, r);  //also return it & store in variable eg>Email,Firstname.
		System.out.println(aaa+"$%&^&*$$$$Adi");
		
//		colNum = getColumnName(row, "Account Number");
//		iteration(row, sheet, cell, colNum, rows,r);
		//Exception in thread "main" java.lang.IllegalStateException: Cannot get a STRING value from a NUMERIC cell
		colNum = getColumnName(row, "Post Code");
		iterationAAlong(row, sheet, cell, colNum, rows, r);  //rows,rows nhi ,make it rows,r.
		colNum = getColumnName(row, "Account Number");
		iterationAAlong(row, sheet, cell, colNum, rows, r);
//		colNum = getColumnName(row, "SortCode");
//		iteration(row, sheet, cell, colNum, rows,r);
		//Exception in thread "main" java.lang.IllegalStateException: Cannot get a STRING value from a NUMERIC cell	
		

		colNum = getColumnName(row, "Gender");
		iterationAAstring(row, sheet, cell, colNum, rows, r);
		colNum = getColumnName(row, "Known As");
		iterationAAstring(row, sheet, cell, colNum, rows, r);
		colNum = getColumnName(row, "Secondary Phone");// It runs because in there also its accepting(taking)
		iterationAAstring(row, sheet, cell, colNum, rows, r);// number as a String format.
		
		
		}
		workbook.close();
		inputstream.close();
  }
	
	
	
	
	
	
	
	
	public static int getColumnName(XSSFRow row,String Adicolumn) {
		int colNum=-1;
		for(int i=0;i<row.getLastCellNum();i++) {
			if(row.getCell(i).getStringCellValue().trim().equals(Adicolumn)) {
				colNum=i;
			}
		}
		return colNum;
		
	}
	public static String iterationAAstring(XSSFRow row,XSSFSheet sheet,XSSFCell cell,int colNum,int rows,int r) {
		//for(int r=1;r<rows;r++) {///////////////////////////////////////////////////////////

			row=sheet.getRow(r);
			cell=row.getCell(colNum);
			
			String variable=cell.getStringCellValue();
			System.out.println(variable);
			return variable;	
			}
	//}
	
	public static void iterationAAlong(XSSFRow row,XSSFSheet sheet,XSSFCell cell,int colNum,int rows,int r) {
		//for(int r=1;r<rows;r++) {///////////////////////////////////////////////////////////

			row=sheet.getRow(r);
			cell=row.getCell(colNum);
			
			long variable=(long) cell.getNumericCellValue();
			System.out.println(variable);	//(variable+"");
			}
	//}
	
	
	
	
}
