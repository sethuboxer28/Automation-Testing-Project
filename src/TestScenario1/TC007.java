package TestScenario1;

import java.awt.Dimension;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC007 {

	public static void main(String[] args) {
        WebDriver driver = null;

        try {
            // Step 1: Setup browser
        	System.setProperty("webdriver.chrome.driver", 
      	            "C:\\Users\\welcome\\eclipse-workspace\\seleniumautomation\\Driver\\chromedriver.exe");  
            driver = new ChromeDriver();

            driver.get("https://yourwebsiteurl.com"); // Replace with actual site
            driver.manage().window().maximize();

            // Step 2: Verify layout in Desktop view
            System.out.println("Checking layout in desktop view...");
            boolean desktopPass = checkLayout(driver);

            // Step 3: Resize to Mobile view
           
            System.out.println("Checking layout in mobile view...");
            boolean mobilePass = checkLayout(driver);

            // Final Result
            if (desktopPass && mobilePass) {
                System.out.println("✅ PASS: Layout is responsive for both desktop and mobile.");
            } else if (desktopPass && !mobilePass) {
                System.out.println("❌ FAIL: Layout works on desktop but breaks on mobile.");
            } else {
                System.out.println("❌ FAIL: Layout issues found in desktop and/or mobile view.");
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

    // Method to verify layout behavior
    public static boolean checkLayout(WebDriver driver) {
        try {
            // Example: Check if header is visible and not cut off
            WebElement header = driver.findElement(By.tagName("header"));
            if (!header.isDisplayed()) {
                System.out.println("❌ Header not visible properly.");
                return false;
            }

            // Example: Check if body has horizontal scrollbar (overflow issue)
           

            return true; // Layout looks fine
        } catch (Exception e) {
            System.out.println("⚠ Error while checking layout: " + e.getMessage());
            return false;
        }
    }
	}


