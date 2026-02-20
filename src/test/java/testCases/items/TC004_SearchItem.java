package testCases.items;

import org.testng.annotations.Test;
import pageObjects.authenticaion.HomePage;
import pageObjects.authenticaion.LoginPage;
import pageObjects.items.SearchResultsPage;
import Base.BaseClass;


public class TC004_SearchItem extends BaseClass {
    @Test
    public void Verify_SearchItem() {
        //HomePage
        HomePage hp = new HomePage(driver);
        hp.clickMyAccount();
        hp.clickLogin();

        //LoginPage
        LoginPage LP = new LoginPage(driver);
        LP.setEmail("email");
        LP.setPassword("password");
        LP.clickLogin();
        logger.info("*****User Logged In*******");


        //SearchingPage
        logger.info("*****Start Searching Item*******");
        SearchResultsPage SP = new SearchResultsPage(driver);
        SP.searchItem("mac");
        SP.clickSearchButton();
        logger.info("*****Ending Searching Item*******");
    }


}



