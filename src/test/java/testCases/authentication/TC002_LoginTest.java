package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import Base.BaseClass;
import pageObjects.Authentication.HomePage;
import pageObjects.Authentication.LoginPage;
import pageObjects.Authentication.MyAccountPage;

public class TC002_LoginTest extends BaseClass {
    @Test
    public void verify_login() {
        logger.info("***** Starting TC_002 ******");
        try {


            //HomePage
            HomePage hp = new HomePage(driver);
            hp.clickMyAccount();
            hp.clickLogin();

            logger.info("Clicked the LoginPage");

            //LoginPage
            LoginPage lp = new LoginPage(driver);
            lp.setEmail(p.getProperty("email"));
            lp.setPassword(p.getProperty("password"));
            lp.clickLogin();

            logger.info("Successfully Login");

            //MyAccountPage
            MyAccountPage macc = new MyAccountPage(driver);
            boolean targetPage = macc.isMyAccountPageExist();
            Assert.assertTrue(targetPage); //Assert.assertEquals(targetPage,true,"LoginFailed");


            logger.info("***** Ending TC_002 ******");

        }catch (Exception e){
            Assert.fail();
        }
    }





}


