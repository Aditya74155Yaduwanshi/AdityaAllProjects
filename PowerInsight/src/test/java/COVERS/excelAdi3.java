package COVERS;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;

public class excelAdi3 extends UtilityComponentCOVERS {

	public excelAdi3(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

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

						// OY->Oyster Bar.....blank->Pdr.....other->Restaurant.
						long sumMON_OY=0;
						long sumMON_other=0;
						long sumMON_blank=0;
						
						long sumTUE_OY=0;
						long sumTUE_other=0;
						long sumTUE_blank=0;

						long sumWED_OY=0;
						long sumWED_other=0;
						long sumWED_blank=0;

						long sumTHU_OY=0;
						long sumTHU_other=0;
						long sumTHU_blank=0;

						long sumFRI_OY=0;
						long sumFRI_other=0;
						long sumFRI_blank=0;

						long sumSAT_OY=0;
						long sumSAT_other=0;
						long sumSAT_blank=0;

//						long sumSUN_OY=0;
//						long sumSUN_other=0;
//						long sumSUN_blank=0;

						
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
								
								colNum = getColumnName(row, "Reservations Seating Area Name");//Reservations Seating Area Name//Venue Name
								String AreaName=iterationAAstringFORnullemptyHaiexception(row, sheet, cell, colNum, rows, r);
								//System.out.println(AreaName);
								
								if(AreaName.contains("OY Bar")) {
								//	System.out.println("good adi");
								
								
//									colNum = getColumnName(row, "Reservations Seating Area Name");//Reservations Seating Area Name//Venue Name
//									String AreaName1=iterationAAstringFORnullemptyHaiexception(row, sheet, cell, colNum, rows, r);
//									System.out.println(AreaName1);
									
									
									
									
								
								//System.out.println(DateOfBirth);
								colNum = getColumnName(row, "Reservations Booked Covers");//Reservations Booked Covers
								//long Date=iterationAAlong(row, sheet, cell, colNum, rows, r);
								long Date=iterationAAlongFORnull0exception(row, sheet, cell, colNum, rows, r);
								//System.out.println(Date);
	
								sumMON_OY=sumMON_OY+Date;
								}
									else if(AreaName.contains("emptyHai")){
									//System.out.println("good adi");
								
								
//									colNum = getColumnName(row, "Reservations Seating Area Name");//Reservations Seating Area Name//Venue Name
//									String AreaName3=iterationAAstringFORnullemptyHaiexception(row, sheet, cell, colNum, rows, r);
//									System.out.println(AreaName3);
									
								
								//System.out.println(DateOfBirth);
								colNum = getColumnName(row, "Reservations Booked Covers");//Reservations Booked Covers
								//long Date=iterationAAlong(row, sheet, cell, colNum, rows, r);
								long Date=iterationAAlongFORnull0exception(row, sheet, cell, colNum, rows, r);
								//System.out.println(Date);
	
								sumMON_blank=sumMON_blank+Date;
								}
									else {
										
										//System.out.println("good adi");
										
											
//											colNum = getColumnName(row, "Reservations Seating Area Name");//Reservations Seating Area Name//Venue Name
//											String AreaName2=iterationAAstringFORnullemptyHaiexception(row, sheet, cell, colNum, rows, r);
//											System.out.println(AreaName2);
										
										
										//System.out.println(DateOfBirth);
										colNum = getColumnName(row, "Reservations Booked Covers");//Reservations Booked Covers
										//long Date=iterationAAlong(row, sheet, cell, colNum, rows, r);
										long Date=iterationAAlongFORnull0exception(row, sheet, cell, colNum, rows, r);
										//System.out.println(Date);
			
										sumMON_other=sumMON_other+Date;
										}
									
								
								sumMON=sumMON_blank+sumMON_other+sumMON_OY;
							}
						
