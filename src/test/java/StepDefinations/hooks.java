package StepDefinations;

import java.sql.Driver;

import io.cucumber.java.After;
import utils.TestcontextSetup;

public class hooks {
	TestcontextSetup testcontextSetup;
	
	public hooks(TestcontextSetup testcontextSetup) {
		
	}
	
	
	@After
	public void AfterScenario() {
		testcontextSetup.testBase.driver.quit();

	}

}
