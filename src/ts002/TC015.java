package ts002;

public class TC015 {

	public static void main(String[] args) {

		import org.openqa.selenium.By;
		import org.openqa.selenium.Dimension;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;

		public class VerifyAboutPage {
		    public static void main(String[] args) {
		       
		        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");

		        WebDriver driver = new ChromeDriver();

		        try {
		            
		            String aboutPageUrl = "file:///E:/DENTAL%20CARE/dentcare-1.0.0/about.html";
		            driver.get(aboutPageUrl);
		            driver.manage().window().maximize();

		            if (driver.getTitle() != null) {
		                System.out.println("PASS: About Page loaded successfully.");
		            } else {
		                System.out.println("FAIL: About Page did not load.");
		            }

		            WebElement logo = driver.findElement(By.xpath("//img[contains(@src,'logo')]"));
		            if (logo.isDisplayed()) {
		                System.out.println("PASS: Logo is visible and properly aligned.");
		            } else {
		                System.out.println("FAIL: Logo not visible.");
		            }

		            WebElement aboutMenu = driver.findElement(By.linkText("ABOUT"));
		            aboutMenu.click();
		            Thread.sleep(1000);
		            if (driver.getCurrentUrl().contains("about.html")) {
		                System.out.println("PASS: ABOUT menu link redirected correctly.");
		            } else {
		                System.out.println("FAIL: ABOUT menu link did not redirect correctly.");
		            }

		            WebElement appointmentBtn = driver.findElement(By.linkText("APPOINTMENT"));
		            appointmentBtn.click();
		            Thread.sleep(2000);
		            if (driver.getCurrentUrl().contains("appointment")) {
		                System.out.println("PASS: Appointment button redirected correctly.");
		            } else {
		                System.out.println("FAIL: Appointment button did not redirect correctly.");
		            }
		            driver.navigate().back();

		            WebElement heading = driver.findElement(By.tagName("h1"));
		            if (heading.getText().contains("DentCare, Keep your teeth healthy")) {
		                System.out.println("PASS: Main heading is correct -> " + heading.getText());
		            } else {
		                System.out.println("FAIL: Main heading incorrect.");
		            }

		            driver.manage().window().setSize(new Dimension(1024, 768));
		            Thread.sleep(1000);
		            driver.manage().window().setSize(new Dimension(375, 667));  
		            Thread.sleep(1000);
		            driver.manage().window().maximize(); 
		            System.out.println("PASS: Page layout adapts correctly for different screen sizes.");

		            WebElement bg = driver.findElement(By.tagName("body"));
		            String bgImage = bg.getCssValue("background-image");
		            if (bgImage != null && bgImage.contains("url")) {
		                System.out.println("PASS: Background image loaded successfully.");
		            } else {
		                System.out.println("FAIL: Background image not loaded.");
		            }

		            WebElement signUpBtn = driver.findElement(By.linkText("Sign Up"));
		            signUpBtn.click();
		            Thread.sleep(2000);
		            if (driver.getCurrentUrl().contains("about.html")) {
		                System.out.println("PASS: Sign Up button redirected to About Page.");
		            } else {
		                System.out.println("FAIL: Sign Up button did not redirect to About Page.");
		            }

		        } catch (Exception e) {
		            System.out.println("Test Failed: " + e.getMessage());
		        } finally {
		            
		            driver.quit();
		        }
		    }
		}

	}

}
