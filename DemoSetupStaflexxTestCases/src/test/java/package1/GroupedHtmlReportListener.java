package package1;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class GroupedHtmlReportListener implements ITestListener {
	
//	public class CustomReportListener implements ITestListener {
//		private PrintWriter writer;
//    @Override
//    public void onTestSuccess(ITestResult result) {
//        System.out.println("✅ PASSED: " + result.getMethod().getMethodName());
//    }
//
//    @Override
//    public void onTestFailure(ITestResult result) {
//        System.out.println("❌ FAILED: " + result.getMethod().getMethodName());
//    }
//
//    // Don't override onTestSkipped to hide skipped methods
//    @Override
//    public void onStart(ITestContext context) {
//        System.out.println("=== TEST STARTED: " + context.getName() + " ===");
//    }
//
//    @Override
//    public void onFinish(ITestContext context) {
//        System.out.println("=== TEST FINISHED: " + context.getName() + " ===");
//    }
	
	  
	
	
//	@Override
//	    public void onStart(ITestContext context) {
//	        try {
//	            writer = new PrintWriter(new BufferedWriter(new FileWriter("test-report.txt", false)));
//	            writer.println("=== TEST STARTED: " + context.getName() + " ===");
//	        } catch (IOException e) {
//	            e.printStackTrace();
//	        }
//	    }
//
//	    @Override
//	    public void onTestSuccess(ITestResult result) {
//	        writer.println("✅ PASSED: " + result.getMethod().getMethodName());
//	    }
//
//	    @Override
//	    public void onTestFailure(ITestResult result) {
//	        writer.println("❌ FAILED: " + result.getMethod().getMethodName());
//	    }
//
//	    @Override
//	    public void onFinish(ITestContext context) {
//	        writer.println("=== TEST FINISHED: " + context.getName() + " ===");
//	        writer.close();
//	    }
//	
	
	
	
	
//	public class HtmlReportListener implements ITestListener {
//	
//	   List<String> passedTests = new ArrayList<>();
//	    List<String> failedTests = new ArrayList<>();
//	    List<String> skippedTests = new ArrayList<>();
//	    String reportPath = "test-output/custom-report Adi all classes.html";
//
//	    @Override
//	    public void onTestSuccess(ITestResult result) {
//	        passedTests.add(result.getMethod().getMethodName());
//	    }
//
//	    
//	    @Override
//	    public void onTestFailure(ITestResult result) {
//	        failedTests.add(result.getMethod().getMethodName());
//	    }
//	    
//	    @Override
//	    public void onTestSkipped(ITestResult result) {
//	    	skippedTests.add(result.getMethod().getMethodName());
//	    }
//	    @Override
//	    public void onFinish(ITestContext context) {
//	        try {
//	            FileWriter writer = new FileWriter(reportPath);
//	            writer.write("<html><head><title>Test Report</title>");
//	            writer.write("<style>");
//	            writer.write("body { font-family: Arial; margin: 20px; }");
//	            writer.write(".passed { color: green; }");
//	            writer.write(".failed { color: red; }");
//	            writer.write(".skipped { color: blue; }");
//	            writer.write("h2 { border-bottom: 1px solid #ddd; }");
//	            writer.write("</style>");
//	            writer.write("</head><body>");
//	            writer.write("<h1>Test Execution Summary</h1>");
//
//	            writer.write("<h2 class='passed'>✅ Passed Tests (" + passedTests.size() + ")</h2><ul>");
//	            for (String testName : passedTests) {
//	                writer.write("<li class='passed'>" + testName + "</li>");
//	            }
//	            writer.write("</ul>");
//
//	            writer.write("<h2 class='failed'>❌ Failed Tests (" + failedTests.size() + ")</h2><ul>");
//	            for (String testName : failedTests) {
//	                writer.write("<li class='failed'>" + testName + "</li>");
//	            }
//	            
//	            writer.write("<h2 class='skipped'>❌ skipped Tests (" + skippedTests.size() + ")</h2><ul>");
//	            for (String testName : skippedTests) {
//	                writer.write("<li class='skipped'>" + testName + "</li>");
//	            }
//	            
//	            writer.write("</ul>");
//
//	            writer.write("</body></html>");
//	            writer.close();
//
//	            System.out.println("✅ HTML report generated: " + reportPath);
//
//	        } catch (IOException e) {
//	            e.printStackTrace();
//	        }	
//	
	
	
	
	  // Structure: ClassName -> (Passed/Failed list of test names)
    private final Map<String, List<String>> passedTests = new HashMap<>();
    private final Map<String, List<String>> failedTests = new HashMap<>();
    private final Map<String, List<String>> SkippedTests = new HashMap<>();//
    private final String reportPath = "test-output/grouped-report one class.html";

    @Override
    public void onTestSuccess(ITestResult result) {
        String className = result.getTestClass().getName();
        passedTests.computeIfAbsent(className, k -> new ArrayList<>()).add(result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String className = result.getTestClass().getName();
        failedTests.computeIfAbsent(className, k -> new ArrayList<>()).add(result.getMethod().getMethodName());
    }
    
    public void onTestSkipped(ITestResult result) {//
        String className = result.getTestClass().getName();
        SkippedTests.computeIfAbsent(className, k -> new ArrayList<>()).add(result.getMethod().getMethodName());
    }

    @Override
    public void onFinish(ITestContext context) {
        try {
            FileWriter writer = new FileWriter(reportPath);
            writer.write("<html><head><title>Grouped Test Report</title>");
            writer.write("<style>");
            writer.write("body { font-family: Arial; margin: 20px; }");
            writer.write("h1 { text-align: center; }");
            writer.write("h2 { color: #333; border-bottom: 1px solid #ccc; }");
            writer.write(".passed { color: green; }");
            writer.write(".failed { color: red; }");
            writer.write("</style></head><body>");

            writer.write("<h1>TestNG Grouped Report</h1>");

            // Combine all class names
            Set<String> allClasses = new HashSet<>();
            allClasses.addAll(passedTests.keySet());
            allClasses.addAll(failedTests.keySet());
            allClasses.addAll(SkippedTests.keySet());//

            for (String className : allClasses) {
                writer.write("<h2>Class: " + className + "</h2>");

                // Passed tests
                List<String> passed = passedTests.getOrDefault(className, new ArrayList<>());
                writer.write("<h3 class='passed'>✅ Passed (" + passed.size() + ")</h3><ul>");
                for (String testName : passed) {
                    writer.write("<li class='passed'>" + testName + "</li>");
                }
                writer.write("</ul>");

                // Failed tests
                List<String> failed = failedTests.getOrDefault(className, new ArrayList<>());
                writer.write("<h3 class='failed'>❌ Failed (" + failed.size() + ")</h3><ul>");
                for (String testName : failed) {
                    writer.write("<li class='failed'>" + testName + "</li>");
                }
                writer.write("</ul>");
                
                // Adi Skipped tests
                List<String> skipped = SkippedTests.getOrDefault(className, new ArrayList<>());
                writer.write("<h3 class='skipped'>❌ Skipped (" + skipped.size() + ")</h3><ul>");
                for (String testName : skipped) {
                    writer.write("<li class='skipped'>" + testName + "</li>");
                }
                writer.write("</ul>");
            }

            writer.write("</body></html>");
            writer.close();
            System.out.println("✅ HTML report generated at: " + reportPath);

        } catch (IOException e) {
            e.printStackTrace();
        }
	
	
	
	    }
	
}
