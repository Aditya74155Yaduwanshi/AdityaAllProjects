package testingDashboard;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;

public class asasas {
public static void main(String[] args) throws FileNotFoundException {
	   // Redirect System.out to a file
//    PrintStream fileOut = new PrintStream(new FileOutputStream("test-output/report.txt"));
//    System.setOut(fileOut);
//	
//    PrintStream htmlOut = new PrintStream(new FileOutputStream("test-output/report2.html"));
//    System.setOut(htmlOut);
//
//    System.out.println("Test started...");
//    System.out.println("Login successful");
//    System.out.println("Test completed.");

	// Report location
    ExtentHtmlReporter spark = new ExtentHtmlReporter("test-output/ExtentReport delete.html");

    // Report manager
    ExtentReports extent = new ExtentReports();
    extent.attachReporter(spark);

    // Sample test logs
    ExtentTest test1 = extent.createTest("Login Test");
    String aa ="126131";
    test1.pass(aa);
//    extent.flush();
    test1.pass("Entered credentials");
//    extent.flush();
    test1.pass("Logged in  aaaa successfully");
//    int ab=2/0;
    extent.flush();
    ExtentTest test2 = extent.createTest("Logout Test");
    ExtentTest test21 = extent.createTest("Logout 21Test");
    ExtentTest test22 = extent.createTest("Logout22 Test");
    ExtentTest test23 = extent.createTest("Logout22 Test");
    ExtentTest test24 = extent.createTest("Logout22 Test");
    ExtentTest test25 = extent.createTest("Logout22 Test");
    ExtentTest test26 = extent.createTest("Logout22 Test");
    ExtentTest test27 = extent.createTest("Logout22 Test");
    ExtentTest test28 = extent.createTest("Logout22 Test");
    ExtentTest test29 = extent.createTest("Logout22 Test");
    ExtentTest test31 = extent.createTest("Logout 21Test");
    ExtentTest test32 = extent.createTest("Logout22 Test");
    ExtentTest test33 = extent.createTest("Logout22 Test");
    ExtentTest test34 = extent.createTest("Logout22 Test");
    ExtentTest test35 = extent.createTest("Logout22 Test");
    ExtentTest test36 = extent.createTest("Logout22 Test");
    ExtentTest test37 = extent.createTest("Logout22 Test");
    ExtentTest test38 = extent.createTest("Logout22 Test");
    ExtentTest test39 = extent.createTest("Logout22 Test");

    
    test2.info("Trying to logout");
    test2.fail("Logout button not aaaa found");

    test22.fail("Logout button not aaaa found");

     extent.flush(); // Write to file    
	
	
	
//	
//    // Create output directory if needed
//    new File("test-output").mkdirs();
//
//    // Redirect System.out to an HTML file
//    PrintStream htmlOut = new PrintStream(new FileOutputStream("test-output/console-report3.html"));
//    System.setOut(htmlOut);
//
//    // Start HTML
//    System.out.println("<html><head><title>Console Report</title></head><body>");
//    System.out.println("<h1 style='color:darkblue;'>Console Output Report</h1>");
//    System.out.println("<pre style='font-family: monospace; background:#f4f4f4; padding:10px;'>");
//
//    // --- Everything below will be printed into the HTML file ---
//    System.out.println("Test Execution Started...");
//    System.out.println("Step 1: Browser launched");
//    System.out.println("Step 2: Navigated to login page");
//    System.out.println("Step 3: Entered credentials");
//    System.out.println("Step 4: Clicked Login button");
//    System.out.println("Step 5: Logged in successfully ✅");
//    System.out.println("Test Execution Completed.");
//
//    // --- End of printable content ---
//
//    System.out.println("</pre>");
//    System.out.println("</body></html>");
//
//    htmlOut.close();

	
	
	
	
    
}
}
