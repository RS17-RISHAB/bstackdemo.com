package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class WebDriverFactory {
	
	static WebDriver driver ;
	
public WebDriverFactory(WebDriver driver ) {
		
		this.driver = driver ;
		PageFactory.initElements(driver, this);
		
		
	}

}
