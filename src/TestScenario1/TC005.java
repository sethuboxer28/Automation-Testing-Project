package TestScenario1;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC005 {

	    public static void main(String[] args) {
	        WebDriver driver = null;

	        try {
	            // Step 1: Setup browser
	        	System.setProperty("webdriver.chrome.driver", 
	      	            "C:\\Users\\welcome\\eclipse-workspace\\seleniumautomation\\Driver\\chromedriver.exe");	            driver = new ChromeDriver();

	            driver.get("https://yourwebsiteurl.com"); // Replace with actual site URL
	            driver.manage().window().maximize();

	            // Step 2: Scroll down to the form
	            JavascriptExecutor js = (JavascriptExecutor) driver;
	            js.executeScript("window.scrollBy(0,1000)"); // Adjust scroll height

	            // Locate Product List and Add Product Form
	            WebElement productList = driver.findElement(By.id("productList"));   // Replace with actual locator
	            WebElement addProductForm = driver.findElement(By.id("addProductForm")); // Replace with actual locator

	            // Step 3: Verify layout and visibility
	            if (addProductForm.isDisplayed()) {
	                System.out.println("Add Product form is visible ✅");

	                // Get positions
	                Point listLocation = productList.getLocation();
	                Point formLocation = addProductForm.getLocation();

	                if (formLocation.getY() > listLocation.getY()) {
	                    System.out.println("✅ Test PASS: 'Add Product' form is aligned below the product list.");
	                } else {
	                    System.out.println("❌ Test FAIL: 'Add Product' form is not aligned below the product list.");
	                }

	            } else {
	                System.out.println("❌ Test FAIL: 'Add Product' form is not visible.");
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


