package Base;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import utilities.ConfigReader;
import utilities.DriverFactory;

public class BaseTest {

    protected WebDriver driver;
    
    public void launchBrowser() {
        driver = DriverFactory.getDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts()
              .implicitlyWait(Duration.ofSeconds(
                  Integer.parseInt(ConfigReader.get("implicitWait"))
              ));
        driver.get(ConfigReader.get("url"));
    }
    
    
    public void closeBrowser() {
        driver.quit();
    }
}