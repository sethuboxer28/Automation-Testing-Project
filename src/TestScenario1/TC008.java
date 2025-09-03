package TestScenario1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC008 {

	public static void main(String[] args) {
        WebDriver driver = null;

        try {
            // Step 1: Setup browser
        	System.setProperty("webdriver.chrome.driver", 
      	            "C:\\Users\\welcome\\eclipse-workspace\\seleniumautomation\\Driver\\chromedriver.exe");  
            driver = new ChromeDriver();

            driver.get("https://yourwebsiteurl.com"); // Replace with actual site
            driver.manage().window().maximize();

            // Step 2: Find all product images
            List<WebElement> images = driver.findElements(By.tagName("img"));

            if (images.isEmpty()) {
                System.out.println("❌ No product images found on the page.");
                return;
            }

            // Step 3: Check uniform size and ratio
            int firstWidth = images.get(0).getSize().getWidth();
            int firstHeight = images.get(0).getSize().getHeight();
            double firstRatio = (double) firstWidth / firstHeight;

            boolean pass = true;

            for (WebElement img : images) {
                int width = img.getSize().getWidth();
                int height = img.getSize().getHeight();
                double ratio = (double) width / height;

                if (width != firstWidth || height != firstHeight) {
                    System.out.println("❌ Image size mismatch: " + width + "x" + height);
                    pass = false;
                }

                if (Math.abs(ratio - firstRatio) > 0.01) { // Allowing small tolerance
                    System.out.println("❌ Image aspect ratio distorted: " + ratio);
                    pass = false;
                }
            }

            // Step 4: Print Result
            if (pass) {
                System.out.println("✅ PASS: All product images are uniform in size and not distorted.");
            } else {
                System.out.println("❌ FAIL: Some images are not uniform in size/ratio.");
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


