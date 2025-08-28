package EmployeeAddManuallyFeature;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeoutException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ByColumnName extends UtilityComponent {

	public ByColumnName(WebDriver driver) {
		super(driver);
	}

	public static void main(String[] args) throws IOException {
		ExtentHtmlReporter htmlReporter = new ExtentHtmlReporter("18 July 2025 script.html");// Night20EMPLOYEE																								// //30EMPLOYEE
		ExtentReports extent = new ExtentReports();
		extent.attachReporter(htmlReporter);
		ExtentTest EmployeeAddManually = extent.createTest("EmployeeAddManually Module");
		String excelfilename = "WiltonsAutomation30"; // Autu20Emp //CompleteAutomation //30Rolye //AkashHELP
														// //WiltonsAutomation
		String excelFilePath = "C:\\Users\\Wenodo\\Downloads\\" + excelfilename + ".xlsx";
		//// String excelFilePath="C:\\Users\\Wenodo\\Downloads\\Aaadi\\ *
		//// CompleteAutomation.xlsx"; not working.
		FileInputStream inputstream = new FileInputStream(excelFilePath);
		XSSFWorkbook workbook = new XSSFWorkbook(inputstream);
		XSSFSheet sheet = workbook.getSheet("Sheet1");
		int rows = sheet.getLastRowNum();
		System.out.println(rows);
		// int cols=sheet.getRow(1).getLastCellNum();
		// for(int r=1;r<=1;r++) {//1
		// XSSFRow row=sheet.getRow(r);r
		XSSFRow row = sheet.getRow(0);// this will help you to do the execution
		XSSFCell cell = null;
		int colNum = -1;
		for (int r = 12; r < 16; r++) { // 21 //11 //31
			WebDriverManager.chromedriver().setup();
			ChromeOptions options = null;
			UtilityComponent U = new UtilityComponent(driver);
			options = U.ChromeOptionsClass(options);
			
//	       ChromeOptions options = new ChromeOptions();
//		   options.addArguments("--headless"); // Run in headless mode
//	       // options.addArguments("--disable-gpu"); // Recommended for Windows
//			WebDriver driver = new ChromeDriver(options);
			driver = new ChromeDriver(options);
//		    WebDriver driver =new EdgeDriver();
			JavascriptExecutor js = (JavascriptExecutor) driver;
			int rowNumber = r + 1;
			try {
				// we use this as a+
				landing.launchTheApplication(driver);
				landing.loginApplication(driver);
				// landing.selectEntity(driver);//
				landing.redirectingToEmployeeAddManually(driver);
				String Email = pm.mandatoryFields(row, sheet, cell, colNum, rows, r);
				pm.nonmandatoryPrimaryFields(driver, row, sheet, cell, colNum, rows, r);
				ei.employmentInfoMandatoryFields(driver, row, sheet, cell, colNum, rows, r);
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

				/*
				 * int rowNum = r; int colNumAdi = 30; Row row2 = sheet.getRow(rowNum); XSSFCell
				 * cell2 = (XSSFCell) row2.createCell(colNumAdi);
				 * cell2.setCellValue("Employee Created"); FileOutputStream fos = new
				 * FileOutputStream(excelFilePath); workbook.write(fos);
				 */

				driver.close();
				EmployeeAddManually.log(Status.PASS, "test case completed for(Employee Add Manually) excel sheet name "
						+ excelfilename + " with Email id " + Email + " .");
				extent.flush();
			}
			catch (Exception e) {
				System.out.println("catch adi");

				/*
				 * int rowNum = r; int colNumAdi = 30; Row row2 = sheet.getRow(rowNum); XSSFCell
				 * cell2 = (XSSFCell) row2.createCell(colNumAdi);
				 * cell2.setCellValue("Employee Not Created"); FileOutputStream fos = new
				 * FileOutputStream(excelFilePath); workbook.write(fos);
				 */
				e.printStackTrace();
//				workbook.close(); this will
//				fos.close();	  corrupt the file.
				//driver.close();
				EmployeeAddManually.log(Status.FAIL, "test case failed for(Employee Add Manually) excel sheet name "
						+ excelfilename + " row number " + rowNumber + " .");
				extent.flush();
			}
			System.out.println("Completed till row number " + rowNumber);
		}
		workbook.close();
		inputstream.close();
	}

	@Test
	public void AdiTest() {
		System.out.println("adi");
	}

}
