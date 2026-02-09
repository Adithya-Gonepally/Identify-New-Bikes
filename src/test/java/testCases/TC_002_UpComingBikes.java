package testCases;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pageObjects.UpComingBikes;
import testBase.BaseClass;

public class TC_002_UpComingBikes extends BaseClass {

    private UpComingBikes up;

    @BeforeMethod
    public void driverinitialization() {
        up = new UpComingBikes(driver);
    }

    @Test(priority = 0)
    public void upComingBikesTest() throws InterruptedException {
        try {
            logger.info("** Starting TC_002_UpComingBikes **");

            up.hoveronnewBikess();
            logger.info("Hovered on NewBikes");

            up.upcomingBikess();
            logger.info("Clicked on Upcoming Bikes");

        } catch (Exception e) {
            logger.error("Error occurred: ", e);
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 1, dependsOnMethods = "upComingBikesTest")
    public void specificBrand() throws InterruptedException {
        try {
            up.selectBikeModel();
            logger.info("Selected the Bike Model");

            up.bikesDetails();
            logger.info("Retrieved Bike Details");

            logger.info("** Finished TC_002_UpComingBikes **");
        } catch (Exception e) {
            logger.error("Error occurred: ", e);
            Assert.fail(e.getMessage());
        }
    }
}
