package utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class DriverFactory {

    private static WebDriver driver;

    public static WebDriver getDriver() {

        if (driver == null) {

            String browser = ConfigReader.get("browser");

            switch (browser.toLowerCase()) {

                case "edge":
                    driver = new EdgeDriver();
                    break;

                case "chrome":
                default:
                    driver = new ChromeDriver();
                    break;
            }
        }
        return driver;
    }
}