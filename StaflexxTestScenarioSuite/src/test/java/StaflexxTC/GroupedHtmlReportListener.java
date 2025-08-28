package StaflexxTC;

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
