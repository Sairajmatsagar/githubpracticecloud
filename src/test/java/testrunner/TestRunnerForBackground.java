package testrunner;
import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/resources/Features/Background.feature",
glue = "stepsforbackground",
plugin="html:target/backgroundreport.html")
public class TestRunnerForBackground {
	
}
