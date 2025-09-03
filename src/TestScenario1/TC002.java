package TestScenario1;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC002 {

	public static void main(String[] args) {
        WebDriver driver = null;

        try {
            // Step 1: Browser setup
        	 System.setProperty("webdriver.chrome.driver", 
        	            "C:\\Users\\welcome\\eclipse-workspace\\seleniumautomation\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();

            // Launch site
            driver.get("https://yourwebsiteurl.com"); // Replace with actual site
            driver.manage().window().maximize();

            // Step 2: Locate Cart icon
            WebElement cartIcon = driver.findElement(By.xpath("//img[@alt='Cart']")); 
            // Update locator based on actual HTML (id, class, or alt text)

            // Step 3: Verify alignment and visibility
            if (cartIcon.isDisplayed() && cartIcon.isEnabled()) {
                // Check element position (top-right)
                Point location = cartIcon.getLocation();
                int x = location.getX();
                int y = location.getY();

                System.out.println("Cart icon is visible and clickable.");
                System.out.println("Cart icon location - X: " + x + ", Y: " + y);

                // Simple check: if x is large enough, assume right alignment
                if (x > 800) { 
                    System.out.println("Cart icon is aligned at top-right. ✅ Test PASS");
                } else {
                    System.out.println("Cart icon is NOT aligned properly. ❌ Test FAIL");
                }
            } else {
                System.out.println("Cart icon is not visible or clickable. ❌ Test FAIL");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Close browser
            if (driver != null) {
                driver.quit();
            }
            System.out.println("Browser closed.");
        }
    }

	}


