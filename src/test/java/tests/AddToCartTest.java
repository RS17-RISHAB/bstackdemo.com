package tests;

import java.util.Arrays;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.AddToCartPage;
import pages.LoginPage;

public class AddToCartTest extends BaseClass {

    LoginPage loginPage;
    AddToCartPage addToCartPage;

    @BeforeMethod
    public void setup() {
        openURL();
        login(); // Reusing LoginPage
        addToCartPage = new  AddToCartPage(driver);
    }

    @Test(priority = 1)
    public void TC_004_addSingleItemToCart() {
    	 test = extent.createTest("TC_004_addSingleItemToCart");
        // Add one item to cart
    	addToCartPage.addSpecificItemToCart("Galaxy S20");
    	test.info("Added Galaxy S20 to cart");
    	int count = addToCartPage.getCartItemCount();
    	test.info("Cart item count: " + count);
        Assert.assertEquals(count, 1, "Item count in cart should be 1");
        test.pass("Successfully verified single item added to cart");
    }
        
    
    @Test(priority = 2)
    public void TC_005_addMultipleItemsToCartAndVerifyCount() {
    	test = extent.createTest("TC_005_addMultipleItemsToCartAndVerifyCount");
        List<String> itemsToAdd = Arrays.asList("iPhone 12", "Galaxy S20" ,"iPhone XS Max"); // Replace with actual product names
        addToCartPage.addMultipleItemsToCart(itemsToAdd);
        test.info("Added multiple items: " + itemsToAdd);
        int cartCount = addToCartPage.getCartItemCount();
        test.info("Cart item count: " + cartCount);
        Assert.assertEquals(cartCount, itemsToAdd.size(), "Cart item count should match the number of added items");
        test.pass("Multiple item count verified successfully");
    }
    
    @Test(priority = 3)
    public void TC_006_removeItemFromCart() {
    	test = extent.createTest("TC_006_removeItemFromCart");
    	 List<String> itemsToAdd = Arrays.asList("iPhone 12", "Galaxy S20" ,"iPhone XS Max"); // Replace with actual product names
         addToCartPage.addMultipleItemsToCart(itemsToAdd);
         test.info("Added items to cart: " + itemsToAdd);
         List<String> removelist = Arrays.asList("iPhone 12", "Galaxy S20"); // Replace with actual product names
         int initialCount = addToCartPage.getCartItemCount();
         test.info("Initial cart count: " + initialCount);
         Assert.assertEquals(initialCount, 3, "Cart should have 2 items");
         System.out.println(initialCount);
         addToCartPage.removeItemsFromCart(removelist);
         test.info("Removed items from cart: " + removelist);
         int finalCount = addToCartPage.getCartItemCount();
         test.info("Final cart count: " + finalCount);
         Assert.assertEquals(finalCount, 1, "Cart should have 1 items");
         test.pass("Successfully removed items and validated final count");
         System.out.println(finalCount);
    }

    
}
