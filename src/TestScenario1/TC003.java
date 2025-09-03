package TestScenario1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC003 {

	public static void main(String[] args) {
        WebDriver driver = null;

        try {
            // Step 1: Setup browser
        	 System.setProperty("webdriver.chrome.driver", 
     	            "C:\\Users\\welcome\\eclipse-workspace\\seleniumautomation\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();

            driver.get("https://yourwebsiteurl.com"); // Replace with actual site
            driver.manage().window().maximize();

            // Step 2: Locate product cards
            List<WebElement> cards = driver.findElements(By.cssSelector(".product-card")); 
            // Update locator as per your site (id/className/xpath)

            if (cards.size() < 2) {
                System.out.println("Not enough product cards to check spacing ❌");
                return;
            }

            boolean equalSpacing = true;
            int expectedGap = -1;

            // Loop to check horizontal spacing between cards
            for (int i = 0; i < cards.size() - 1; i++) {
                Point card1 = cards.get(i).getLocation();
                Point card2 = cards.get(i + 1).getLocation();

                int gap = card2.getX() - (card1.getX() + cards.get(i).getSize().getWidth());

                if (expectedGap == -1) {
                    expectedGap = gap; // first gap as reference
                } else if (gap != expectedGap) {
                    equalSpacing = false;
                    System.out.println("Spacing mismatch found between card " + (i + 1) + " and card " + (i + 2));
                }
            }

            if (equalSpacing) {
                System.out.println("✅ Test PASS: Product cards are equally spaced.");
            } else {
                System.out.println("❌ Test FAIL: Product cards spacing is inconsistent.");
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
