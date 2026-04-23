package stepdefinition;


import Base.BaseTest;
import io.cucumber.java.en.*;
import pages.*;
import utilities.ScreenshotUtil;

public class ZigWheelsSteps extends BaseTest {

    HomePage home;
    UpcomingBikesPage bikes;
    UsedCarsPage used;
    LoginPage login;

    @Given("user launches ZigWheels")
    public void user_launches_zig_wheels() {
    	launchBrowser();
    }


    @When("user navigates to upcoming bikes")
    public void user_navigates_to_upcoming_bikes() {
    	home = new HomePage(driver);
        home.goToUpcomingBikes();

        ScreenshotUtil.takeScreenshot(driver,"upcoming_bikes","1_upcoming_bikes_page");
    }

        
    @And("filters Honda bikes")
    public void filters_honda_bikes() {
        bikes = new UpcomingBikesPage(driver);
        bikes.selectHonda();

        ScreenshotUtil.takeScreenshot(driver,"upcoming_bikes","2_honda_bikes");
    }
    

    
    @And("lists bikes below 4 lakh")
    public void lists_bikes_below_4_lakh() {
        bikes.printBikesBelow4Lakh();
    }

    
    @And("navigates to used cars and selects city")
    public void navigates_to_used_cars_and_selects_city() {

        home.goToUsedCars();

        used = new UsedCarsPage(driver);
        used.selectCity("Chennai");
        used.printPopularBrands();

//        ScreenshotUtil.takeScreenshot(driver,"used_cars","3_popular_brands_chennai");
    }


    @And("attempts invalid Google login")
    public void attempts_invalid_google_login(){
        login = new LoginPage(driver);
        login.invalidLogin("invalid@gmail");
    }

    @Then("error message should be displayed")
    public void error_message_should_be_displayed() {
    }
}
