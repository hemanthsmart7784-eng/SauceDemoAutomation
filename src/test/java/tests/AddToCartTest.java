package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductPage;
import pages.CartPage;
import utils.ExcelUtils;

public class AddToCartTest extends BaseTest {

    @Test(
        dataProvider = "productData",
        dataProviderClass = ExcelUtils.class
    )
    public void addProductToCartTest(
            String testCaseId,
            String username,
            String password,
            String productName) throws InterruptedException {

        // Step 1: Login
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(username, password);

        // Step 2: Verify successful login
        Assert.assertTrue(
            driver.getCurrentUrl().contains("inventory.html"),
            testCaseId + " - Login failed"
        );

        // Step 3: Add product to cart
        ProductPage productPage = new ProductPage(driver);

        productPage.addProductToCart(productName);

        // Step 4: Open cart page
        productPage.openCart();
        Thread.sleep(3000);
        // Step 5: Verify cart page
        Assert.assertTrue(
            driver.getCurrentUrl().contains("cart.html"),
            testCaseId + " - Cart page not opened"
        );

        // Step 6: Verify product in cart
        CartPage cartPage = new CartPage(driver);

        String actualProduct =
                cartPage.getProductName(productName);

        Assert.assertEquals(
            actualProduct,
            productName,
            testCaseId + " - Product not found in cart"
        );
    }
}