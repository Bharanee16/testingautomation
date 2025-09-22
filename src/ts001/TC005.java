package ts001;

public class TC005 {

	
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class VerifyContactUsButton {
	    public static void main(String[] args) {
	        
	        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");

	        WebDriver driver = new ChromeDriver();

	        try {
	            
	            driver.get("file:///E:/DENTAL%20CARE/dentcare-1.0.0/index.html");
	            driver.manage().window().maximize();

	        
	            WebElement contactUsButton = driver.findElement(By.linkText("CONTACT US"));

	            
	            contactUsButton.click();

	   
	            String currentUrl = driver.getCurrentUrl();
	            String expectedUrl = "file:///E:/DENTAL%20CARE/dentcare-1.0.0/contact.html"; // Update if different

	            if (currentUrl.equals(expectedUrl)) {
	                System.out.println("PASS: User is redirected to the CONTACT US page.");
	            } else {
	                System.out.println("FAIL: User is NOT redirected correctly. Current URL: " + currentUrl);
	            }

	        } catch (Exception e) {
	            System.out.println("Test Failed: " + e.getMessage());
	        } finally {
	          
	            driver.quit();
	            
	            WebElement contactUsButton = driver.findElement(By.xpath("//a[contains(text(),'CONTACT')]"));

	        }
	    }
	}

}
