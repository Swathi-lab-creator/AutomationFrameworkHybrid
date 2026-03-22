package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

@CucumberOptions(
		glue = {"Pages", "Hooks"},
		plugin = {
				"pretty",
				"html:target/cucumber-reports.html",
				"json:target/cucumber.json"
		},
		monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {

	@BeforeTest(alwaysRun = true)
	@Parameters({"feature","tags"})
	public void setFeaturePath(String featurePath, String tags) {
		System.setProperty("cucumber.features", featurePath);
		System.out.println("Feature path set to: " + featurePath);
		System.setProperty("cucumber.filter.tags", tags);

	}
}