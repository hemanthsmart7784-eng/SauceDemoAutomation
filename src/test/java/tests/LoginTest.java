
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utils.ExcelUtils;

public class LoginTest extends BaseTest {

    @Test(
        dataProvider = "loginData",
        dataProviderClass = ExcelUtils.class
    )

    public void loginTest(
            String testCaseId,
            String username,
            String password,
            String expectedResult) {

        LoginPage loginPage = new LoginPage(driver);

        // Perform login
        loginPage.login(username, password);

        // Validate result
        if (expectedResult.equalsIgnoreCase("Products page")) {

            Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory.html"),
                testCaseId + " - Products page not displayed"
            );

        } else {

            String actualMessage =
                loginPage.getErrorMessage();

            Assert.assertEquals(
                actualMessage,
                expectedResult,
                testCaseId + " - Error message mismatch"
            );
        }
    }
}
