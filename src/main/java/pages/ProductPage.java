package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import base.BasePage;

public class ProductPage extends BasePage {

    // Locator for the shopping cart icon
    private By shoppingCart =
            By.className("shopping_cart_link");

    // Constructor: Pass WebDriver to parent BasePage
    public ProductPage(WebDriver driver) {
        super(driver);
    }

    // Method to add a selected product to the cart
    public void addProductToCart(String productName) {

        // Convert product name into lowercase and replace
        // spaces with hyphens to match SauceDemo button IDs
        String productId = productName
                .toLowerCase()
                .replace(" ", "-");

        // Create dynamic locator using the product ID
        By addToCartButton =
                By.id("add-to-cart-" + productId);

        // Click the Add to Cart button using BasePage method
        click(addToCartButton);
    }

    // Method to open the shopping cart page
    public void openCart() {

        // Click the shopping cart icon
        click(shoppingCart);
    }
}
