package hooks;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;

public class Hook {
	@Before
	public void setup() {
		System.out.println("Browser setup done");
	}
	@After
	public void teardown() {
		System.out.println("Close Browser done");
	}

	
	@BeforeStep
	public void beforeEachStep() {
		System.out.println("This method will always execue before each step");
	}
	
	@AfterStep
	public void afterEachStep() {
		System.out.println("This method will always execue after each step");
	}

}
