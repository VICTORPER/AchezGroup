package org.example;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyPageTitle {

    public static void main(String[] args) {

        // Create WebDriver instance
        WebDriver driver = new ChromeDriver();

        try {
            // Open a webpage
            driver.get("https://www.google.com");

            // Get the page title
            String actualTitle = driver.getTitle();
            String expectedTitle = "Google";

            // Verify the title
            if (actualTitle.equals(expectedTitle)) {
                System.out.println("Test passed: Page title is correct.");
            } else {
                System.out.println("Test failed: Expected '" + expectedTitle + "' but got '" + actualTitle + "'");
            }

        } finally {
            // Close the browser
            driver.quit();
        }
    }
}



