package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.LoginPage;
import pageObjects.SwagLabsHomePage;
import testBase.BaseClass;

public class TC001_LoginTest extends BaseClass {

    @Test(groups = {"Sanity", "Master"})
    public void verify_login() {
        logger.info("****** Starting TC_001_LoginTest (Swag Labs Login) *****");

        try {
            // Login Page
            LoginPage lp = new LoginPage(driver);
            lp.enterUsername(p.getProperty("username"));   // from config.properties
            lp.enterPassword(p.getProperty("password"));   // from config.properties
            lp.clickLogin();
            logger.info("Login action performed");

            // Inventory Page validation
            SwagLabsHomePage invPage = new SwagLabsHomePage(driver);
            boolean isInventoryLoaded = invPage.getAllItems().size() > 0;

            Assert.assertTrue(isInventoryLoaded, "Login failed - Inventory page not loaded");
            logger.info("Login successful, Inventory page displayed");

        } catch (Exception e) {
            logger.error("Exception occurred during login test: " + e.getMessage());
            Assert.fail("Test failed due to exception");
        }

        logger.info("****** Finished TC_001_LoginTest *****");
    }
}

