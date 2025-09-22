package ts001;

public class TC003 {

	
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class VerifyHomeMenuNavigation {
	    public static void main(String[] args) {
	       
	        System.setProperty("webdriver.chrome.driver", "C:\\Users\\BHARANEE\\Downloads\\chromedriver-win64 (1)");

	        WebDriver driver = new ChromeDriver();

	        try {
	         
	            driver.get("file:///E:/DENTAL%20CARE/dentcare-1.0.0/index.html");
	            driver.manage().window().maximize();

	            
	            WebElement homeLink = driver.findElement(By.linkText("HOME"));
	            
	      
	            homeLink.click();

	          
	            String currentUrl = driver.getCurrentUrl();
	            String expectedUrl = "file:///E:/DENTAL%20CARE/dentcare-1.0.0/index.html"; // Expected HOME page URL

	            if (currentUrl.equals(expectedUrl)) {
	                System.out.println("PASS: User is redirected to HOME page.");
	            } else {
	                System.out.println("FAIL: User is NOT redirected to HOME page. Current URL: " + currentUrl);
	            }

	        } catch (Exception e) {
	            System.out.println("Test Failed: " + e.getMessage());
	        } finally {
	      
	            driver.quit();
	        }
	    }
	}

}
