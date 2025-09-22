package ts001;

public class TC011 {

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class VerifyMainHeading {
	    public static void main(String[] args) {
	        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");

	        WebDriver driver = new ChromeDriver();

	        try {
	            driver.get("file:///E:/DENTAL%20CARE/dentcare-1.0.0/index.html");
	            driver.manage().window().maximize();

	            WebElement mainHeading = driver.findElement(By.tagName("h1"));

	          
	            String headingText = mainHeading.getText();
	            String expectedText = "DentCare, Keep your teeth healthy";

	            if (mainHeading.isDisplayed() && headingText.equals(expectedText)) {
	                System.out.println("PASS: Main heading is visible and correctly formatted -> " + headingText);
	            } else {
	                System.out.println("FAIL: Main heading verification failed. Found -> " + headingText);
	            }

	        } catch (Exception e) {
	            System.out.println("Test Failed: " + e.getMessage());
	        } finally {
	            driver.quit();
	        }
	    }
	}

}
