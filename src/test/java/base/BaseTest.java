package base;

// Import WebDriver interface
import org.openqa.selenium.WebDriver;

// Import ChromeDriver to launch Google Chrome
import org.openqa.selenium.chrome.ChromeDriver;

// Import ChromeOptions to configure Chrome browser settings
import org.openqa.selenium.chrome.ChromeOptions;

// Import TestNG annotations
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class BaseTest {

    // Declare WebDriver variable.
    // protected means child classes like LoginTest
    // and AddToCartTest can access this variable.
    protected WebDriver driver;


    // @BeforeMethod executes before every @Test method.
    // It is used to initialize the browser before test execution.
    @BeforeMethod
    public void setUp() {

        // Create ChromeOptions object to customize Chrome settings.
        ChromeOptions options = new ChromeOptions();

        // Configure Chrome preferences to disable password manager
        // notifications during automation execution.
        options.setExperimentalOption("prefs",
            java.util.Map.of(

                // Disable Chrome credential-saving service.
                "credentials_enable_service", false,

                // Disable Chrome password manager.
                "profile.password_manager_enabled", false,

                // Disable password leak detection notifications.
                "profile.password_manager_leak_detection", false
            )
        );

        // Launch Chrome browser with the configured options.
        driver = new ChromeDriver(options);

        // Maximize the browser window.
        driver.manage().window().maximize();

        // Navigate to the SauceDemo application.
        driver.get("https://www.saucedemo.com/");
    }


    // Getter method to provide WebDriver access to other classes,
    // such as TestListener.
    public WebDriver getDriver() {

        // Return the current browser driver instance.
        return driver;
    }


    // @AfterMethod executes after every @Test method.
    // It is used to close the browser after test execution.
    @AfterMethod
    public void tearDown() {

        // Check whether the driver was initialized.
        if (driver != null) {

            // Close the browser and end the WebDriver session.
            driver.quit();
        }
    }
}