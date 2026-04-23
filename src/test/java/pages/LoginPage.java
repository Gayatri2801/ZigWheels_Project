package pages;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utilities.ScreenshotUtil;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    By icon = By.id("des_lIcon");
    By google = By.xpath("//div[contains(@class,'googleSignIn')]");
    By email = By.xpath("//input[@type='email']");
    By next = By.xpath("//span[text()='Next']");
    By error = By.xpath("//div[contains(@class,'Ekjuhf')]");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public void invalidLogin(String mail) {

        // Click login icon
        WebElement loginIcon = wait.until(
                ExpectedConditions.elementToBeClickable(icon));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", loginIcon);

        //  Store parent window
        String parentWindow = driver.getWindowHandle();

        // Click Google Sign‑In
        WebElement googleBtn = wait.until(
                ExpectedConditions.elementToBeClickable(google));
        googleBtn.click();

        // Switch to new Google window
        Set<String> windows = driver.getWindowHandles();
        for (String window : windows) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }

        //  Wait for email textbox in Google window
        WebElement emailBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(email));
        emailBox.sendKeys(mail);

        driver.findElement(next).click();

        //  Capture error message
        WebElement errMsg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(error));

        System.out.println("\nGoogle Login Error Message:");
        System.out.println(errMsg.getText());
        
        ScreenshotUtil.takeScreenshot(driver,"error","4_invalid_email_error");


        // Switch back to ZigWheels
        driver.switchTo().window(parentWindow);
    }
}