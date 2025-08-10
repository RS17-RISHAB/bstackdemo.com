package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import utils.WaitUtils;
import utils.WebDriverFactory;

public class LoginPage  extends WebDriverFactory{

	public LoginPage(WebDriver driver) {
		super(driver);
		
	}
	
	
@FindBy(css = "#username .css-1hwfws3")
WebElement usernameDropdown;

 @FindBy(css = "#password .css-1hwfws3")
WebElement passwordDropdown;

@FindBy(id = "login-btn")
WebElement loginBtn;
 

@FindBy(xpath = "//h3[normalize-space()='Your account has been locked.']")
WebElement msg;
 
@FindBy(xpath = "//h3[normalize-space()='Invalid Username']")
WebElement Invalid;

    // Dynamic elements will be located at runtime
public void selectUsername(String username) {
    WaitUtils.waitForElementToBeClickable(usernameDropdown).click();
    WebElement userOption = WaitUtils.waitForElementToBeClickable(By.xpath("//div[@id='username']//div[text()='" + username + "']"));
    userOption.click();
}

public void selectPassword(String password) {
    WaitUtils.waitForElementToBeClickable(passwordDropdown).click();
    WebElement passOption = WaitUtils.waitForElementToBeClickable(By.xpath("//div[@id='password']//div[text()='" + password + "']"));
    passOption.click();
}

public void clickLogin() {
    WaitUtils.waitForElementToBeClickable(loginBtn).click();
}

public void logout() {
    try {
        // Step 1: Click on user icon
        WebElement userIcon = WaitUtils.waitForElementToBeClickable(By.className("username"));
        userIcon.click();

        // Step 2: Click on Logout button
        WebElement logoutBtn = WaitUtils.waitForElementToBeClickable(By.xpath("//a[text()='Logout']"));
        logoutBtn.click();

        // Optional: Wait for login page to reload (login button present)
        WaitUtils.waitForElementToBeClickable(By.id("login-btn"));

    } catch (Exception e) {
        System.out.println("Logout failed or elements not found: " + e.getMessage());
    }
    
}


public String lockedmsg() {
    return WaitUtils.waitForVisibility(msg).getText();
}


public String Invaliduser() {
    return WaitUtils.waitForVisibility(Invalid).getText();
}
}








	

