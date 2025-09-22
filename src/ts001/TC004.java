package ts001;

public class TC004 {

	
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class VerifyAppointmentButton {
	    public static void main(String[] args) {
	        // Set ChromeDriver path if not in PATH
	        System.setProperty("webdriver.chrome.driver", "C:\\Users\\BHARANEE\\Downloads\\chromedriver-win64 (1)");

	        WebDriver driver = new ChromeDriver();

	        try {
	            // Step 1 & 2: Open browser and go to the given URL
	            driver.get("file:///E:/DENTAL%20CARE/dentcare-1.0.0/index.html");
	            driver.manage().window().maximize();

	            // Step 3: Locate APPOINTMENT button (adjust locator based on your HTML)
	            WebElement appointmentButton = driver.findElement(By.linkText("APPOINTMENT"));

	            // Click the APPOINTMENT button
	            appointmentButton.click();

	            // Step 4: Verify redirection
	            String currentUrl = driver.getCurrentUrl();
	            String expectedUrl = "file:///E:/DENTAL%20CARE/dentcare-1.0.0/appointment.html"; // Update if different

	            if (currentUrl.equals(expectedUrl)) {
	                System.out.println("PASS: User is redirected to the APPOINTMENT page.");
	            } else {
	                System.out.println("FAIL: User is NOT redirected correctly. Current URL: " + currentUrl);
	            }

	        } catch (Exception e) {
	            System.out.println("Test Failed: " + e.getMessage());
	        } finally {
	            // Close browser
	            driver.quit();
	            
	            By.linkText("APPOINTMENT")
	            WebElement appointmentButton = driver.findElement(By.xpath("//button[text()='APPOINTMENT']"));

	        }
	    }
	}

}
