package testCases.authenticaion;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.authenticaion.HomePage;
import pageObjects.authenticaion.LoginPage;
import pageObjects.authenticaion.MyAccountPage;
import Base.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass {

    @Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class)
    public void verify_loginDDT(String email, String pwd, String exp) {

        logger.info("****Starting the TC003*****");
        try {


            //HomePage
            HomePage hp = new HomePage(driver);
            hp.clickMyAccount();
            hp.clickLogin();

            logger.info("Clicked the LoginPage");

            //LoginPage
            LoginPage lp = new LoginPage(driver);
            lp.setEmail(email);
            lp.setPassword(pwd);
            lp.clickLogin();

            logger.info("Successfully Login");

            //MyAccountPage
            MyAccountPage macc = new MyAccountPage(driver);
            boolean targetPage = macc.isMyAccountPageExist();


            //Data is Valid
            if (exp.equalsIgnoreCase("Valid")) {
                if (targetPage == true) {
                    Assert.assertTrue(true);
                    macc.clickLogout();
                } else {
                    Assert.assertTrue(false);
                }
            }


            //Data is Invalid
            if (exp.equalsIgnoreCase("Invalid")) {
                if (targetPage == true) {
                    macc.clickLogout();
                    Assert.assertTrue(false);
                } else {
                    Assert.assertTrue(true);
                }
            }
        }
        catch (Exception e) {
            Assert.fail();

        }

        logger.info("****Ending the TC003*****");
    }
}