							else if(DateOfBirth.equalsIgnoreCase("25/03/2025"))
							{
								
								colNum = getColumnName(row, "Reservations Seating Area Name");//Reservations Seating Area Name//Venue Name
								String AreaName=iterationAAstringFORnullemptyHaiexception(row, sheet, cell, colNum, rows, r);
								//System.out.println(AreaName);
								
								if(AreaName.contains("OY Bar")) {
								//	System.out.println("good adi");
								
								
								
								//System.out.println(DateOfBirth);
								colNum = getColumnName(row, "Reservations Booked Covers");//Reservations Booked Covers
								//long Date=iterationAAlong(row, sheet, cell, colNum, rows, r);
								long Date=iterationAAlongFORnull0exception(row, sheet, cell, colNum, rows, r);
								//System.out.println(Date);
	
								sumTUE_OY=sumTUE_OY+Date;
								}
								else if(AreaName.contains("emptyHai")){
									//System.out.println("good adi");
								
								
								
								//System.out.println(DateOfBirth);
								colNum = getColumnName(row, "Reservations Booked Covers");//Reservations Booked Covers
								//long Date=iterationAAlong(row, sheet, cell, colNum, rows, r);
								long Date=iterationAAlongFORnull0exception(row, sheet, cell, colNum, rows, r);
								//System.out.println(Date);
	
								sumTUE_blank=sumTUE_blank+Date;
								}
								
								else {
									//System.out.println("good adi");
								
								
								
								//System.out.println(DateOfBirth);
								colNum = getColumnName(row, "Reservations Booked Covers");//Reservations Booked Covers
								//long Date=iterationAAlong(row, sheet, cell, colNum, rows, r);
								long Date=iterationAAlongFORnull0exception(row, sheet, cell, colNum, rows, r);
								//System.out.println(Date);
	
								sumTUE_other=sumTUE_other+Date;
								}
							
								sumTUE=sumTUE_blank+sumTUE_other+sumTUE_OY;
							}
							else if(DateOfBirth.equalsIgnoreCase("26/03/2025"))
							{
								colNum = getColumnName(row, "Reservations Seating Area Name");//Reservations Seating Area Name//Venue Name
								String AreaName=iterationAAstringFORnullemptyHaiexception(row, sheet, cell, colNum, rows, r);
								//System.out.println(AreaName);
								
								if(AreaName.contains("OY Bar")) {
									//System.out.println("good adi");
								
								
								
								//System.out.println(DateOfBirth);
								colNum = getColumnName(row, "Reservations Booked Covers");//Reservations Booked Covers
								//long Date=iterationAAlong(row, sheet, cell, colNum, rows, r);
								long Date=iterationAAlongFORnull0exception(row, sheet, cell, colNum, rows, r);
								//System.out.println(Date);

								sumWED_OY=sumWED_OY+Date;
							}
								else if(AreaName.contains("emptyHai")) {
									//System.out.println("good adi");
								
								
								
								//System.out.println(DateOfBirth);
								colNum = getColumnName(row, "Reservations Booked Covers");//Reservations Booked Covers
								//long Date=iterationAAlong(row, sheet, cell, colNum, rows, r);
								long Date=iterationAAlongFORnull0exception(row, sheet, cell, colNum, rows, r);
								//System.out.println(Date);
	
								sumWED_blank=sumWED_blank+Date;
								}
							
								else {
									//System.out.println("good adi");
								
								
								
								//System.out.println(DateOfBirth);
								colNum = getColumnName(row, "Reservations Booked Covers");//Reservations Booked Covers
								//long Date=iterationAAlong(row, sheet, cell, colNum, rows, r);
								long Date=iterationAAlongFORnull0exception(row, sheet, cell, colNum, rows, r);
								//System.out.println(Date);
	
								sumWED_other=sumWED_other+Date;
								}
									sumWED=sumWED_blank+sumWED_other+sumWED_OY;
							
							
							}
							else if(DateOfBirth.equalsIgnoreCase("27/03/2025"))
							{
								colNum = getColumnName(row, "Reservations Seating Area Name");//Reservations Seating Area Name//Venue Name
								String AreaName=iterationAAstringFORnullemptyHaiexception(row, sheet, cell, colNum, rows, r);
								//System.out.println(AreaName);
								
								if(AreaName.contains("OY Bar")) {
								//	System.out.println("good adi");
								
								
								
								//System.out.println(DateOfBirth);
								colNum = getColumnName(row, "Reservations Booked Covers");//Reservations Booked Covers
								//long Date=iterationAAlong(row, sheet, cell, colNum, rows, r);
								long Date=iterationAAlongFORnull0exception(row, sheet, cell, colNum, rows, r);
								//System.out.println(Date);
	
								sumTHU_OY=sumTHU_OY+Date;
								}
								else if(AreaName.contains("emptyHai")){
									//System.out.println("good adi");
								
								
								
								//System.out.println(DateOfBirth);
								colNum = getColumnName(row, "Reservations Booked Covers");//Reservations Booked Covers
								//long Date=iterationAAlong(row, sheet, cell, colNum, rows, r);
								long Date=iterationAAlongFORnull0exception(row, sheet, cell, colNum, rows, r);
								//System.out.println(Date);
	
								sumTHU_blank=sumTHU_blank+Date;
								}
								else {
									//System.out.println("good adi");
								
								
								
								//System.out.println(DateOfBirth);
								colNum = getColumnName(row, "Reservations Booked Covers");//Reservations Booked Covers
								//long Date=iterationAAlong(row, sheet, cell, colNum, rows, r);
								long Date=iterationAAlongFORnull0exception(row, sheet, cell, colNum, rows, r);
								//System.out.println(Date);
	
								sumTHU_other=sumTHU_other+Date;
								}
								
								sumTHU=sumTHU_blank+sumTHU_other+sumTHU_OY;
							
							}
							else if(DateOfBirth.equalsIgnoreCase("28/03/2025"))
							{
								colNum = getColumnName(row, "Reservations Seating Area Name");//Reservations Seating Area Name//Venue Name
								String AreaName=iterationAAstringFORnullemptyHaiexception(row, sheet, cell, colNum, rows, r);
								//System.out.println(AreaName);
								
								if(AreaName.contains("OY Bar")) {
								//	System.out.println("good adi");
								
								
								
								//System.out.println(DateOfBirth);
								colNum = getColumnName(row, "Reservations Booked Covers");//Reservations Booked Covers
								//long Date=iterationAAlong(row, sheet, cell, colNum, rows, r);
								long Date=iterationAAlongFORnull0exception(row, sheet, cell, colNum, rows, r);
								//System.out.println(Date);
	
								sumFRI_OY=sumFRI_OY+Date;
								}
								else if(AreaName.contains("emptyHai")) {
									//System.out.println("good adi");
								
								
								
								//System.out.println(DateOfBirth);
								colNum = getColumnName(row, "Reservations Booked Covers");//Reservations Booked Covers
								//long Date=iterationAAlong(row, sheet, cell, colNum, rows, r);
								long Date=iterationAAlongFORnull0exception(row, sheet, cell, colNum, rows, r);
								//System.out.println(Date);
	
								sumFRI_blank=sumFRI_blank+Date;
								}
								else {
									//System.out.println("good adi");
								
								
								
								//System.out.println(DateOfBirth);
								colNum = getColumnName(row, "Reservations Booked Covers");//Reservations Booked Covers
								//long Date=iterationAAlong(row, sheet, cell, colNum, rows, r);
								long Date=iterationAAlongFORnull0exception(row, sheet, cell, colNum, rows, r);
								//System.out.println(Date);
	
								sumFRI_other=sumFRI_other+Date;
								}
								
								sumFRI=sumFRI_blank+sumFRI_other+sumFRI_OY;
							
							}
							else if(DateOfBirth.equalsIgnoreCase("29/03/2025"))
							{
								colNum = getColumnName(row, "Reservations Seating Area Name");//Reservations Seating Area Name//Venue Name
								String AreaName=iterationAAstringFORnullemptyHaiexception(row, sheet, cell, colNum, rows, r);
								//System.out.println(AreaName);
								
								if(AreaName.contains("OY Bar")) {
								//	System.out.println("good adi");
								
								
								
								//System.out.println(DateOfBirth);
								colNum = getColumnName(row, "Reservations Booked Covers");//Reservations Booked Covers
								//long Date=iterationAAlong(row, sheet, cell, colNum, rows, r);
								long Date=iterationAAlongFORnull0exception(row, sheet, cell, colNum, rows, r);
								//System.out.println(Date);
	
								sumSAT_OY=sumSAT_OY+Date;
								}
								else if(AreaName.contains("emptyHai")) {
									//System.out.println("good adi");
								
								
								
								//System.out.println(DateOfBirth);
								colNum = getColumnName(row, "Reservations Booked Covers");//Reservations Booked Covers
								//long Date=iterationAAlong(row, sheet, cell, colNum, rows, r);
								long Date=iterationAAlongFORnull0exception(row, sheet, cell, colNum, rows, r);
								//System.out.println(Date);
	
								sumSAT_blank=sumSAT_blank+Date;
								}
								else {
									//System.out.println("good adi");
								
								
								
								//System.out.println(DateOfBirth);
								colNum = getColumnName(row, "Reservations Booked Covers");//Reservations Booked Covers
								//long Date=iterationAAlong(row, sheet, cell, colNum, rows, r);
								long Date=iterationAAlongFORnull0exception(row, sheet, cell, colNum, rows, r);
								//System.out.println(Date);
	
								sumSAT_other=sumSAT_other+Date;
								}
								
								sumSAT=sumSAT_blank+sumSAT_other+sumSAT_OY;
							
							}
					}
			}		
						
						
						System.out.println("the sum of Monday(only complete) is " +sumMON);
						System.out.println("the sum of Monday(only complete) for OY(Oyster Bar)  is " +sumMON_OY);
						System.out.println("the sum of Monday(only complete) for other(Restaurant) is " +sumMON_other);
						System.out.println("the sum of Monday(only complete) for blank(Pdr) is " +sumMON_blank);

						System.out.println("the sum of Tuesday(only complete) is " +sumTUE);
						System.out.println("the sum of Tuesday(only complete) for OY(Oyster Bar)  is " +sumTUE_OY);
						System.out.println("the sum of Tuesday(only complete) for other(Restaurant) is " +sumTUE_other);
						System.out.println("the sum of Tuesday(only complete) for blank(Pdr) is " +sumTUE_blank);
	
						System.out.println("the sum of Wednesday(only complete) is " +sumWED);
						System.out.println("the sum of Wednesday(only complete) for OY(Oyster Bar)  is " +sumWED_OY);
						System.out.println("the sum of Wednesday(only complete) for other(Restaurant) is " +sumWED_other);
						System.out.println("the sum of Wednesday(only complete) for blank(Pdr) is " +sumWED_blank);
	
						System.out.println("the sum of Thursday(only complete) is " +sumTHU);
						System.out.println("the sum of Thursday(only complete) for OY(Oyster Bar)  is " +sumTHU_OY);
						System.out.println("the sum of Thursday(only complete) for other(Restaurant) is " +sumTHU_other);
						System.out.println("the sum of Thursday(only complete) for blank(Pdr) is " +sumTHU_blank);
	
						System.out.println("the sum of Friday(only complete) is " +sumFRI);
						System.out.println("the sum of Friday(only complete) for OY(Oyster Bar)  is " +sumFRI_OY);
						System.out.println("the sum of Friday(only complete) for other(Restaurant) is " +sumFRI_other);
						System.out.println("the sum of Friday(only complete) for blank(Pdr) is " +sumFRI_blank);
	
						System.out.println("the sum of Saturday(only complete) is " +sumSAT);
						System.out.println("the sum of Saturday(only complete) for OY(Oyster Bar)  is " +sumSAT_OY);
						System.out.println("the sum of Saturday(only complete) for other(Restaurant) is " +sumSAT_other);
						System.out.println("the sum of Saturday(only complete) for blank(Pdr) is " +sumSAT_blank);
	
	
	/*     EVERYTHING TILL NOW FROM EXCEL HAS BEEN DONE SUCCESSFILLY
	 * ...(except may be some area name add to Pdr)
					
				the sum of Monday(only complete) is 146
				the sum of Monday(only complete) for OY(Oyster Bar)  is 11
				the sum of Monday(only complete) for other(Restaurant) is 123
				the sum of Monday(only complete) for blank(Pdr) is 12
				the sum of Tuesday(only complete) is 158
				the sum of Tuesday(only complete) for OY(Oyster Bar)  is 17
				the sum of Tuesday(only complete) for other(Restaurant) is 110
				the sum of Tuesday(only complete) for blank(Pdr) is 31
				the sum of Wednesday(only complete) is 166
				the sum of Wednesday(only complete) for OY(Oyster Bar)  is 27
				the sum of Wednesday(only complete) for other(Restaurant) is 115
				the sum of Wednesday(only complete) for blank(Pdr) is 24
				the sum of Thursday(only complete) is 155
				the sum of Thursday(only complete) for OY(Oyster Bar)  is 21
				the sum of Thursday(only complete) for other(Restaurant) is 134
				the sum of Thursday(only complete) for blank(Pdr) is 0
				the sum of Friday(only complete) is 172
				the sum of Friday(only complete) for OY(Oyster Bar)  is 20
				the sum of Friday(only complete) for other(Restaurant) is 152
				the sum of Friday(only complete) for blank(Pdr) is 0
				the sum of Saturday(only complete) is 114
				the sum of Saturday(only complete) for OY(Oyster Bar)  is 13
				the sum of Saturday(only complete) for other(Restaurant) is 101
				the sum of Saturday(only complete) for blank(Pdr) is 0
					
					
					
	*/
	
	
	
						
						
						
						
						
						/*
						 399
cell is empty therefore passing emptyHai to find in sevenrooms.
cell is empty therefore passing emptyHai to find in sevenrooms.
cell is empty therefore passing emptyHai to find in sevenrooms.
cell is empty therefore passing emptyHai to find in sevenrooms.
cell is empty therefore passing emptyHai to find in sevenrooms.
the sum of Monday(only complete) is 146
the sum of Monday(only complete) for OY(Oyster Bar)  is 11
the sum of Monday(only complete) for other(Restaurant) is 123
the sum of Monday(only complete) for blank(Pdr) is 12
the sum of Tuesday(only complete) is 158
the sum of Tuesday(only complete) for OY(Oyster Bar)  is 17
the sum of Tuesday(only complete) for other(Restaurant) is 110
the sum of Tuesday(only complete) for blank(Pdr) is 31
the sum of Wednesday(only complete) is 166
the sum of Wednesday(only complete) for OY(Oyster Bar)  is 27
the sum of Wednesday(only complete) for other(Restaurant) is 115
the sum of Wednesday(only complete) for blank(Pdr) is 24
the sum of Thursday(only complete) is 155
the sum of Thursday(only complete) for OY(Oyster Bar)  is 21
the sum of Thursday(only complete) for other(Restaurant) is 134
the sum of Thursday(only complete) for blank(Pdr) is 0
the sum of Friday(only complete) is 172
the sum of Friday(only complete) for OY(Oyster Bar)  is 20
the sum of Friday(only complete) for other(Restaurant) is 152
the sum of Friday(only complete) for blank(Pdr) is 0
the sum of Saturday(only complete) is 114
the sum of Saturday(only complete) for OY(Oyster Bar)  is 13
the sum of Saturday(only complete) for other(Restaurant) is 101
the sum of Saturday(only complete) for blank(Pdr) is 0

						 */
	}

}
