package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import base.BasePage;

public class CartPage extends BasePage {

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public String getProductName(String productName) {

        By cartProduct = By.xpath(
            "//div[@class='cart_item']"
            + "//div[@class='inventory_item_name' "
            + "and normalize-space()='" + productName + "']"
        );

        return getText(cartProduct);
    }
}