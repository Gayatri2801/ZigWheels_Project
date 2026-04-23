package utilities;



import java.io.File;
import org.openqa.selenium.*;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtil {

    public static void takeScreenshot(WebDriver driver, String folder, String name) {
        try {
            String path = System.getProperty("user.dir")+ "/screenshots/" + folder;
            new File(path).mkdirs();

            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileHandler.copy(src, new File(path + "/" + name + ".png"));
        } 
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
