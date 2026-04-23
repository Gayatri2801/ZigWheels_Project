package stepdefinition;


import Base.BaseTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utilities.ScreenshotUtil;

public class Hooks extends BaseTest {

    // Runs BEFORE EACH scenario
    @Before
    public void setUp() {
    	launchBrowser();
    }

    // Runs AFTER EACH scenario
    @After
    public void tearDown(Scenario scenario) {

        // Screenshot ONLY if scenario fails
        if (scenario.isFailed()) {
            ScreenshotUtil.takeScreenshot(
                driver,
                "failed_scenarios",
                scenario.getName().replaceAll(" ", "_")
            );
        }

        // Close browser
        closeBrowser();
    }
}
