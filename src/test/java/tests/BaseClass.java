package tests;

import java.lang.reflect.Method;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import com.aventstack.extentreports.*;

import pages.AddToCartPage;
import pages.LoginPage;
import pages.ProductPage;
import utils.ConfigReader;
import utils.ExtentManager;

public class BaseClass {

    protected WebDriver driver;
    protected LoginPage loginPage;
    protected AddToCartPage addToCartPage;
    protected ProductPage productPage;
    protected ExtentReports extent;
    protected ExtentTest test;

    @BeforeSuite
    public void beforeSuite() {
        try {
            ConfigReader.loadConfig();
        } catch (Exception e) {
            throw new RuntimeException("Configuration failed to load. Ensure config.properties exists in src/test/resources.", e);
        }
        extent = ExtentManager.getInstance();
    }


    @BeforeMethod
    public void setup(Method method) {
        if (extent == null) {
            extent = ExtentManager.getInstance(); // fallback to avoid null
        }
        test = extent.createTest(getClass().getSimpleName() + " : " + method.getName());
        
        String browser = ConfigReader.get("browser");

        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else {
            throw new RuntimeException("Unsupported browser: " + browser);
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        loginPage = new LoginPage(driver);
        addToCartPage = new AddToCartPage(driver);
        productPage = new ProductPage(driver);

        openURL();
    }


    public void openURL() {
        String url = ConfigReader.get("url");
        driver.get(url);
        test.info("Opened URL from config: " + url);
    }

    public void login() {
        String username = ConfigReader.get("username");
        String password = ConfigReader.get("password");

        loginPage.selectUsername(username);
        loginPage.selectPassword(password);
        loginPage.clickLogin();

        test.info("Logged in with valid credentials");
    }

    public void addItemsToCart() {
        List<String> items = List.of("iPhone 12", "Galaxy S20", "iPhone XS Max");
        addToCartPage.addMultipleItemsToCart(items);
        test.info("Added items to cart: " + items);
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            test.fail("Test Failed: " + result.getThrowable());
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.pass("Test Passed");
        } else if (result.getStatus() == ITestResult.SKIP) {
            test.skip("Test Skipped: " + result.getThrowable());
        }

        if (driver != null) {
            driver.quit();
        }
    }

    @AfterSuite
    public void afterSuite() {
        extent.flush();
    }
}
