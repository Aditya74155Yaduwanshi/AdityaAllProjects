package testingDashboard;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class UtilityComponentCOVERS {
	
	static WebDriver driver;	
	public UtilityComponentCOVERS(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	
	
	
	
	public ChromeOptions ChromeOptionsClass(ChromeOptions options) {
		options = new ChromeOptions();
		
		options.addArguments("--disable-notifications");
        options.addArguments("--disable-notifications"); // Disables notifications
        options.addArguments("--disable-popup-blocking"); // Disables popup blocking
        options.addArguments("--disable-save-password-bubble"); // Disables password save bubble
        options.addArguments("--disable-translate"); // Disables translation bubble
        
        Map<String, Object> prefs = new HashMap<String, Object>();
        prefs.put("profile.default_content_setting_values.automatic_downloads", 1); // Allow automatic downloads
        prefs.put("credentials_enable_service", false); // Disable password manager
        prefs.put("profile.password_manager_enabled", false); // Disable password saving
        prefs.put("autofill.profile_enabled", false); // Disable autofill for addresses and forms

        options.setExperimentalOption("prefs", prefs);
        System.out.println("Adi");
		return options;
        
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
		//int i=93;
		JavascriptExecutor js = (JavascriptExecutor) driver;		
		
		
	public void performClickOnWebelement(String xpathlocator) {
		//System.out.println("inside");
		 JavascriptExecutor js = (JavascriptExecutor) driver; 
	     WebElement ele451 =driver.findElement(By.xpath(xpathlocator));
		 js.executeScript("arguments[0].click()", ele451);
		 //System.out.println("outside");
		}
	
	public String performGetTextOnWebelement(String xpathlocator) {
		   By elementLocator = By.xpath(xpathlocator);	
			JavascriptExecutor js = (JavascriptExecutor) driver;//IMP		
           String text = (String) js.executeScript("return arguments[0].innerText;",
           		driver.findElement(elementLocator));
           //System.out.println( text.trim());
           return text.trim();
		}

	

	public String takeDataFromExcel(int cellnumber,XSSFRow row ) {
		XSSFCell cell0=row.getCell(cellnumber);
		String vname=cell0.getStringCellValue();
//		if (vname.isEmpty()) {
//			vname=" ";  no need .YES
//		}
		
			/*			//Adi After S41-->  
						vname.toString();	  else {vname="";}	*/
		return vname;
	}
	
	public static void waitForElementToAppear(int ms) throws InterruptedException {
		Thread.sleep(ms);
	}
	
	
	public void hiringDate() throws InterruptedException {
		Actions act = new Actions(driver);
		Thread.sleep(1500);
		act.sendKeys(Keys.TAB).build().perform();
		Thread.sleep(1000);
		act.sendKeys(Keys.TAB).build().perform();
		Thread.sleep(750);		
	}
	public void startDate() throws InterruptedException {
		Actions act = new Actions(driver);
		Thread.sleep(1000);
		act.sendKeys(Keys.TAB).build().perform();
		act.sendKeys(Keys.TAB).build().perform();
		act.sendKeys(Keys.TAB).build().perform();
		act.sendKeys(Keys.TAB).build().perform();
		//act.sendKeys(Keys.ENTER).build().perform();
		
		//driver.findElement(By.xpath("//input[@name='START_DATE_0']")).sendKeys("July 7,2025");
	}
	public void validUpToDate() throws InterruptedException {
		 Actions act = new Actions(driver);
		Thread.sleep(750);
	    //   act.sendKeys(Keys.TAB).build().perform();
	    act.sendKeys(Keys.TAB).build().perform();
	    Thread.sleep(750);
//		act.sendKeys(Keys.ENTER).build().perform();//date when achieved ,present or future date.
//	    Thread.sleep(750);
//	    act.sendKeys(Keys.TAB).build().perform();
//	    act.sendKeys(Keys.TAB).build().perform();
//	    act.sendKeys(Keys.TAB).build().perform();
//	    Thread.sleep(750);		
	}
	
	// ExcelByColumnName
	
	public static int getColumnName(XSSFRow row,String Adicolumn) {
		int colNum=-1;
		for(int i=0;i<row.getLastCellNum();i++) {
			if(row.getCell(i).getStringCellValue().trim().equalsIgnoreCase(Adicolumn)) {
				colNum=i;
			}
		}
	//	System.out.println(colNum);
		return colNum;
		
	}
	public static String iterationAAstring(XSSFRow row,XSSFSheet sheet,XSSFCell cell,int colNum,int rows,int r) {
		//for(int r=1;r<rows;r++) {///////////////////////////////////////////////////////////

			row=sheet.getRow(r);
			cell=row.getCell(colNum);
			
			String variable=cell.getStringCellValue();
			//System.out.println(variable);
			return variable;	
			}
	//}
	
	public static long iterationAAlong(XSSFRow row,XSSFSheet sheet,XSSFCell cell,int colNum,int rows,int r) {
		//for(int r=1;r<rows;r++) {///////////////////////////////////////////////////////////

			row=sheet.getRow(r);
			cell=row.getCell(colNum);
			
			long variable=(long) cell.getNumericCellValue();
			//System.out.println(variable);	//(variable+"");
			
			return variable;
		
			}
	//}
	

	public void clicksave() throws InterruptedException {
		//System.out.println("inside");
		 JavascriptExecutor js = (JavascriptExecutor) driver; 
	     WebElement ele451 =driver.findElement(By.xpath("(//button[normalize-space()='Save & Continue'])[1]"));
		 js.executeScript("arguments[0].click()", ele451);
		 Thread.sleep(3000);
		 //System.out.println("outside");
		}
	
	public static Date iterationAAlongTIME(XSSFRow row,XSSFSheet sheet,XSSFCell cell,int colNum,int rows,int r) {
		//for(int r=1;r<rows;r++) {///////////////////////////////////////////////////////////

			row=sheet.getRow(r);
			cell=row.getCell(colNum);
			
			//long variable=(long) cell.getNumericCellValue();
			
			  XSSFCell timeCell = cell;
			Date time = timeCell.getDateCellValue();
			//System.out.println(variable);	//(variable+"");
			
//			 // Format the time into MM:SS
//            SimpleDateFormat sdf = new SimpleDateFormat("mm:ss");
//            String timeValue = sdf.format(time);
//            System.out.println("Time: " + timeValue);
			
			
			
			return time;
			}
	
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
    }
	
		
	public static String iterationAAAdate(XSSFRow row,XSSFSheet sheet,XSSFCell cell,int colNum,int rows,int r) {
		String formattedDate="123456789";
		row=sheet.getRow(r);
		cell = row.getCell(colNum); 
	    // Check if the cell contains a date
	    if (cell != null && cell.getCellType() == CellType.NUMERIC ) {
	        // Convert cell value to date
        Date dateValue = cell.getDateCellValue();
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");  // Change format if needed
        formattedDate = dateFormat.format(dateValue);
      ////  System.out.println("Formatted Date from Excel: " + formattedDate);
    }
		return formattedDate;
	
	
	}
	
	public static long iterationAAlongFORnull0exception(XSSFRow row,XSSFSheet sheet,XSSFCell cell,int colNum,int rows,int r) {
		//for(int r=1;r<rows;r++) {///////////////////////////////////////////////////////////

			row=sheet.getRow(r);
			cell=row.getCell(colNum);
			if (cell != null) {///
			long variable=(long) cell.getNumericCellValue();
			//System.out.println(variable);	//(variable+"");
			
			return variable;
			}///
			else {////
				System.out.println("cell is null therefore passing 0 to add in sevenrooms.");///
				return 0;////
			}////
			}

	public static String iterationAAstringFORnullemptyHaiexception(XSSFRow row,XSSFSheet sheet,XSSFCell cell,int colNum,int rows,int r) {
		//for(int r=1;r<rows;r++) {///////////////////////////////////////////////////////////

			row=sheet.getRow(r);
			cell=row.getCell(colNum);
			if (cell != null) {///
			String variable=cell.getStringCellValue();
			//System.out.println(variable);
			return variable;	
			}///
			else {////
				System.out.println("cell is empty therefore passing emptyHai to find in sevenrooms.");///
				return "emptyHai";////
			}////
			}
	
	
	
}