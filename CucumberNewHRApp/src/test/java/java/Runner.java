import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@CucumberOptions(		
	 plugin = {"pretty","html:src/test/resources/output/cucumber.html",
			  "json:src/test/resources/output/cucumber.json",
			  "junit:src/test/resources/output/cucumber.xml"},
	 
	 features = {"src/test/resources/featurefile/"},
	 glue = {"StepDefinition"},
	 tags = "@tag222",
	 dryRun = false, monochrome = true)	

	 
	@RunWith(Cucumber.class)
	 public class Runner {

	 }
