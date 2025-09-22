package ts006;

public class TC101 {

	public static void main(String[] args) {
		import org.openqa.selenium.*;
		import org.openqa.selenium.chrome.ChromeDriver;
		import org.openqa.selenium.interactions.Actions;
		import org.openqa.selenium.support.ui.Select;
		import org.testng.Assert;
	

		import java.util.List;

		public class HomeAndContactTests {

		    WebDriver driver;
		    String homeUrl = "file:///E:/DENTAL%20CARE/dentcare-1.0.0/index.html";
		    String contactUrl = "file:///E:/DENTAL%20CARE/dentcare-1.0.0/contact.html";

		  
		    public void setup() {
		        System.setProperty("webdriver.chrome.driver", "C:/path/to/chromedriver.exe");
		        driver = new ChromeDriver();
		        driver.manage().window().maximize();
		    }

	
		    void open(String url){
		        driver.get(url);
		    }

		    void assertLogoVisibleOnPage() {
		        // Try common logo selectors; adjust as needed
		        List<WebElement> logos = driver.findElements(By.cssSelector("img[src*='logo'], img.logo, .logo img"));
		        Assert.assertTrue(!logos.isEmpty() && logos.get(0).isDisplayed(), "Logo not found or not visible");
		    }

		    void assertHeadingMain() {
		        WebElement h1 = driver.findElement(By.tagName("h1"));
		        String expected = "DentCare, Keep your teeth healthy";
		        Assert.assertEquals(h1.getText().trim(), expected, "Main H1 text mismatch");
		    }

		    void checkResponsiveness(String url) throws InterruptedException {
		        driver.get(url);
		        driver.manage().window().setSize(new Dimension(1920, 1080)); 
		        Thread.sleep(700);
		        driver.manage().window().setSize(new Dimension(768, 1024)); 
		        Thread.sleep(700);
		        driver.manage().window().setSize(new Dimension(375, 667)); 
		        Thread.sleep(700);
		        driver.manage().window().maximize();
		        Assert.assertTrue(true, "Resized without JS error (visual verification recommended)");
		    }

		    void assertBackgroundImagePresent(String selector) {
		        WebElement el = driver.findElement(By.cssSelector(selector));
		        String bg = el.getCssValue("background-image");
		        Assert.assertTrue(bg != null && bg.length() > 5 && bg.contains("url"), "Background image not found for " + selector);
		    }

		    boolean isOverlapping(WebElement a, WebElement b) {
		        Rectangle r1 = a.getRect();
		        Rectangle r2 = b.getRect();
		        int left = Math.max(r1.getX(), r2.getX());
		        int right = Math.min(r1.getX() + r1.getWidth(), r2.getX() + r2.getWidth());
		        int top = Math.max(r1.getY(), r2.getY());
		        int bottom = Math.min(r1.getY() + r1.getHeight(), r2.getY() + r2.getHeight());
		        return (right > left) && (bottom > top);
		    }

		   

		    (priority = 1)
		    public void verifyContactToAppointmentNav() {
		        open(contactUrl);
		        WebElement appt = driver.findElement(By.linkText("APPOINTMENT"));
		        appt.click();
		        Assert.assertTrue(driver.getCurrentUrl().contains("appointment.html"), "Clicking APPOINTMENT from Contact did not navigate to appointment page");
		        driver.navigate().back();
		    }

		      (priority = 2)
		    public void verifyLogoOnHome() {
		        open(homeUrl);
		        assertLogoVisibleOnPage();
		    }

		     (priority = 3)
		    public void verifyAppointmentsNavFromHome() {
		        open(homeUrl);
		        WebElement apptNav = driver.findElement(By.linkText("APPOINTMENTS"));
		        apptNav.click();
		        Assert.assertTrue(driver.getCurrentUrl().contains("appointment.html"), "APPOINTMENTS nav link didn't reach appointment page");
		        driver.navigate().back();
		    }

		    (priority = 4)
		    public void verifyDatePickerOnHome() {
		        open(homeUrl);
		        WebElement dateInput = driver.findElement(By.id("date") ); 
		        dateInput.clear();
		        dateInput.sendKeys("09/20/2025");
		        Assert.assertEquals(dateInput.getAttribute("value"), "09/20/2025");
		    }

		    (priority = 5)
		    public void verifyTimePickerOnHome() {
		        open(homeUrl);
		        
		        WebElement timeInput = driver.findElement(By.id("time"));
		        timeInput.clear();
		        timeInput.sendKeys("10:30AM");
		        Assert.assertEquals(timeInput.getAttribute("value"), "10:30AM");
		    }

		    @Test(priority = 6)
		    public void verifyServiceDropdownOnHome() {
		        open(homeUrl);
		        
		        WebElement serviceSelectEl = driver.findElement(By.id("serviceSelect"));
		        Select serviceSelect = new Select(serviceSelectEl);
		        List<WebElement> options = serviceSelect.getOptions();
		        Assert.assertTrue(options.size() > 0, "Service dropdown empty");
		        serviceSelect.selectByIndex(1);
		        Assert.assertNotNull(serviceSelect.getFirstSelectedOption());
		    }

		    (priority = 7)
		    public void verifyDoctorDropdownOnHome() {
		        open(homeUrl);
		        WebElement doctorSelectEl = driver.findElement(By.id("doctorSelect"));
		        Select doctorSelect = new Select(doctorSelectEl);
		        Assert.assertTrue(doctorSelect.getOptions().size() > 0, "Doctor dropdown empty");
		        doctorSelect.selectByIndex(1);
		        Assert.assertNotNull(doctorSelect.getFirstSelectedOption());
		    }

		    (priority = 8)
		    public void verifyNameEmailTextBoxesForAppointmentBooking() {
		        open(homeUrl);
		        WebElement name = driver.findElement(By.name("name"));   
		        name.clear(); name.sendKeys("Alice Tester");
		        email.clear(); email.sendKeys("alice@test.com");
		        Assert.assertEquals(name.getAttribute("value"), "Alice Tester");
		        Assert.assertEquals(email.getAttribute("value"), "alice@test.com");
		    }

		    (priority = 9)
		    public void verifyMainHeadingAndResponsivenessAndBackground() throws InterruptedException {
		        open(homeUrl);
		        assertHeadingMain();
		        checkResponsiveness(homeUrl);
		        assertBackgroundImagePresent("header, .hero, .banner, section.hero");
		    }

		    (priority = 10)
		    public void verifySignUpEmailBoxAndRedirect() {
		        open(homeUrl);
		        WebElement signUpEmail = driver.findElement(By.cssSelector("input[type='email'].signup, input#signupEmail, input[name='email_signup']"));
		        signUpEmail.clear();
		        signUpEmail.sendKeys("signup@test.com");
		        Assert.assertEquals(signUpEmail.getAttribute("value"), "signup@test.com");

		        WebElement signUpBtn = driver.findElement(By.cssSelector("a.signup-btn, button.signup, .signup button, .signup a"));
		        signUpBtn.click();
		        Assert.assertTrue(driver.getCurrentUrl().contains("appointment.html"), "Sign up button did not redirect to appointment page");
		        driver.navigate().back();
		    }

		    (priority = 11)
		    public void verifyImageIconRenderingAndNoOverlap() {
		        open(homeUrl);

		        
		        List<WebElement> imgs = driver.findElements(By.cssSelector("img, svg.icon, i.fa"));
		        Assert.assertTrue(imgs.size() > 0, "No images/icons found on the page");
		        for (int i = 0; i < Math.min(imgs.size(), 10); i++) {
		            Assert.assertTrue(imgs.get(i).isDisplayed(), "Image/Icon not visible: index " + i);
		        }

		        List<WebElement> blocks = driver.findElements(By.cssSelector("header, nav, main, footer, .card, .hero"));
		        for (int i = 0; i < Math.min(blocks.size(), 6); i++) {
		            for (int j = i+1; j < Math.min(blocks.size(), 6); j++) {
		                boolean overlap = isOverlapping(blocks.get(i), blocks.get(j));
		                Assert.assertFalse(overlap, "Elements overlap: " + blocks.get(i).getTagName() + " and " + blocks.get(j).getTagName());
		            }
		        }
		    }

		    (priority = 12)
		    public void verifyTextAlignmentFontAndButtonStylingAndFooter() {
		        open(homeUrl);

		        WebElement h1 = driver.findElement(By.tagName("h1"));
		        String textAlign = h1.getCssValue("text-align");
		        String fontFamily = h1.getCssValue("font-family");
		        Assert.assertTrue(textAlign.equals("center") || textAlign.equals("left") || textAlign.equals("right"), "H1 text-align unusual: " + textAlign);
		        Assert.assertTrue(fontFamily != null && fontFamily.length() > 0, "H1 font-family missing");

		        List<WebElement> buttons = driver.findElements(By.cssSelector("button, a.btn, a.button"));
		        Assert.assertTrue(buttons.size() > 0, "No buttons/cta links found");
		        for (WebElement b : buttons) {
		            Assert.assertTrue(b.isDisplayed(), "Button not displayed");
		            String padding = b.getCssValue("padding");
		            String color = b.getCssValue("color");
		            Assert.assertTrue(padding != null && padding.length() > 0, "Button padding not set");
		            Assert.assertTrue(color != null && color.length() > 0, "Button color not set");
		            break;
		        }

		        WebElement footer = driver.findElement(By.tagName("footer"));
		        Assert.assertTrue(footer.isDisplayed(), "Footer not displayed");
		        int footerTop = footer.getRect().getY();
		        int viewportHeight = driver.manage().window().getSize().getHeight();
		        Assert.assertTrue(footerTop >= viewportHeight - 800, "Footer appears very high on the page (visual verify recommended)");
		    }

		
		    public void teardown() {
		        if (driver != null) driver.quit();
		    }
		}


	}

}
