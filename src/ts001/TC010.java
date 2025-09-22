package ts001;

public class TC010 {

	
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class VerifyCarousel {
	    public static void main(String[] args) {
	        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");

	        WebDriver driver = new ChromeDriver();

	        try {
	            driver.get("file:///E:/DENTAL%20CARE/dentcare-1.0.0/index.html");
	            driver.manage().window().maximize();

	            WebElement rightArrow = driver.findElement(By.cssSelector(".carousel-control-next"));
	            WebElement leftArrow = driver.findElement(By.cssSelector(".carousel-control-prev"));

	            WebElement firstSlide = driver.findElement(By.cssSelector(".carousel-item.active"));
	            String firstSlideContent = firstSlide.getText();

	        
	            rightArrow.click();
	            Thread.sleep(2000); 

	            WebElement secondSlide = driver.findElement(By.cssSelector(".carousel-item.active"));
	            String secondSlideContent = secondSlide.getText();

	            if (!firstSlideContent.equals(secondSlideContent)) {
	                System.out.println("PASS: Carousel moved to next slide.");
	            } else {
	                System.out.println("FAIL: Carousel did not move to next slide.");
	            }

	            leftArrow.click();
	            Thread.sleep(2000); 

	            WebElement backToFirstSlide = driver.findElement(By.cssSelector(".carousel-item.active"));
	            String backToFirstSlideContent = backToFirstSlide.getText();

	            if (backToFirstSlideContent.equals(firstSlideContent)) {
	                System.out.println("PASS: Carousel moved back to previous slide.");
	            } else {
	                System.out.println("FAIL: Carousel did not move back correctly.");
	            }

	        } catch (Exception e) {
	            System.out.println("Test Failed: " + e.getMessage());
	        } finally {
	            driver.quit();
	        }
	    }
	}

}
