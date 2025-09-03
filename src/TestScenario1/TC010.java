package TestScenario1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC010 {

	public static void main(String[] args) {
        WebDriver driver = null;

        try {
            // Setup ChromeDriver
            System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
            driver = new ChromeDriver();

            // Open your application page
            driver.get("https://your-app-url.com");

            // Find all input fields in the form
            List<WebElement> inputFields = driver.findElements(By.tagName("input"));

            if (inputFields.isEmpty()) {
                System.out.println("Fail ❌ : No input fields found on the page.");
            } else {
                boolean allHavePlaceholder = true;

                for (WebElement input : inputFields) {
                    String placeholder = input.getAttribute("placeholder");

                    if (placeholder == null || placeholder.trim().isEmpty()) {
                        allHavePlaceholder = false;
                        System.out.println("Fail ❌ : Input field missing placeholder -> " + input.getAttribute("name"));
                    } else {
                        System.out.println("✅ Input field has placeholder: " + placeholder);
                    }
                }

                if (allHavePlaceholder) {
                    System.out.println("Pass ✅ : All input fields have proper placeholders.");
                } else {
                    System.out.println("Fail ❌ : Some input fields are missing placeholders.");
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

