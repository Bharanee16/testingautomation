package ts001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifySignUpButton {
    public static void main(String[] args) {
        
        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        try {
            
            String homePageUrl = "file:///E:/DENTAL%20CARE/dentcare-1.0.0/index.html";
            driver.get(homePageUrl);
            driver.manage().window().maximize();

           
            WebElement signUpButton = driver.findElement(By.linkText("Sign Up"));
            signUpButton.click();

            Thread.sleep(2000);

            String currentUrl = driver.getCurrentUrl();
            if (currentUrl.equals(homePageUrl)) {
                System.out.println("PASS: Sign Up button redirected to Home Page.");
            } else {
                System.out.println("FAIL: Sign Up button did not redirect to Home Page. Current URL: " + currentUrl);
            }

            WebElement heading = driver.findElement(By.tagName("h1"));
            if (heading.getText().contains("DentCare")) {
                System.out.println("PASS: Home page heading is visible -> " + heading.getText());
            } else {
                System.out.println("FAIL: Home page heading not found.");
            }

        } catch (Exception e) {
            System.out.println("Test Failed: " + e.getMessage());
        } finally {
          
            driver.quit();
        }
    }
}
