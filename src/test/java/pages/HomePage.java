package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;

public class HomePage {

    WebDriver driver;
    Actions actions;

    By newBikes = By.xpath("//span[text()='NEW BIKES']");
    By upcoming = By.xpath("//a[@href='/upcoming-bikes']");
    By more = By.xpath("//span[text()='MORE']");
    By usedCars = By.xpath("//a[@href='/used-car']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        actions = new Actions(driver);
    }

    public void goToUpcomingBikes() {
        actions.moveToElement(driver.findElement(newBikes)).perform();
        driver.findElement(upcoming).click();
    }

    public void goToUsedCars() {
        actions.moveToElement(driver.findElement(more)).perform();
        driver.findElement(usedCars).click();
    }
}

