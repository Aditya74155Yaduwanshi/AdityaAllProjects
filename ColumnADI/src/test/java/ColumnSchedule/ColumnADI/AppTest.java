package ColumnSchedule.ColumnADI;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;



public class AppTest extends UtilityComponent{
   public AppTest() {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@Test
	public void AAAA() throws IOException {	
	System.out.println("ADUUIU");
	
	
//	
//
//		for(int r=4;r<5;r++) {  //21   //11   //31
//	System.setProperty("webdriver.chrome.driver",
//	"C:\\\\Users\\\\Wenodo\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");
//	ChromeOptions options = null ;
//	//////////////////////////////////////////////////////////////////           
//	UtilityComponent U=new UtilityComponent(driver);
//	 driver = new ChromeDriver();	
////	WebDriver driver =new EdgeDriver();
//	JavascriptExecutor js = (JavascriptExecutor) driver;	
//	//////////////////////////////////////////////////////////////////		
//
//	int rowNumber=r+1;
//	
//	try {
//		landing.launchTheApplication(driver);
//	
//		landing.loginApplication(driver);
//	} catch (InterruptedException e) {
//		// TODO Auto-generated catch block
//		e.printStackTrace();
//	}	ExtentHtmlReporter htmlReporter=new ExtentHtmlReporter("23 Dec 2st.html");//Night20EMPLOYEE //30EMPLOYEE
//	ExtentReports extent=new ExtentReports();
//	extent.attachReporter(htmlReporter);		
//	ExtentTest EmployeeAddManually = extent.createTest("EmployeeAddManually Module");
//			
//	String excelfilename="CompleteAutomation";  //Autu20Emp    //CompleteAutomation  //30Rolye
//	String excelFilePath="C:\\Users\\Wenodo\\Downloads\\"+excelfilename+".xlsx";
//	FileInputStream inputstream=new FileInputStream(excelFilePath);			
//	XSSFWorkbook workbook=new XSSFWorkbook(inputstream);				
//	XSSFSheet sheet= workbook.getSheet("Sheet1");
//	int rows=sheet.getLastRowNum();
//	System.out.println(rows);
//	//int cols=sheet.getRow(1).getLastCellNum();
//	//for(int r=1;r<=1;r++) {//1
//	//	XSSFRow row=sheet.getRow(r);
//	
//					XSSFRow row=sheet.getRow(0);
//					XSSFCell cell =null;		
//					int colNum=-1;
//			
//
//	
//	}
	
	ExtentHtmlReporter htmlReporter=new ExtentHtmlReporter("23 Dec jenkins After eclipse and chrome closed learned and testing schedule 13th.html");//Night20EMPLOYEE //30EMPLOYEE
	ExtentReports extent=new ExtentReports();
	extent.attachReporter(htmlReporter);		
	ExtentTest EmployeeAddManually = extent.createTest("EmployeeAddManually Module");
			
	String excelfilename="CompleteAutomation";  //Autu20Emp    //CompleteAutomation  //30Rolye
	String excelFilePath="C:\\Users\\Wenodo\\Downloads\\"+excelfilename+".xlsx";
	FileInputStream inputstream=new FileInputStream(excelFilePath);			
	XSSFWorkbook workbook=new XSSFWorkbook(inputstream);				
	XSSFSheet sheet= workbook.getSheet("Sheet1");
	int rows=sheet.getLastRowNum();
	System.out.println(rows);
	//int cols=sheet.getRow(1).getLastCellNum();
	//for(int r=1;r<=1;r++) {//1
	//	XSSFRow row=sheet.getRow(r);
	
					XSSFRow row=sheet.getRow(0);
					XSSFCell cell =null;		
					int colNum=-1;
					
					// for jenkins...next line
					String jenkins = "Aditya";
					
					
					for(int r=10;r<11;r++) {  //21   //11   //31
	System.setProperty("webdriver.chrome.driver",
	"C:\\\\Users\\\\Wenodo\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");
	ChromeOptions options = null ;
	//////////////////////////////////////////////////////////////////           
	UtilityComponent U=new UtilityComponent(driver);
	options=U.ChromeOptionsClass(options);
	 driver = new ChromeDriver(options);	
//	WebDriver driver =new EdgeDriver();
	JavascriptExecutor js = (JavascriptExecutor) driver;	
	//////////////////////////////////////////////////////////////////		

	int rowNumber=r+1;
	try {
	
	landing.launchTheApplication(driver);
	landing.loginApplication(driver);
	//landing.selectEntity(driver);
	landing.redirectingToEmployeeAddManually(driver);
	String Email=pm.mandatoryFields(row, sheet, cell,colNum,rows,r);	
	pm.nonmandatoryPrimaryFields(driver,row, sheet, cell,colNum,rows,r);		

	ei.employmentInfoMandatoryFields(driver,row, sheet, cell,colNum,rows,r);
	ei.nonMandatoryEmploymentFields(driver, row, sheet, cell, colNum, rows, r);	
	w.wagesMandatoryFields(driver, row, sheet, cell, colNum, rows, r);		
	w.nonMandatoryFieldWages(driver, row, sheet, cell, colNum, rows, r);	
	ab.AbsencePageMandatoryField(driver, row, sheet, cell, colNum, rows, r);	
	ab.nonMandatoryFieldsAbsencesPage(driver, row, sheet, cell, colNum, rows, r);

	ac.accessPageMandatoryFields(driver, row, sheet, cell, colNum, rows, r);	
	doc.saveDocumentPage(driver);		
	as.assetsPageMandatoryFields(driver, row, sheet, cell, colNum, rows, r);
	as.nonMandatoryFieldsAssetsPage(driver, row, sheet, cell, colNum, rows, r);		
	q.qualificationMandatoryFields(driver, row, sheet, cell, colNum, rows, r);	 
	q.nonMandatoryFieldsQualificationPage(driver, row, sheet, cell, colNum, rows, r);
	n.notesPageFields(driver, row, sheet, cell, colNum, rows, r);

	
    /*  int rowNum = r; 
        int colNumAdi = 30;
        Row row2 = sheet.getRow(rowNum);
        XSSFCell cell2 = (XSSFCell) row2.createCell(colNumAdi);
        cell2.setCellValue("Employee Created");
        FileOutputStream fos = new FileOutputStream(excelFilePath);
        workbook.write(fos);  */

	driver.close();
	EmployeeAddManually.log(Status.PASS, "test case completed for(Employee Add Manually) excel sheet name "+excelfilename +" with Email id "+Email+" .");
	extent.flush();
	}

	
	catch (Exception e) {
	System.out.println("catch adi");
	
     /*   int rowNum = r; 
        int colNumAdi = 30;
        Row row2 = sheet.getRow(rowNum);
        XSSFCell cell2 = (XSSFCell) row2.createCell(colNumAdi);
        cell2.setCellValue("Employee Not Created");
        FileOutputStream fos = new FileOutputStream(excelFilePath);
        workbook.write(fos);  */
            
        e.printStackTrace(); //*/
	
//	workbook.close(); this will
//	fos.close();		corrupt the file.
	//driver.close();
	EmployeeAddManually.log(Status.FAIL, "test case failed for(Employee Add Manually) excel sheet name "+excelfilename+" row number "+rowNumber+" ." );
	extent.flush();
	
	jenkins= "fail";   // for jenkins + works here as well.
	}
	System.out.println("Completed till row number "+rowNumber);
	//  this will in here and jenkins as well show fail.....Assert.assertTrue(false);
	}
	workbook.close();
	inputstream.close();
	
	
	
	
	if(jenkins.equalsIgnoreCase("fail")) {
		Assert.assertTrue(false);
	}
	else {
		
	}
	
	
	
	}
	

}
