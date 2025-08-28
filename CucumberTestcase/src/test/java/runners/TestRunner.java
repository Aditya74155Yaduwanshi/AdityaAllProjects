package runners;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features/Schedule.feature",
    glue = "stepdefinitions",//"stepdefinitions",
    tags = "@tagSchedule6",//"@tagSchedule6 or @tagSchedule7"
    plugin = {"pretty", "html:target/cucumber-reports.html"},
    dryRun = false ,monochrome = true
)
public class TestRunner {


}
