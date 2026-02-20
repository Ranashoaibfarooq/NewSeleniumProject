package pageObjects.items;

import Base.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Random;

public class AddToCartPage extends BasePage {

    private WebDriverWait wait;
    private Random random = new Random();
    private int firstSelectedIndex = -1;

    public AddToCartPage(WebDriver driver) {
        super(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // All product blocks on homepage
    @FindBy(xpath = "//div[contains(@class,'product-layout')]")
    List<WebElement> productBlocks;

    private By productBlocksLocator =
            By.xpath("//div[contains(@class,'product-layout')]");

    private By cartTotalLocator = By.id("cart-total");

    // Navigate explicitly to homepage
    public void navigateToHomePage() {
        driver.get("https://tutorialsninja.com/demo/index.php?route=common/home");

        wait.until(ExpectedConditions.urlContains("common/home"));
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productBlocksLocator));
    }

    // Get current cart count
    public int getCurrentCartCount() {
        String cartText = driver.findElement(cartTotalLocator).getText();
        return Integer.parseInt(cartText.split(" ")[0]);
    }

    // Wait for cart to update after click
    public void waitForCartToUpdate(int expectedCount) {
        wait.until(driver -> {
            String cartText = driver.findElement(cartTotalLocator).getText();
            return cartText.contains(String.valueOf(expectedCount));
        });
    }

    // Add first random product
    public void addFirstRandomProductToCart() {

        int currentCount = getCurrentCartCount();

        if (productBlocks.size() == 0) {
            throw new RuntimeException("No products found on Home Page");
        }

        firstSelectedIndex = random.nextInt(productBlocks.size());

        WebElement selectedBlock = productBlocks.get(firstSelectedIndex);

        String productName =
                selectedBlock.findElement(By.tagName("h4")).getText();

        System.out.println("First Selected Product: " + productName);

        WebElement addToCartBtn =
                selectedBlock.findElement(By.xpath(".//button[contains(@onclick,'cart.add')]"));

        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn));
        addToCartBtn.click();

        waitForCartToUpdate(currentCount + 1);
    }

    // Add second random product (different from first)
    public void addSecondRandomProductToCart() {

        int currentCount = getCurrentCartCount();

        if (productBlocks.size() < 2) {
            throw new RuntimeException("Not enough products to select two different items");
        }

        int secondIndex;

        do {
            secondIndex = random.nextInt(productBlocks.size());
        } while (secondIndex == firstSelectedIndex);

        WebElement selectedBlock = productBlocks.get(secondIndex);

        String productName =
                selectedBlock.findElement(By.tagName("h4")).getText();

        System.out.println("Second Selected Product: " + productName);

        WebElement addToCartBtn =
                selectedBlock.findElement(By.xpath(".//button[contains(@onclick,'cart.add')]"));

        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn));
        addToCartBtn.click();

        waitForCartToUpdate(currentCount + 1);
    }
}