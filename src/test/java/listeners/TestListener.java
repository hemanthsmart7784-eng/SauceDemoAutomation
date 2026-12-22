
package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;

import base.BaseTest;
import utils.ScreenshotUtils;

import org.openqa.selenium.WebDriver;

import java.util.Arrays;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        // Get the current test class instance
        Object testInstance = result.getInstance();

        if (testInstance instanceof BaseTest) {

            BaseTest baseTest = (BaseTest) testInstance;

            WebDriver driver = baseTest.getDriver();

            if (driver != null) {

                try {

                    String testName = result.getName()
                            + "_" + Arrays.deepToString(
                                result.getParameters()
                            );

                    String screenshotPath =
                            ScreenshotUtils.captureScreenshot(
                                driver, testName
                            );

                    System.out.println(
                        "Screenshot saved: " + screenshotPath
                    );

                } catch (Exception e) {

                    System.err.println(
                        "Failed to capture screenshot: "
                        + e.getMessage()
                    );
                }
            }
        }
    }
}
