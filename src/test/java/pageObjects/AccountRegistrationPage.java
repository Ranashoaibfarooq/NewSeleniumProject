package pageObjects;

import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {

    public AccountRegistrationPage(WebDriver driver) {
        super(driver);
    }
    @FindBy(xpath = "//input[@id='input-firstname']")
    WebElement txtFirstName;
    @FindBy(xpath = "//input[@id='input-lastname']")
    WebElement txtLastName;
    @FindBy(xpath = "//input[@id='input-email']")
    WebElement txtEmail;
    @FindBy(xpath = "//input[@id='input-telephone']")
    WebElement txtPhoneNumber;
    @FindBy(xpath = "//input[@id='input-password']")
    WebElement txtPasword;
    @FindBy(xpath = "//input[@id='input-confirm']")
    WebElement txtConfirmPassword;
    @FindBy(xpath = "//input[@name='agree']")
    WebElement PrivacyPolicy;
    @FindBy(xpath = "//input[@value='Continue']")
    WebElement btnContinue;
    @FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
    WebElement msgConfirmation;

    public void setFirstName(String Fname){
        txtFirstName.sendKeys(Fname);
    }
    public void setLastName(String Lname){
        txtLastName.sendKeys(Lname);
    }
    public void setEmail(String Email){
        txtEmail.sendKeys(Email);
    }
    public void setPhoneNumber(String Pnumber){
        txtPhoneNumber.sendKeys(Pnumber);
    }
    public void setPassword(String Paswd){
        txtPasword.sendKeys(Paswd);
    }
    public void setConfirmPassword(String Cpaswd){
        txtConfirmPassword.sendKeys(Cpaswd);
    }
    public void setPrivacyPolicy(){
        PrivacyPolicy.click();
    }
    public void setContinue(){
        btnContinue.click();
    }

    public String getConfirmationMsg(){
        try{
            return (msgConfirmation.getText());
        }
        catch (Exception e){
            return (e.getMessage());
        }
    }

}
