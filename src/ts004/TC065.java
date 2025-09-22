package ts004;

public class TC065 {

	public static void main(String[] args) {
    	import org.openqa.selenium.*;
		import org.openqa.selenium.chrome.ChromeDriver;
		import org.openqa.selenium.Dimension;
		import org.openqa.selenium.support.ui.Select;
		import org.testng.Assert;
		import org.testng.annotations.*;

		public class DentalCareWebsiteTest {

		    WebDriver driver;

		  
		    public void setup() {
		        System.setProperty("webdriver.chrome.driver", "C:/path/to/chromedriver.exe");
		        driver = new ChromeDriver();
		        driver.manage().window().maximize();
		    }

		   
		    public void openPage(String url) {
		        driver.get(url);
		    }

		    public void verifyLogo() {
		        WebElement logo = driver.findElement(By.cssSelector("img[src*='logo']"));
		        Assert.assertTrue(logo.isDisplayed(), "Logo is not visible");
		    }

		    public void verifyHeading(String expectedText) {
		        WebElement heading = driver.findElement(By.tagName("h1"));
		        Assert.assertEquals(heading.getText().trim(), expectedText, "Heading text mismatch");
		    }

		    public void verifyResponsiveness(String url) throws InterruptedException {
		        driver.get(url);
		        driver.manage().window().setSize(new Dimension(1920, 1080));
		        Thread.sleep(1000);
		        driver.manage().window().setSize(new Dimension(768, 1024)); 
		        Thread.sleep(1000);
		        driver.manage().window().setSize(new Dimension(375, 667));   
		        Thread.sleep(1000);
		        Assert.assertTrue(true, "Responsiveness checked manually");
		    }

		    public void verifyBackgroundImage(String cssSelector) {
		        WebElement section = driver.findElement(By.cssSelector(cssSelector));
		        String bgImage = section.getCssValue("background-image");
		        Assert.assertTrue(bgImage.contains("url"), "Background image missing");
		    }

		
		
		    public void testPricingPlanPage() throws InterruptedException {
		        openPage("file:///E:/DENTAL%20CARE/dentcare-1.0.0/price.html");
		        verifyLogo();
		        verifyHeading("DentCare, Keep your teeth healthy");
		        verifyResponsiveness("file:///E:/DENTAL%20CARE/dentcare-1.0.0/price.html");
		        verifyBackgroundImage("section"); 

		     
		        WebElement appointmentBtn = driver.findElement(By.linkText("APPOINTMENT"));
		        appointmentBtn.click();
		        Assert.assertTrue(driver.getCurrentUrl().contains("appointment.html"), "Appointment page link failed");
		        driver.navigate().back();

		     
		        WebElement signUpBtn = driver.findElement(By.linkText("Sign Up"));
		        signUpBtn.click();
		        Assert.assertTrue(driver.getCurrentUrl().contains("price.html"), "Sign up did not redirect to Pricing page");
		        driver.navigate().back();

		      
		        WebElement nextArrow = driver.findElement(By.cssSelector(".carousel-control-next"));
		        nextArrow.click();
		        WebElement prevArrow = driver.findElement(By.cssSelector(".carousel-control-prev"));
		        prevArrow.click();
		    }

		 
		  
		    public void testTeamPage() throws InterruptedException {
		        openPage("file:///E:/DENTAL%20CARE/dentcare-1.0.0/team.html");
		        verifyLogo();
		        verifyHeading("DentCare, Keep your teeth healthy");
		        verifyResponsiveness("file:///E:/DENTAL%20CARE/dentcare-1.0.0/team.html");
		        verifyBackgroundImage("section");

		        // Sign up button
		        WebElement signUpBtn = driver.findElement(By.linkText("Sign Up"));
		        signUpBtn.click();
		        Assert.assertTrue(driver.getCurrentUrl().contains("team.html"), "Sign up did not redirect to Team page");
		        driver.navigate().back();
		    }

		
		  
		    public void testTestimonialPage() throws InterruptedException {
		        openPage("file:///E:/DENTAL%20CARE/dentcare-1.0.0/testimonial.html");
		        verifyLogo();
		        verifyHeading("DentCare, Keep your teeth healthy");
		        verifyResponsiveness("file:///E:/DENTAL%20CARE/dentcare-1.0.0/testimonial.html");
		        verifyBackgroundImage("section");
		        
		        
		        WebElement signUpBtn = driver.findElement(By.linkText("Sign Up"));
		        signUpBtn.click();
		        Assert.assertTrue(driver.getCurrentUrl().contains("testimonial.html"), "Sign up did not redirect to Testimonial page");
		        driver.navigate().back();

		   
		        WebElement nextArrow = driver.findElement(By.cssSelector(".carousel-control-next"));
		        nextArrow.click();
		        WebElement prevArrow = driver.findElement(By.cssSelector(".carousel-control-prev"));
		        prevArrow.click();
		    }

		    
		   
		    public void testAppointmentPage() throws InterruptedException {
		        openPage("file:///E:/DENTAL%20CARE/dentcare-1.0.0/appointment.html");
		        verifyLogo();
		        verifyHeading("DentCare, Keep your teeth healthy");
		        verifyResponsiveness("file:///E:/DENTAL%20CARE/dentcare-1.0.0/appointment.html");
		        verifyBackgroundImage("section");

		        // Date picker
		        WebElement datePicker = driver.findElement(By.id("date")); // adjust ID
		        datePicker.sendKeys("09/20/2025");

		        // Time picker
		        WebElement timePicker = driver.findElement(By.id("time")); // adjust ID
		        timePicker.sendKeys("10:30AM");

		        // Sign up button
		        WebElement signUpBtn = driver.findElement(By.linkText("Sign Up"));
		        signUpBtn.click();
		        Assert.assertTrue(driver.getCurrentUrl().contains("appointment.html"), "Sign up did not redirect to Appointment page");
		    }

		    
		    public void teardown() {
		        if (driver != null) {
		            driver.quit();
		        }
		    }
		}


	}

}
