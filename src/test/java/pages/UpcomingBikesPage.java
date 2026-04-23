package pages;



import java.util.List;
import org.openqa.selenium.*;

public class UpcomingBikesPage {

    WebDriver driver;

    By honda = By.xpath("//a[@title='upcoming Honda bikes']");
    By bikes = By.xpath("//li[contains(@class,'modelItem')]");
    By prices = By.xpath("//div[contains(@title,'Price')]");

    public UpcomingBikesPage(WebDriver driver) {
        this.driver = driver;
    }

    public void selectHonda() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();",driver.findElement(honda));
    }

//    public void printBikesBelow4Lakh() {
//
//        List<WebElement> bikeList = driver.findElements(bikes);
//        List<WebElement> priceList = driver.findElements(prices);
//
//        for (int i = 0; i < bikeList.size(); i++) {
//            String p = priceList.get(i).getText();
//            if (p.contains("Rs") && !p.contains("Lakh")) {
//                System.out.println(bikeList.get(i).getText());
//            }
//        }
//    }
    
    
    
    
    public void printBikesBelow4Lakh() {

        List<WebElement> bikeList = driver.findElements(bikes);
        List<WebElement> priceList = driver.findElements(prices);

        System.out.println("Bikes priced at 4 lakh or below:\n");

        for (int i = 0; i < bikeList.size(); i++) {

            String priceText = priceList.get(i).getText().trim();
            double priceInLakh = 0.0;

            try {
                if (priceText.contains("Lakh")) {
                    // Example: "3.5 Lakh"
                    priceInLakh = Double.parseDouble(priceText.replaceAll("[^0-9.]", ""));
                }
                else if (priceText.contains("Rs")) {
                    // Example: "Rs. 2,00,000"
                    double priceInRupees = Double.parseDouble(priceText.replaceAll("[^0-9]", ""));
                    priceInLakh = priceInRupees / 100000;
                }

                // core requirement
                if (priceInLakh <= 4.0) {
                    System.out.println(bikeList.get(i).getText()+ " ---> " + priceText);
                }

            } catch (Exception e) {
                // ignore parsing issues
            }
        }
    }
}
