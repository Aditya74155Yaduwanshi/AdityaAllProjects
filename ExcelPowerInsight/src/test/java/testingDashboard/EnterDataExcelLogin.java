package testingDashboard;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;

public class EnterDataExcelLogin extends UtilityComponentCOVERS {

	
	public EnterDataExcelLogin(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	public static FileInputStream fi;
	public static FileOutputStream fo;
	public static XSSFWorkbook workbook;
	public static XSSFSheet sheet;
	public static XSSFRow row;
	public static XSSFCell cell;
	public static CellStyle style;   
//	String path="C:\\Users\\Wenodo\\Downloads\\BlankTemplateAdi";
	
//	public EnterDataExcelLogin(String path)
//	{
//		this.path=path;
//	}
	
	
	public static void main(String[] args) throws IOException {
		String path="C:\\Users\\Wenodo\\Downloads\\BlankTemplateAdi.xlsx";


		System.out.println("start");

		
		
//		fi=new FileInputStream(path);
//		workbook=new XSSFWorkbook(fi);
//		sheet=workbook.getSheet("Dashboard");
//		
//		
//		
//		CellStyle style = sheet.getRow(8).getCell(4).getCellStyle();
//		// cell.setCellStyle(style);
//		 row=sheet.getRow(10);//index start from 0.
//		cell=row.createCell(6);//index start from 0.
//		cell.setCellValue("ti0");
//		
//		// CellStyle style = sheet.getRow(8).getCell(4).getCellStyle();
//         cell.setCellStyle(style);
//		
//		row=sheet.getRow(11);//index start from 0.	
//		cell=row.getCell(6);//index start from 0.
//		cell.setCellValue("override");
//		
//		
//		 cell.setCellStyle(style);
//
//		
//	//	 CellStyle style = sheet.getRow(8).getCell(4).getCellStyle();
//       //  cell.setCellStyle(style);
//
//		
//		
//		fo=new FileOutputStream(path);
//		workbook.write(fo);		
//		workbook.close();
//		fi.close();
//		fo.close();
//		
		String SheetName;
		int rownum;
		int colnum;
		ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, "Dashboard", 11, 6, "Done Adi");
		ExcelEnterDataAbhilashHelped(fi, fo, workbook, sheet, row, cell, style, path, SheetName, rownum, colnum, SheetName);
		
		
		System.out.println("finish");
	}



//public void setCellData(String sheetName,int rownum,int colnum,String data) throws IOException
//{
//	File xlfile=new File(path);
//	if(!xlfile.exists())    // If file n\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ot exists then create new file
//	{
//	workbook=new XSSFWorkbook();
//	fo=new FileOutputStream(path);
//	workbook.write(fo);
//	}
//			
//	fi=new FileInputStream(path);
//	workbook=new XSSFWorkbook(fi);
//		
////	if(workbook.getSheetIndex(sheetName)==-1) // If sheet not exists then create new Sheet
////		workbook.createSheet(sheetName);
//	sheet=workbook.getSheet(sheetName);
//				
//	if(sheet.getRow(rownum)==null)   // If row not exists then create new Row
//			sheet.createRow(rownum);
//	row=sheet.getRow(rownum);
//	
//	cell=row.createCell(colnum);
//	cell.setCellValue(data);
//	fo=new FileOutputStream(path);
//	workbook.write(fo);		
//	workbook.close();
//	fi.close();
//	fo.close();
//}

}