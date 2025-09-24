package com.mycompany.opencart.listeners;

import com.mycompany.opencart.base.BaseTest;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("!!! Test Failed: " + result.getName() + " !!!");
        // Get the driver instance from the test class
        Object testInstance = result.getInstance();
        WebDriver driver = ((BaseTest) testInstance).driver;

        // Take screenshot
        if (driver instanceof TakesScreenshot) {
            File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            // Create a unique filename
            String fileName = result.getName() + "_" + ZonedDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")) + ".png";

            // Define the directory to save screenshots
            Path destination = Paths.get("screenshots", fileName);

            try {
                // Ensure the directory exists
                Files.createDirectories(destination.getParent());
                // Copy the screenshot file to the new location
                Files.copy(screenshotFile.toPath(), destination);
                System.out.println("Screenshot saved at: " + destination);
            } catch (IOException e) {
                System.err.println("Failed to save screenshot: " + e.getMessage());
            }
        }
    }
}