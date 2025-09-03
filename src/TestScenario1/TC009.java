package TestScenario1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC009 {

	public static void main(String[] args) {
        WebDriver driver = null;

        try {
            // Setup ChromeDriver
            System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
            driver = new ChromeDriver();

            // Navigate to your application page
            driver.get("https://your-app-url.com");

            // Locate all product elements inside the grid
            List<WebElement> products = driver.findElements(By.cssSelector(".product-card"));

            if (products.isEmpty()) {
                System.out.println("Fail ❌ : No products found in the grid.");
            } else {
                // Assume all products are in a grid container
                WebElement firstRow = driver.findElement(By.cssSelector(".grid-row"));

                List<WebElement> rowProducts = firstRow.findElements(By.cssSelector(".product-card"));

                int count = rowProducts.size();
                System.out.println("Number of products in first row: " + count);

                // Validation: 3 or 4 per row
                if (count >= 3 && count <= 4) {
                    System.out.println("Pass ✅ : Grid displays " + count + " products per row.");
                } else {
                    System.out.println("Fail ❌ : Expected 3–4 products per row, but found " + count);
                }
            }
        } catch (Exception e) {
            System.out.println("Error occurred ❌ : " + e.getMessage());
        } finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }
    }
	}


