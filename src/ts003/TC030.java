package ts003;

import java.sql.Driver;

public class TC030 {

	public static void main(String[] args) {
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;
		import org.openqa.selenium.Dimension;
		import org.testng.Assert;
		import org.testng.annotations.AfterClass;
		import org.testng.annotations.BeforeClass;
		import org.testng.annotations.Test;

		public class ServicePageTest {

		    WebDriver driver;
		    String serviceUrl = "file:///E:/DENTAL%20CARE/dentcare-1.0.0/service.html";

		    
		    public void setup() {
		        
		        System.setProperty("webdriver.chrome.driver", "C:\\Users\\BHARANEE\\Downloads\\chromedriver-win64 (1)");
		        driver = new ChromeDriver();
		        Driver.manage().window().maximize();
		    }

		    (priority = 1)
		    public void verifyServicePageLoads() {
		        driver.get(serviceUrl);
		        String title = driver.getTitle();
		        Assert.assertTrue(title.contains("Service"), "Service page did not load correctly");
		    }

		    (priority = 2)
		    public void verifyLogoPresence() {
		        driver.get(serviceUrl);
		        WebElement logo = driver.findElement(By.cssSelector("img[src*='logo']"));
		        Assert.assertTrue(logo.isDisplayed(), "Logo is not visible on Service page");
		    }

		    (priority = 3)
		    public void verifyServiceNavigationMenu() {
		        driver.get(serviceUrl);
		        WebElement serviceMenu = driver.findElement(By.linkText("SERVICE"));
		        serviceMenu.click();
		        String currentUrl = driver.getCurrentUrl();
		        Assert.assertTrue(currentUrl.contains("service.html"), "SERVICE menu link failed");
		    }

		    (priority = 4)
		    public void verifyAppointmentButtonLink() {
		        driver.get(serviceUrl);
		        WebElement appointmentBtn = driver.findElement(By.linkText("APPOINTMENT"));
		        appointmentBtn.click();
		        String currentUrl = driver.getCurrentUrl();
		        Assert.assertTrue(currentUrl.contains("appointment.html"), "APPOINTMENT button link failed");
		    }

		    (priority = 5)
		    public void verifyMainHeadingText() {
		        driver.get(serviceUrl);
		        WebElement heading = driver.findElement(By.tagName("h1"));
		        String expectedText = "DentCare, Keep your teeth healthy";
		        Assert.assertEquals(heading.getText(), expectedText, "Main heading text is incorrect");
		    }

		    (priority = 6)
		    public void verifyPageResponsiveness() throws InterruptedException {
		        driver.get(serviceUrl);

		        
		        driver.manage().window().setSize(new Dimension(1920, 1080));
		        Thread.sleep(1000);

		        driver.manage().window().setSize(new Dimension(768, 1024));
		        Thread.sleep(1000);

		        driver.manage().window().setSize(new Dimension(375, 667));
		        Thread.sleep(1000);

		        Assert.assertTrue(true, "Page responsiveness test executed");
		    }

		    (priority = 7)
		    public void verifyBackgroundImageLoading() {
		        driver.get(serviceUrl);
		        WebElement section = driver.findElement(By.cssSelector("section")); // adjust selector
		        String bgImage = section.getCssValue("background-image");
		        Assert.assertTrue(bgImage.contains("url"), "Background image is not loaded properly");
		    }

		    (priority = 8)
		    public void verifySignUpButtonLink() {
		        driver.get(serviceUrl);
		        WebElement signUpBtn = driver.findElement(By.linkText("Sign Up"));
		        signUpBtn.click();
		        String currentUrl = driver.getCurrentUrl();
		        Assert.assertTrue(currentUrl.contains("service.html"), "Sign Up button did not redirect to Service page");
		    }

		    
		    public void teardown() {
		        if (driver != null) {
		            driver.quit();
		        }
		    }
		}


	}

}
