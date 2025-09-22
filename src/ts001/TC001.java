package ts001;

public class TC001 {
	
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.junit.After;
	import org.junit.Before;
	import org.junit.Test;

	import static org.junit.Assert.assertTrue;

	public class HomePageTest {
	    WebDriver driver;

	    
	    public static void main() {
	    	System.setProperty("webdriver.chrome.driver", "C:\\Users\\BHARANEE\\Downloads\\chromedriver-win64 (1)");
	        WebDriver driver = new ChromeDriver();
	        driver.get("https://www.facebook.com/");
	        driver.manage().window().maximize();

	   
	    public void verifyHomePageLoadsSuccessfully() {
	        // Step 1: Open Browser & Go to URL
	        String url = "https://yourhomepageurl.com"; // Replace with actual HOME PAGE URL
	        driver.get(url);

	        // Step 2: Verify Home Page Title is loaded (adjust expected title accordingly)
	        String pageTitle = driver.getTitle();
	        System.out.println("Page Title: " + pageTitle);

	        // Assertion - Page title should not be empty
	        assertTrue("Home Page did not load correctly", pageTitle != null && !pageTitle.isEmpty());
	    }

	  
	    public void tearDown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }
	}


	 
 }