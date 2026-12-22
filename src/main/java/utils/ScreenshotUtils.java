
package utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtils {

    public static String captureScreenshot(
            WebDriver driver, String testName) throws IOException {

        // Create screenshot folder
        Path folderPath = Paths.get("target", "screenshots");

        Files.createDirectories(folderPath);

        // Generate unique screenshot name
        String timestamp = LocalDateTime.now().format(
            DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS")
        );

        String safeTestName = testName.replaceAll(
            "[^a-zA-Z0-9_-]", "_"
        );

        String fileName = safeTestName + "_" + timestamp + ".png";

        // Capture screenshot
        File source = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

        // Destination path
        Path destination = folderPath.resolve(fileName);

        Files.copy(
            source.toPath(),
            destination,
            StandardCopyOption.REPLACE_EXISTING
        );

        return destination.toAbsolutePath().toString();
    }
}
