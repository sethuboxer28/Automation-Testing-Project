package TestScenario1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC004 {
	

	    public static void main(String[] args) {
	        WebDriver driver = null;

	        try {
	            // Step 1: Setup browser
	        	 System.setProperty("webdriver.chrome.driver", 
	      	            "C:\\Users\\welcome\\eclipse-workspace\\seleniumautomation\\Driver\\chromedriver.exe");
	            driver = new ChromeDriver();

	            driver.get("https://yourwebsiteurl.com"); // Replace with actual site
	            driver.manage().window().maximize();

	            // Step 2: Locate all text elements (example: paragraphs, headers)
	            List<WebElement> textElements = driver.findElements(By.xpath("//*[self::p or self::h1 or self::h2 or self::h3 or self::span]"));

	            if (textElements.isEmpty()) {
	                System.out.println("No text elements found ❌ Test FAILED");
	                return;
	            }

	            // Get first element's font properties as reference
	            String refFontFamily = textElements.get(0).getCssValue("font-family");
	            String refFontSize = textElements.get(0).getCssValue("font-size");
	            String refFontColor = textElements.get(0).getCssValue("color");

	            boolean isConsistent = true;

	            // Step 3: Compare with other elements
	            for (int i = 1; i < textElements.size(); i++) {
	                WebElement element = textElements.get(i);

	                String fontFamily = element.getCssValue("font-family");
	                String fontSize = element.getCssValue("font-size");
	                String fontColor = element.getCssValue("color");

	                if (!fontFamily.equals(refFontFamily) || 
	                    !fontSize.equals(refFontSize) || 
	                    !fontColor.equals(refFontColor)) {

	                    isConsistent = false;
	                    System.out.println("❌ Font mismatch found at element index " + i +
	                                       " | Family: " + fontFamily +
	                                       ", Size: " + fontSize +
	                                       ", Color: " + fontColor);
	                }
	            }

	            if (isConsistent) {
	                System.out.println("✅ Test PASS: All fonts are consistent (family, size, color).");
	            } else {
	                System.out.println("❌ Test FAIL: Inconsistent font styles detected.");
	            }

	        } catch (Exception e) {
	            System.out.println("Exception occurred: " + e.getMessage());
	            e.printStackTrace();
	        } finally {
	            if (driver != null) {
	                driver.quit();
	            }
	            System.out.println("Browser closed.");
	        }
	
	    }
	}
