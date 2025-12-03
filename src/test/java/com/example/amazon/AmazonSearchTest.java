package com.example.amazon;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AmazonSearchTest extends BaseTest {

    @Test
    public void searchLaptopAndPrintResult() throws InterruptedException {
        driver.get("https://www.amazon.in/");
        // Accept cookies or dismiss overlays if any - adjust selectors if Amazon changes the page
        try {
            WebElement close = driver.findElement(By.id("nav-main"));
        } catch (Exception ignored) {}

        WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
        searchBox.sendKeys("laptop");
        searchBox.submit();

        // Wait briefly for results (use explicit waits in real projects)
        Thread.sleep(3000);

        String title = driver.getTitle();
        System.out.println("Page title after search: " + title);

        // Basic assertion to ensure results page loaded
        Assert.assertTrue(title.toLowerCase().contains("laptop") || driver.getPageSource().toLowerCase().contains("laptop"),
                "Search results page doesn't appear to contain 'laptop'");
    }
}

