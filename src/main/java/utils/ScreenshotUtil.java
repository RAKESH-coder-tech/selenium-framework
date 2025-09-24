package utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import constants.Constants;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtil {

    public static String captureScreenshot(WebDriver driver, String screenshotName) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);

            String timestamp = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern(Constants.SCREENSHOT_TIMESTAMP_FORMAT)
            );
            String fileName = screenshotName + "_" + timestamp + Constants.SCREENSHOT_FORMAT;
            String destination = Constants.SCREENSHOT_PATH + fileName;

            File destFile = new File(destination);
            FileUtils.copyFile(source, destFile);

            return destination;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}