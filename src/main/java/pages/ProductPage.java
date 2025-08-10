package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {

    WebDriver driver;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // --- Locators ---

    @FindBy(css = ".shelf-item")
    private List<WebElement> productCards;

    @FindBy(id = "sort")
    private WebElement sortDropdown;

    // --- Actions ---

    // Get all visible product names
    public List<String> getAllProductNames() {
        List<String> names = new ArrayList<>();
        for (WebElement card : productCards) {
            String name = card.findElement(By.cssSelector(".shelf-item__title")).getText().trim();
            names.add(name);
        }
        return names;
    }
}