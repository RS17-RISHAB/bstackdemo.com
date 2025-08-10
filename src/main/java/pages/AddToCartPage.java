package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.WaitUtils;

public class AddToCartPage {

    WebDriver driver;

    public AddToCartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Locator for product names
    @FindBy(css = ".shelf-item__title")
    private List<WebElement> productTitles;

    // Locator for corresponding "Add to cart" buttons
    @FindBy(css = ".shelf-item__buy-btn")
    private List<WebElement> addToCartButtons;

    @FindBy(css = ".bag__quantity")
    private WebElement cartQuantity;
    
    @FindBy(css = ".shelf-item__del")
    private List<WebElement> removeFromCartButtons;
    
    @FindBy(css = ".shelf-item")  // All product containers
    private List<WebElement> productBlocks;

    /**
     * Adds a specific product to the cart by product name.
     * @param productName The exact name of the product to add (e.g. "iPhone 12").
     */
    public void addSpecificItemToCart(String productName) {
        WaitUtils.waitForListPresence(driver, By.cssSelector(".shelf-item__title"), 10);

        for (int i = 0; i < productTitles.size(); i++) {
            String titleText = productTitles.get(i).getText().trim();
            if (titleText.equalsIgnoreCase(productName)) {
                WaitUtils.waitForElementToBeClickable(addToCartButtons.get(i));
                addToCartButtons.get(i).click();
                return;
            }
        }

        throw new NoSuchElementException("Product not found: " + productName);
    }

    public int getCartItemCount() {
        WaitUtils.waitForVisibility(cartQuantity);
        return Integer.parseInt(cartQuantity.getText().trim());
    }
    
    public void addMultipleItemsToCart(List<String> productNames) {
        WaitUtils.waitForListPresence(driver, By.cssSelector(".shelf-item__title"), 10);

        for (String name : productNames) {
            boolean itemFound = false;

            for (int i = 0; i < productTitles.size(); i++) {
                String titleText = productTitles.get(i).getText().trim();

                if (titleText.equalsIgnoreCase(name)) {
                    WaitUtils.waitForElementToBeClickable(addToCartButtons.get(i));
                    addToCartButtons.get(i).click();
                    itemFound = true;
                    break;
                }
            }

            if (!itemFound) {
                throw new NoSuchElementException("Product not found: " + name);
            }
        }
    }

    
    public void removeItemsFromCart(List<String> productNames) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".float-cart__shelf-container")));

        for (String productName : productNames) {
            List<WebElement> cartItems = driver.findElements(By.cssSelector(".shelf-item__details .title"));
            List<WebElement> removeButtons = driver.findElements(By.cssSelector(".shelf-item__del"));

            for (int i = 0; i < cartItems.size(); i++) {
                String name = cartItems.get(i).getText().trim();

                if (name.equalsIgnoreCase(productName)) {
                    WebElement removeBtn = removeButtons.get(i);
                    wait.until(ExpectedConditions.elementToBeClickable(removeBtn));
                    removeBtn.click();

                    // Wait until item is removed (list size reduces)
                    wait.until(ExpectedConditions.numberOfElementsToBeLessThan(
                        By.cssSelector(".shelf-item__details .title"), cartItems.size()));

                    break; // Break inner loop, go to next productName
                }
            }
        }
    }


    }

    

