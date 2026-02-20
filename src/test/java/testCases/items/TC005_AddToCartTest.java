package testCases.items;

import Base.BaseClass;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.authenticaion.HomePage;
import pageObjects.authenticaion.LoginPage;
import pageObjects.items.AddToCartPage;

public class TC005_AddToCartTest extends BaseClass {

    @Test
    public void Verify_AddTwoRandomItemsToCart() {

        HomePage hp = new HomePage(driver);
        hp.clickMyAccount();
        hp.clickLogin();

        LoginPage lp = new LoginPage(driver);
        lp.setEmail("email");
        lp.setPassword("password");
        lp.clickLogin();

        logger.info("***** User Logged In Successfully *****");

        AddToCartPage cart = new AddToCartPage(driver);

        cart.navigateToHomePage();

        cart.addFirstRandomProductToCart();
        logger.info("First random product added");

        cart.addSecondRandomProductToCart();
        logger.info("Second random product added");

        String cartText = driver.findElement(By.id("cart-total")).getText();
        logger.info("Cart Text: " + cartText);

        Assert.assertTrue(cartText.contains("2"),
                "Cart does not contain 2 items!");
    }
}