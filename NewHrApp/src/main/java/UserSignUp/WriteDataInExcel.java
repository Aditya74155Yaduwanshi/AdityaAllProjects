package UserSignUp;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.google.common.collect.Table.Cell;

public class WriteDataInExcel {
	public static void main(String[] args) throws FileNotFoundException, IOException {
		
		
		String excelfilename="Ramizneww";
		String excelFilePath="C:\\Users\\Wenodo\\Downloads\\"+excelfilename+".xlsx";
		FileInputStream inputstream=new FileInputStream(excelFilePath);			
		XSSFWorkbook workbook=new XSSFWorkbook(inputstream);				
		XSSFSheet sheet= workbook.getSheet("Sheet1");
		int rows=sheet.getLastRowNum();
		int cols=sheet.getRow(1).getLastCellNum();
		for(int r=3;r<rows;r++) {//1
			XSSFRow row=sheet.getRow(r);


		            // Get the desired sheet (assuming the first sheet)
		         //   XSSFSheet sheet2 = workbook.getSheet("Sheet1");
		            
		            // Specify the row and column where you want to write data
		            int rowNum = r; // Writing to the second row (0-based index)
		            int colNum = 30; // Writing to the second column

		            // Get the row, create if it doesn't exist
		            Row row2 = sheet.getRow(rowNum);


		            // Create the cell and set the value
		            XSSFCell cell2 = (XSSFCell) row2.createCell(colNum);
		            cell2.setCellValue("Haeadi");

		            // Write the changes back to the Excel file
		            FileOutputStream fos = new FileOutputStream(excelFilePath);
		                workbook.write(fos);
		            

		            System.out.println("Data written successfully!");

		}
		
       

		        
		    
		

		

		      
		    
	}
}
	
	


