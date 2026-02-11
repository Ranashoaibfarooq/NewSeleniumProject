package pageObjects.items;

import Base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SearchResultsPage extends BasePage {

    @FindBy(xpath = "//input[@placeholder='Search']")
    WebElement txtSerachItem;

    @FindBy(xpath = "//i[@class='fa fa-search']")
    WebElement btnSearch;

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public void searchItem(String Item){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(txtSerachItem));

        txtSerachItem.clear();
        txtSerachItem.sendKeys(Item);
    }
    public void clickSearchButton(){
        btnSearch.click();
    }

}
