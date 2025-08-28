package pages;

import java.awt.HeadlessException;
import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import browser.Browser;
import locators.Locators;

public class roughWork extends Browser {

	public static void main(String[] args) throws HeadlessException, UnsupportedFlavorException, IOException, InterruptedException {
		// TODO Auto-generated method stub
//
//		float salary= 365;
//		float ni=15;
//		float pension=3;
//		float rule = 260;
////		f totalcost=1.66;
//		float idk = 365f/260f;
//		System.out.println(idk);
//		float extractedShiftCost = salary / rule;
//		System.out.println(extractedShiftCost);
//		extractedShiftCost += (extractedShiftCost * (ni/100)) + (extractedShiftCost * (pension/100));
//		System.out.println("inside method "+extractedShiftCost);
//		
//		float ourValue = Math.round(extractedShiftCost * 100f) / 100f;
//		System.out.println(ourValue);
//

	
	
//		setDriver();
//		getUrl("https://testing.wenodo.com");
//		LoginPage.sendEmail("sophie@wiltonsholdings.com");
//		LoginPage.sendPasswod("Test123");
//		LoginPage.clickLoginButton();
//		AppSuite.staflexxButton();
//		Landing.clickManageEmployee();
//		Landing.redirectEmployeeList();
////		colNum = getColumnName(row, "Employee");
////		String Employee=iterationAAstring(row, sheet, cell, colNum, rows, r);
//		String Employee = "Alexander Annan";
//		Landing.clickEmployeePlaceholder(Employee);
//		Landing.clickEmployeeThreeDots();
//		Landing.clickEmployeeView();
//		Wages.clickWagesTab();
//		Wages.wagesPageClickOnEditButton();
//		
//		String salaryText=copyTextInClipbaord("//input[@name=\"HOURLY_RATE0\"]");
//		System.out.println("The text is "+salaryText);
//		WebElement element = driver.findElement(By.xpath("//input[@name=\"HOURLY_RATE0\"]"));	    
//		 Actions actions = new Actions(driver);
//		 JavascriptExecutor js = (JavascriptExecutor) driver;
//		 js.executeScript("window.scrollBy(0,250);");
//         Thread.sleep(1000);
//		 js.executeScript("arguments[0].click();", element);
//         Thread.sleep(1000);
//         actions.moveToElement(element).doubleClick().build().perform();
//         Thread.sleep(1000);
//         actions.keyDown(Keys.CONTROL).sendKeys("a").sendKeys("c").keyUp(Keys.CONTROL).build().perform();
//         String copiedText = (String) Toolkit.getDefaultToolkit()
//                .getSystemClipboard().getData(DataFlavor.stringFlavor);
//         System.out.println("Copied Text: " + copiedText);
//	

//		float HourlyRate = 10;
////		Start Time = 09:00AM;
////		End Time = 10:00AM;
////		Duration = End time - Start Time; // numeric (60/100) answer in duration (1hour) convert into numeric = 1 hours
//		float BaseSalary = HourlyRate * 60/100; 
//		float EmployerCost;
//		float ni=3;
//		float pension=15;
//		float accured=12.07f ;
//		 EmployerCost = (BaseSalary + (BaseSalary*ni/100) + (BaseSalary*pension/100)) *accured/100;
//
//	System.out.println(EmployerCost);
	
//	public static boolean NewAbhilashFormula(float Rate,float Duration,float Ni,float Pension,float Accured,float cost){		
//		if(Paytype == 'Hourly')
//		{
//			float HourlyRate = Rate;
//			Start Time = 09:00AM;
////			End Time = 10:00AM;
////			Duration = End time - Start Time; // numeric (60/100) answer in duration (1hour) convert into numeric = 1 hours
//			float duration=Duration;
//			float ni=Ni;
//			float pension=Pension;
//			float accured=Accured;
//			float totalcost=cost;
//			Float BaseSalary = HourlyRate * duration;
//			float EmployerCost = (BaseSalary + (BaseSalary*ni/100) + (BaseSalary*pension/100)) * accured/100;
//			if(EmployerCost == totalcost)
//			{
//				return true;
//			}
//		}
//		
//		elseif(Paytype == Shift)
//		{
//			ShiftRate = 20;
//			Start Time = 09:00AM;
//			End Time = 10:00AM;
//			Duration = End time - Start Time; // numeric (60/100) answer in duration (1hour) convert into numeric = 1 hours
//			Float Base Salary = ShiftRate;
//			EmployerCost = (baseSalary + (baseSalary*ni%) + (baseSalary*pension%))*1.1207;
//			if(employercost == totalcost)
//			{
//				return true;
//			}
//		}
//		elsif(Paytype == Daily)
//		{
//			DailyRate = 109;
//			Start Time = 09:00AM;
//			End Time = 10:00AM;
//			Duration = End time - Start Time; // numeric (60/100) answer in duration (1hour) convert into numeric = 1 hours// total duration se nikalana
//			Float Base Salary = DailyRate;
//			EmployerCost = (baseSalary + (baseSalary*ni%) + (baseSalary*pension%))*1.1207;
//			if(employercost == totalcost)
//			{
//				return true;
//			}
//		}
//		elsif(Paytype == Salaried)
//		{
//			workpatterntype? = hours per day/week, shifts per day / week.
//			Prorata rule? 260 / 365 / WDR?
//			> hours per dday(260 / 365)
//			Daily Salary = rate / proratarule
//			
//			
//		}


//		
//
//		//String timeText = "12 hours 0 mins";
//		String timeText = "1 hour 0 mins";
//		
//        // Split the string
//        String[] parts = timeText.split(" ");
//
//        // Extract hours and minutes
//        int hours = Integer.parseInt(parts[0]);
//        int minutes = Integer.parseInt(parts[2]);
//
//        // Convert to total minutes
//        int totalMinutes = (hours * 60) + minutes;
//
//        System.out.println("Total minutes: " + totalMinutes);
//	
//	
		
//		String settingproRateRule;
////		settingproRateRule  = "260 Rule";
////		settingproRateRule  = "365 Rule";
//		settingproRateRule  = "WDR Rule";
//		
//		String[] a = settingproRateRule.split(" ");
//		settingproRateRule = a[0];
//		System.out.println(settingproRateRule);
//		
//	    float annualActualSalary = 1000f;
//	    float pension = 3f;
//	    float ni = 13.8f;
//		float totalWeeks = 52.14286f;
//		int WorkPatternContractualDays = 7;
//		float dailyEmployerCost;
//	    
//		if(settingproRateRule == "260" || settingproRateRule == "365")
//		{
//			int proRateRule = Integer.parseInt(settingproRateRule);
//			float dailyActualSalary = annualActualSalary / proRateRule;
//			dailyEmployerCost = dailyActualSalary + (dailyActualSalary * (pension/100)) + (dailyActualSalary * (ni/100));
//		}
//		else
//		{
//
//			float CDIAYAPWP = totalWeeks * WorkPatternContractualDays;
//			Float dailyActualSalary = annualActualSalary / CDIAYAPWP ;
//			dailyEmployerCost = dailyActualSalary + (dailyActualSalary * (pension/100)) + (dailyActualSalary * (ni/100));
//
//		}
//
//	
//		System.out.println("settingproRateRule = " +settingproRateRule);
//		System.out.println("annualActualSalary = "+annualActualSalary);
//		System.out.println("pension = "+pension);
//		System.out.println("ni = "+ni);
//		System.out.println("totalWeeks = "+totalWeeks);
//		System.out.println("dailyEmployerCost = "+dailyEmployerCost);
//	}
//		

//		for(int i=1;i<10;i++) {
//			if(i==3) {	
//				
//				System.out.println(i+"afdafdad");
//				continue;
//				
//				
//				}
//			System.out.println(i);
//		}
		
	
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	       
/*   		System.out.println("enter the number");
 		int no =s.nextInt();
	        int mul=1;
	        while(no>0) {
	        	mul=mul*(no%10);      //!= mul*no%10 or == int d=no%10..mul=mul*d;
	        	no=no/10;
	        }
	       System.out.println(mul);                          */
	       
//
//System.out.println("7)***********to check whether the given no is SPY NO or not");	       
////SPY NO-- If the sum of all the digits is equal to the product of all digits.	       
//	       
///*	       System.out.println("enter the number");
//	       int no = s.nextInt();
//	       int originalno=no;
//	       int sum=0; int mul=1;
//	       while(no>0) {
//	    	   sum=no%10 + sum;              // or int d=no%10;
//	    	   mul=no%10*mul;
//	    	   no=no/10;
//	    	   
//	       }
//	       if(sum==mul) {
//	    	   System.out.println(originalno+ " is a SPY NO.");
//	       }
//	       else
//	    	   System.out.println(originalno +" is not a SPY NO.");         */
//	       
//	       
//	
//System.out.println("8)***********to check whether the given no is BUZZ NO or not");	       
////Buzz numbers-- are those numbers that are divisible by seven or end with seven	       
//	       
///*			System.out.println("enter the number");
//			int no = s.nextInt();
//	       if(no%7==0 || no%10==7)
//	    	   System.out.println(no+ " is a BUZZ NO.");
//	       else
//	    	   System.out.println(no + " is not a BUZZ NO.");      */
//	      
//	       
//	       
//System.out.println("9)***********to print the multiplication table of given no.");	       
//	       
///*     		System.out.println("enter the number");
//			int no = s.nextInt();	       
//	       for(int i=1;i<=10;i++) {
//	    	   System.out.println(no+"*"+i+"="+no*i);
//	       }                                                           */
//	       
//	       
//	       
//System.out.println("10)***********to print the multiplication table in b/w the range");	       
//	       
///*			System.out.println("enter the range begins");
//			int begins = s.nextInt();
//			System.out.println("enter the range end");
//			int end = s.nextInt();
//	       for(int no=begins;no<=end;no++) {
//	    	   System.out.println("the multiplication table of"+ no+"  is");
//	    	   
//	    	   for(int i=1;i<=10;i++) {
//	    		   System.out.println(no+"*"+i+"="+no*i);
//	    	   }
//	    	   
//	       } 
		
		
	}
}
