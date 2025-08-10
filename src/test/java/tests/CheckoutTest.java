package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.CheckoutPage;
import utils.ConfigReader;

public class CheckoutTest extends BaseClass {

    CheckoutPage chk;

    @Test
    public void TC_007_PlaceOrderWithValidDetails() {
    	test = extent.createTest("TC_007_PlaceOrderWithValidDetails");
        openURL();
        test.info("Opened application URL");
        login(); 
        test.info("Logged in successfully");
        addItemsToCart();
        test.info("Added items to cart");
        int itemsBeforeCheckout = addToCartPage.getCartItemCount();
        test.info("Items in cart before checkout: " + itemsBeforeCheckout);
        chk = new CheckoutPage(driver);
        chk.clickchkBtn();
        test.info("Clicked Checkout button");
        chk.firstname(ConfigReader.get("firstname"));
        chk.lastname(ConfigReader.get("lastname"));
        chk.address(ConfigReader.get("address"));
        chk.state(ConfigReader.get("state"));
        chk.pincode(ConfigReader.get("pincode"));
        test.info("Entered user details for checkout");
        chk.submitbtn();
        test.info("Submitted checkout form");
        int itemsAfterCheckout = chk.AfterchkoutItem();
        test.info("Items after checkout: " + itemsAfterCheckout);
        Assert.assertEquals(itemsAfterCheckout, itemsBeforeCheckout, "The Items Before and After Checkout Do Not Match");
        String orderconfirm_msg =chk.order_successfull();
        Assert.assertEquals(orderconfirm_msg, "Your Order has been successfully placed.");
        test.pass("Items before and after checkout match. Order placed successfully.");
        
    }

    @Test
    public void TC_008_CheckoutFlowWithoutAddingItems_NegativeTest() throws InterruptedException {
    	 test = extent.createTest("TC_008_CheckoutFlowWithoutAddingItems_NegativeTest");
        openURL();
        test.info("Opened application URL");
        
        
        login(); 
        test.info("Logged in successfully");
        int itemsBeforeCheckout = addToCartPage.getCartItemCount();
        test.info("Items in cart before checkout: " + itemsBeforeCheckout);
        System.out.println(itemsBeforeCheckout);
        chk = new CheckoutPage(driver);
        chk.GoToCart();
        test.info("Navigated to cart");
        chk.ctnBtn();
        test.info("Clicked Continue button without adding items");
        Assert.assertEquals(itemsBeforeCheckout, 0, "Expected cart to be empty but it wasn't");
        test.pass("Cart was empty. Negative test case passed.");
    }
}
