package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.LoginPage;
import pageObjects.SwagLabsHomePage;
import testBase.BaseClass;
import utilities.DataProviders;

/*
Data is valid  - login success - test pass
                 login failed  - test fail

Data is invalid - login success - test fail
                 login failed  - test pass
*/

public class TC002_LoginDDT extends BaseClass {

    @Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class, groups = "Datadriven")
    public void verify_loginDDT(String username, String password, String exp) throws InterruptedException {
        logger.info("***** Starting TC_002_LoginDDT (Swag Labs) *****");

        try {
            // 🔹 Login Page
            LoginPage lp = new LoginPage(driver);
            lp.enterUsername(username);
            lp.enterPassword(password);
            lp.clickLogin();
            logger.info("Login attempted with -> " + username + " / " + password);

            // 🔹 Home Page (Inventory + Logout + Alert)
            SwagLabsHomePage homePage = new SwagLabsHomePage(driver);
            boolean loginSuccess = homePage.isInventoryPageExists();

            if (exp.equalsIgnoreCase("Valid")) {
                if (loginSuccess) {
                    Assert.assertTrue(true, "Valid login successful as expected");
                    logger.info("Valid login test passed");
                    homePage.handleAlertAndLogout(); // logout after valid login
                    homePage.clickLogout();
                    
                } else {
                    Assert.fail("Valid login failed unexpectedly");
                }
            }

            else if (exp.equalsIgnoreCase("Invalid")) {
                if (loginSuccess) {
                    Assert.fail("Invalid login succeeded unexpectedly");
                    homePage.handleAlertAndLogout(); // still logout to reset state
                    homePage.clickLogout();
                } else {
                    Assert.assertTrue(true, "Invalid login failed as expected");
                    logger.info("Invalid login test passed");
                }
            }

        } catch (Exception e) {
            logger.error("Exception during DDT login test: " + e.getMessage());
            Assert.fail("Test failed due to exception");
        }

        logger.info("***** Finished TC_002_LoginDDT *****");
    }
}

