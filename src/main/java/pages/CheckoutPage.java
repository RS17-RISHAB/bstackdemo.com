package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import utils.WaitUtils;
import utils.WebDriverFactory;

public class CheckoutPage extends WebDriverFactory{

	public CheckoutPage(WebDriver driver) {
		super(driver);
		
	}
	

@FindBy(css=".bag.bag--float-cart-closed")
WebElement cartBtn ;
	


@FindBy(css=".buy-btn")
WebElement ctnbtn ;


@FindBy(xpath="//div[@class='buy-btn']")
WebElement chkoutbtn ;


@FindBy(xpath="//input[@id='firstNameInput']")
WebElement first_name ;


@FindBy(xpath="//input[@id='lastNameInput']")
WebElement last_name ;


@FindBy(xpath="//input[@id='addressLine1Input']")
WebElement address ;



@FindBy(xpath="//input[@id='provinceInput']")
WebElement state ;



@FindBy(xpath="//input[@id='postCodeInput']")
WebElement pscode ;


@FindBy(xpath="//button[@id='checkout-shipping-continue']")
WebElement submit ;



@FindBy(css=".cart-section-heading.optimizedCheckout-contentPrimary")
WebElement chkcout ;


@FindBy(css="#confirmation-message")
WebElement order_success ;


public void GoToCart() {
	 WaitUtils.waitForVisibility(cartBtn);
	cartBtn.click(); 
	
}

public void ctnBtn() {
	 ctnbtn.click(); 
	
}



public void clickchkBtn() {
	 WaitUtils.waitForVisibility(chkoutbtn);
	chkoutbtn.click(); 
	
}


public void firstname(String name) {
	 WaitUtils.waitForVisibility(first_name);
	first_name .sendKeys(name);
	
}

public void lastname(String lstname) {
	 WaitUtils.waitForVisibility(last_name);
	last_name.sendKeys(lstname);
	 
	
}

public void address(String add) {
	 WaitUtils.waitForVisibility(address);
	address.sendKeys(add); 
	
}
public void state(String stt) {
	WaitUtils.waitForVisibility(state);
	state.sendKeys(stt);
	
}
public void pincode(String code) {
	WaitUtils.waitForVisibility(pscode);
	pscode.sendKeys(code);
	
}


public void submitbtn() {
	
	submit.click(); 
	
}


public int AfterchkoutItem() {
	
	  int itemseAfterCheckout = Integer.parseInt(chkcout.getText().split("")[0]);
	  return itemseAfterCheckout ;
	
}



public String order_successfull() {
	WaitUtils.waitForVisibility(order_success);
	return order_success.getText();
	
}






	
	

}
