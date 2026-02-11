package testCases.authenticaion;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.authenticaion.AccountRegistrationPage;
import pageObjects.authenticaion.HomePage;
import Base.BaseClass;

public class TC001_AccountRegistration extends BaseClass {

    private static final Logger logger = LogManager.getLogger(TC001_AccountRegistration.class);

    @Test
    public void verifyAccountRegistration() {
        try {
            logger.info("****** Starting The Test Case ******");

            HomePage hp = new HomePage(driver);
            hp.clickMyAccount();
            logger.info("Clicked On MyAccount");

            hp.ClickRegister();
            logger.info("Clicked On Register");

            AccountRegistrationPage ARP = new AccountRegistrationPage(driver);

            logger.info("Providing Customer Details....");
            ARP.setFirstName(randomString().toUpperCase());
            ARP.setLastName(randomString().toUpperCase());
            ARP.setEmail(randomString() + "@gmail.com");
            ARP.setPhoneNumber(randomNumbers());

            String password = randomAlphaNumbers();
            ARP.setPassword(password);
            ARP.setConfirmPassword(password);
            ARP.setPrivacyPolicy();
            ARP.setContinue();

            logger.info("Validating expected message...");
            String confirmationMsg = ARP.getConfirmationMsg();

            Assert.assertEquals(
                    confirmationMsg,
                    "Your Account Has Been Created!",
                    "Account registration failed!"
            );

            logger.info("***** Finished The Test Case *****");

        } catch (Exception e) {
            logger.error("Test Failed due to exception: ", e);
            Assert.fail("Exception occurred: " + e.getMessage());
        }
    }
}
