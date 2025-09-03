package TestScenario1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC001 {

	public static void main(String[] args) {
        WebDriver driver = null;

        try {
            // Browser setup
        	 System.setProperty("webdriver.chrome.driver", 
        	            "C:\\Users\\welcome\\eclipse-workspace\\seleniumautomation\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            
            // Step 1: Launch the site
            driver.get("https://yourwebsiteurl.com"); // Replace with actual URL
            driver.manage().window().maximize();
            
            // Step 2: Check top center of the page for title
            WebElement pageTitle = driver.findElement(By.xpath("//*[text()='Store API']"));
            
            // Step 3: Verify page title text
            if (pageTitle.isDisplayed()) {
                String actualTitle = pageTitle.getText();
                if (actualTitle.equalsIgnoreCase("Store API")) {
                    System.out.println("Test Case: PASS - Title 'Store API' is visible and correct.");
                } else {
                    System.out.println("Test Case: FAIL - Title mismatch. Found: " + actualTitle);
                }
            } else {
                System.out.println("Test Case: FAIL - Title 'Store API' not visible.");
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
