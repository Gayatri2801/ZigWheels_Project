package pages;



import java.util.List;
import org.openqa.selenium.*;

public class UsedCarsPage {

    WebDriver driver;

    By city = By.xpath("//input[@placeholder='Enter Your City']");
    By brands = By.xpath("//label[contains(@for,'bycarid')]");
    By search = By.id("ui-id-5");

    public UsedCarsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void selectCity(String name) {
        driver.findElement(city).sendKeys(name);
        driver.findElement(search).click();
    }

    public void printPopularBrands() {
        List<WebElement> list = driver.findElements(brands);
        for (WebElement e : list) {
            System.out.println(e.getText());
        }
    }
}
