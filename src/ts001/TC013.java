package ts001;

public class TC013 {

	
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class VerifyBackgroundImage {
	    public static void main(String[] args) {

	        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");

	        WebDriver driver = new ChromeDriver();

	        try {
	           
	            driver.get("file:///E:/DENTAL%20CARE/dentcare-1.0.0/index.html");
	            driver.manage().window().maximize();

	            WebElement bgElement = driver.findElement(By.cssSelector("body"));

	           
	            String bgImage = bgElement.getCssValue("background-image");

	           
	            if (bgImage != null && !bgImage.equals("none") && bgElement.isDisplayed()) {
	                System.out.println("PASS: Background image is loaded -> " + bgImage);
	            } else {
	                System.out.println("FAIL: Background image is NOT loaded properly.");
	            }

	        } catch (Exception e) {
	            System.out.println("Test Failed: " + e.getMessage());
	        } finally {
	          
	            driver.quit();
	        }
	    }
	}

}
