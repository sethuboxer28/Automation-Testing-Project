package TestScenario1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC006 {

	public static void main(String[] args) {
        WebDriver driver = null;

        try {
            // Step 1: Setup browser
        	System.setProperty("webdriver.chrome.driver", 
      	            "C:\\Users\\welcome\\eclipse-workspace\\seleniumautomation\\Driver\\chromedriver.exe");     
        	driver = new ChromeDriver();

            driver.get("https://yourwebsiteurl.com"); // Replace with actual site
            driver.manage().window().maximize();

            // Step 2: Locate buttons under product
            WebElement updateBtn = driver.findElement(By.id("updateButton"));  // Replace locator
            WebElement addToCartBtn = driver.findElement(By.id("addToCartButton")); // Replace locator
            WebElement deleteBtn = driver.findElement(By.id("deleteButton")); // Replace locator

            boolean testPass = true;

            // Step 3: Verify Update button
            if (updateBtn.isDisplayed()) {
                String color = updateBtn.getCssValue("color");
                System.out.println("Update Button Color: " + color);
                if (!color.contains("0, 0, 255")) { // RGB for blue
                    testPass = false;
                    System.out.println("❌ FAIL: Update button is not Blue.");
                }
            } else {
                testPass = false;
                System.out.println("❌ FAIL: Update button not visible.");
            }

            // Step 4: Verify Add to Cart button
            if (addToCartBtn.isDisplayed()) {
                String color = addToCartBtn.getCssValue("color");
                System.out.println("Add to Cart Button Color: " + color);
                if (!color.contains("0, 128, 0")) { // RGB for green
                    testPass = false;
                    System.out.println("❌ FAIL: Add to Cart button is not Green.");
                }
            } else {
                testPass = false;
                System.out.println("❌ FAIL: Add to Cart button not visible.");
            }

            // Step 5: Verify Delete button
            if (deleteBtn.isDisplayed()) {
                String color = deleteBtn.getCssValue("color");
                System.out.println("Delete Button Color: " + color);
                if (!color.contains("255, 0, 0")) { // RGB for red
                    testPass = false;
                    System.out.println("❌ FAIL: Delete button is not Red.");
                }
            } else {
                testPass = false;
                System.out.println("❌ FAIL: Delete button not visible.");
            }

            if (testPass) {
                System.out.println("✅ PASS: All buttons are visible with correct colors.");
            } else {
                System.out.println("❌ FAIL: One or more buttons have wrong color/visibility.");
            }

        } catch (Exception e) {
            System.out.println("⚠ Exception occurred: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (driver != null) {
                driver.quit();
            }
            System.out.println("Browser closed.");
        }
	}

}
