package stepDefinition;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@CucumberOptions(
		plugin = {"pretty","html:src/test/java/resources/output/cucumber.html",
				 "json:src/test/java/resources/output/cucumber.json",
				 "junit:src/test/java/resources/output/cucumber.xml"},
		
		features = "src/test/java/featuresfile/"
		,glue = {"stepDefinition"},
		tags = "@tag333",
		dryRun = false, monochrome = true

		)

@RunWith(Cucumber.class)
public class TestRunnerdumb {

}
