package COVERS;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;

public class excelAdi2 extends UtilityComponentCOVERS {

	public excelAdi2(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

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
						
						
						// condition to select only "complete" one in group 4-tier
							colNum = getColumnName(row, "Reservations Reservation Status - Grouped (4-tier)");//Reservations Reservation Status - Grouped (4-tier)//Venue Name
							String Group=iterationAAstring(row, sheet, cell, colNum, rows, r);
							
							//System.out.println(Group);
						
				if(Group.equalsIgnoreCase("Complete")) {
					//System.out.println("adi rocks");
				//}
							
							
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
			}		
						System.out.println("the sum of Monday(only complete) is " +sumMON);
						System.out.println("the sum of Tuesday(only complete) is " +sumTUE);
						System.out.println("the sum of Wednesday(only complete) is " +sumWED);
						System.out.println("the sum of Thursday(only complete) is " +sumTHU);
						System.out.println("the sum of Friday(only complete) is " +sumFRI);
						System.out.println("the sum of Monday(only complete) is " +sumSAT);

	
						/* 
						    100%  working fine to complete-(group-4)
						     
							the sum of Monday(only complete) is 146
							the sum of Tuesday(only complete) is 158
							the sum of Wednesday(only complete) is 166
							the sum of Thursday(only complete) is 155
							the sum of Friday(only complete) is 172
							the sum of Monday(only complete) is 114
						*/
	
				//	now in next "excelAdi3" class we selecting "Area wise" in Reservations Seating AreaName. 

	
	
	
	
	
	}

}
