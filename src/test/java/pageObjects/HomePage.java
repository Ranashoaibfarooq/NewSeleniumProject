package pageObjects;

import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import javax.swing.plaf.PanelUI;
import java.sql.Driver;

public class HomePage extends BasePage {

    public HomePage (WebDriver driver){
        super(driver);
    }
    @FindBy(xpath = "//a[@title='My Account']")
    WebElement lnkAccount;

    @FindBy(xpath ="//a[normalize-space()='Register']")
    WebElement lnkRgister;

    @FindBy(linkText ="Login")
    WebElement linkLogin;





    public void ClickRegister(){
        lnkRgister.click();
    }
    public void clickMyAccount(){
        lnkAccount.click();
    }
    public void clickLogin(){linkLogin.click();}

}