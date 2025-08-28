package COVERS;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;



public class excelAdi extends UtilityComponentCOVERS{
public excelAdi(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

public static void main(String[] args) throws IOException, InterruptedException {
	
	String excelfilename="AdiSevenRooms";  //Autu20Emp    //CompleteAutomation  //30Rolye //AkashHELP //WiltonsAutomation
	String excelFilePath="C:\\Users\\Wenodo\\Downloads\\"+excelfilename+".xlsx";
	//// String excelFilePath="C:\\Users\\Wenodo\\Downloads\\Aaadi\\  *  CompleteAutomation.xlsx"; not working.
	FileInputStream inputstream=new FileInputStream(excelFilePath);			
	XSSFWorkbook workbook=new XSSFWorkbook(inputstream);				
	XSSFSheet sheet= workbook.getSheet("Sheet1");
	int rows=sheet.getLastRowNum();
	System.out.println(rows);
	//int cols=sheet.getRow(1).getLastCellNum();
	//for(int r=1;r<=1;r++) {//1
	//	XSSFRow row=sheet.getRow(r);r
					XSSFRow row=sheet.getRow(0);// this will help you to do the execution
					XSSFCell cell =null;		
					int colNum=-1;
					
					
					long sumMON=0;
					long sumTUE=0;
					long sumWED=0;
					long sumTHU=0;
					long sumFRI=0;
					long sumSAT=0;
					long sumSUN=0;

					for(int r=1;r<=rows;r++) {  //21   //11   //31
	

					/*	 WORKING ABSOLUTELY FINE
					 * colNum = getColumnName(row, "Venue Name");//Reservations Reservation - Local Date//Venue Name
						String DateOfBirth=iterationAAstring(row, sheet, cell, colNum, rows, r);
						
						System.out.println(DateOfBirth);
						*/
					
						colNum = getColumnIndex(row, "Reservations Reservation - Local Date");//Reservations Reservation - Local Date//Venue Name
						String DateOfBirth=iterationAAAdate(row, sheet, cell, colNum, rows, r);
				
					
						
						
						
						//System.out.println(DateOfBirth);
						if(DateOfBirth.equalsIgnoreCase("24/03/2025"))
						{
							//System.out.println(DateOfBirth);
							colNum = getColumnName(row, "Reservations Booked Covers");//Reservations Booked Covers
							//long Date=iterationAAlong(row, sheet, cell, colNum, rows, r);
							long Date=iterationAAlongFORnull0exception(row, sheet, cell, colNum, rows, r);
							//System.out.println(Date);
						 sumMON=sumMON+Date;
						}
					
						else if(DateOfBirth.equalsIgnoreCase("25/03/2025"))
						{
							//System.out.println(DateOfBirth);
							colNum = getColumnName(row, "Reservations Booked Covers");//Reservations Booked Covers
							//long Date=iterationAAlong(row, sheet, cell, colNum, rows, r);
							long Date=iterationAAlongFORnull0exception(row, sheet, cell, colNum, rows, r);
							System.out.println(Date);
						 sumTUE=sumTUE+Date;
						}
						else if(DateOfBirth.equalsIgnoreCase("26/03/2025"))
						{
							//System.out.println(DateOfBirth);
							colNum = getColumnName(row, "Reservations Booked Covers");//Reservations Booked Covers
							
							
							
							
							long Date=iterationAAlongFORnull0exception(row, sheet, cell, colNum, rows, r);
						
							
							
							
							System.out.println(Date);
						 sumWED=sumWED+Date;
						}
						else if(DateOfBirth.equalsIgnoreCase("27/03/2025"))
						{
							//System.out.println(DateOfBirth);
							colNum = getColumnName(row, "Reservations Booked Covers");//Reservations Booked Covers
							//long Date=iterationAAlong(row, sheet, cell, colNum, rows, r);
							long Date=iterationAAlongFORnull0exception(row, sheet, cell, colNum, rows, r);
							System.out.println(Date);
						 sumTHU=sumTHU+Date;
						}
						else if(DateOfBirth.equalsIgnoreCase("28/03/2025"))
						{
							//System.out.println(DateOfBirth);
							colNum = getColumnName(row, "Reservations Booked Covers");//Reservations Booked Covers
							//long Date=iterationAAlong(row, sheet, cell, colNum, rows, r);
							long Date=iterationAAlongFORnull0exception(row, sheet, cell, colNum, rows, r);
							System.out.println(Date);
						 sumFRI=sumFRI+Date;
						}
						else if(DateOfBirth.equalsIgnoreCase("29/03/2025"))
						{
							//System.out.println(DateOfBirth);
							colNum = getColumnName(row, "Reservations Booked Covers");//Reservations Booked Covers
							//long Date=iterationAAlong(row, sheet, cell, colNum, rows, r);
							long Date=iterationAAlongFORnull0exception(row, sheet, cell, colNum, rows, r);
							System.out.println(Date);
						 sumSAT=sumSAT+Date;
						}
					}
					
					System.out.println("the sum of Monday is " +sumMON);
					System.out.println("the sum of Tuesday is " +sumTUE);
					System.out.println("the sum of Wednesday is " +sumWED);
					System.out.println("the sum of Thursday is " +sumTHU);
					System.out.println("the sum of Friday is " +sumFRI);
					System.out.println("the sum of Monday is " +sumSAT);

					/*
					 *  100% working to fetch value by date
					    the sum of Monday is 181
						the sum of Tuesday is 196
						the sum of Wednesday is 211
						the sum of Thursday is 174
						the sum of Friday is 212
						the sum of Monday is 148
					 */
					
				//	now in next "excelAdi2" class we selecting "complete" in Group-4 tier. 
}
		
}		
	
