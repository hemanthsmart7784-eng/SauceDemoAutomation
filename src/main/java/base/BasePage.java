
package base;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );
    }

    // Click element
    public void click(By locator) {

        wait.until(
            ExpectedConditions.elementToBeClickable(locator)
        ).click();
    }

    // Enter text
    public void enterText(By locator, String text) {

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(locator)
        ).sendKeys(text);
    }

    // Get element text
    public String getText(By locator) {

        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(locator)
        ).getText();
    }
}
