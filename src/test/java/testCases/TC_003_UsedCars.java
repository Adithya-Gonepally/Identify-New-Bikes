package testCases;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pageObjects.BasePage;
import pageObjects.UpComingBikes;
import pageObjects.usedCars;
import testBase.BaseClass;

import java.io.IOException;

public class TC_003_UsedCars extends BaseClass {

    private usedCars us;

    @BeforeMethod
    public void driverinitialization() {
        us = new usedCars(driver);
    }
    @Test(priority = 0)
    public void usedCars(){
        try {
            logger.info("** Started TC_003_UsedCars **");


            us.hoverOverMore();
            logger.info("Hovered over More");

            us.clickUsedCars();
            logger.info("Clicked on Used Cars");


        }
        catch(Exception e){
            logger.error("Error occurred: ", e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 1,dependsOnMethods = "usedCars")
    public void popularModels() throws IOException {
        try {
            us.clickChennai();
            logger.info("Selected City as Chennai");

            us.allModels();
            logger.info("Retrieved all Popular Models");

            logger.info("** Finished TC_003_UsedCars **");
        }
        catch(Exception e){
            logger.error("Error occurred: ", e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

}
