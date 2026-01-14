package hooks;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeSuite;

import core.ScrenshotUtility;
import driversetup.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class CoreHooks extends DriverFactory {
	
	private WebDriver driver;
	
	@BeforeSuite
	public void cleanAllureResultsAndScreenshots() {
		System.out.println("clening Allure results and screenshots before");
	}
	
	@Before
	public void beforeScenario() {
		setup();
		driver = DriverFactory.driver;
	}
	@After
	public void afterScenario(Scenario scenario) {
		
		if(scenario.isFailed())
		{
			ScrenshotUtility.captureScreenshot(driver, scenario.getName());
			System.out.println("Screenshot saved at: " + "\"C:\\swapnil\\java velocity\\screenshotjava\"/");
		}
		
		tearDown();
	}

}
