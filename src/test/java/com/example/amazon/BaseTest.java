package com.example.amazon;

import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import java.net.MalformedURLException;
import java.net.URL;

public class BaseTest {
    protected WebDriver driver;

    @Parameters({"browser"})
    @BeforeMethod
    public void setUp(String browser) throws MalformedURLException {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setPlatform(Platform.ANY);

        switch (browser.toLowerCase()) {
            case "chrome":
                caps.setBrowserName("chrome");
                break;
            case "firefox":
                caps.setBrowserName("firefox");
                break;
            case "edge":
                caps.setBrowserName("MicrosoftEdge");
                break;
            default:
                throw new IllegalArgumentException("Unknown browser: " + browser);
        }

        // Grid URL (hub)
        URL gridUrl = new URL(System.getProperty("grid.url", "http://localhost:4444/wd/hub"));
        driver = new RemoteWebDriver(gridUrl, caps);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

