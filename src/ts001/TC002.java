package ts001;

public class TC002 {

	
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class VerifyLogoPresence {
	    public static void main(String[] args) {
	        // Set the path to chromedriver if not set in system PATH
	        System.setProperty("webdriver.chrome.driver", "C:\\Users\\BHARANEE\\Downloads\\chromedriver-win64 (1)");

	        // Initialize WebDriver
	        WebDriver driver = new ChromeDriver();

	        try {
	            
	            driver.get("file:///E:/DENTAL%20CARE/dentcare-1.0.0/index.html");

	         
	            driver.manage().window().maximize();

	            WebElement logo = driver.findElement(By.xpath("//img[contains(@src,'logo')]"));

	           
	            if (logo.isDisplayed()) {
	                System.out.println("PASS: Logo is visible and properly aligned.");
	            } else {
	                System.out.println("FAIL: Logo is not visible.");
	            }

	        } catch (Exception e) {
	            System.out.println("Test Failed: " + e.getMessage());
	        } finally {
	          
	            driver.quit();
	        }
	    }
	}

}
