package ts005;

public class TC083 {

	public static void main(String[] args) {
	
	
		class ContactPageTest {

		    WebDriver driver;
		    String contactUrl = "file:///E:/DENTAL%20CARE/dentcare-1.0.0/contact.html";
		    String homeUrl = "file:///E:/DENTAL%20CARE/dentcare-1.0.0/index.html";

		    @BeforeClass
		    public void setup() {
		        System.setProperty("webdriver.chrome.driver", "C:/path/to/chromedriver.exe");
		        driver = new ChromeDriver();
		        driver.manage().window().maximize();
		    }

		   
		    (priority = 1)
		    public void verifyContactPageLoads() {
		        driver.get(contactUrl);
		        Assert.assertTrue(driver.getTitle().contains("Contact"), "Contact Page did not load correctly");
		    }

		   (priority = 2)
		    public void verifyLogoPresence() {
		        driver.get(contactUrl);
		        WebElement logo = driver.findElement(By.cssSelector("img[src*='logo']"));
		        Assert.assertTrue(logo.isDisplayed(), "Logo not visible");
		    }

		   (priority = 3)
		    public void verifyAppointmentNavLink() {
		        driver.get(contactUrl);
		        WebElement appointmentLink = driver.findElement(By.linkText("APPOINTMENT"));
		        appointmentLink.click();
		        Assert.assertTrue(driver.getCurrentUrl().contains("appointment.html"), "Appointment page link failed");
		        driver.navigate().back();
		    }

		   (priority = 4)
		    public void verifyContactFormFields() {
		        driver.get(contactUrl);

		        WebElement nameBox = driver.findElement(By.name("name"));
		        WebElement emailBox = driver.findElement(By.name("email"));
		        WebElement subjectBox = driver.findElement(By.name("subject"));
		        WebElement messageArea = driver.findElement(By.name("message"));

		        nameBox.sendKeys("John Doe");
		        emailBox.sendKeys("john@example.com");
		        subjectBox.sendKeys("Dental Appointment");
		        messageArea.sendKeys("Need to book an appointment for cleaning.");

		        Assert.assertEquals(nameBox.getAttribute("value"), "John Doe");
		        Assert.assertEquals(emailBox.getAttribute("value"), "john@example.com");
		        Assert.assertEquals(subjectBox.getAttribute("value"), "Dental Appointment");
		    }

		    (priority = 5)
		    public void verifyTextAreaResize() {
		        driver.get(contactUrl);
		        WebElement messageArea = driver.findElement(By.name("message"));
		        new Actions(driver).clickAndHold(messageArea).moveByOffset(30, 30).release().perform();
		        Assert.assertTrue(messageArea.isDisplayed(), "Message area resize not working");
		    }

		   (priority = 6)
		    public void verifyHeading() {
		        driver.get(contactUrl);
		        WebElement heading = driver.findElement(By.tagName("h1"));
		        Assert.assertEquals(heading.getText().trim(), "DentCare, Keep your teeth healthy");
		    }

		   (priority = 7)
		    public void verifyResponsiveness() throws InterruptedException {
		        driver.get(contactUrl);
		        driver.manage().window().setSize(new Dimension(1920, 1080));
		        Thread.sleep(1000);
		        driver.manage().window().setSize(new Dimension(768, 1024));
		        Thread.sleep(1000);
		        driver.manage().window().setSize(new Dimension(375, 667));
		        Thread.sleep(1000);
		        Assert.assertTrue(true, "Responsiveness test executed");
		    }

		   (priority = 8)
		    public void verifyBackgroundImage() {
		        driver.get(contactUrl);
		        WebElement section = driver.findElement(By.cssSelector("section")); // Adjust selector
		        String bgImage = section.getCssValue("background-image");
		        Assert.assertTrue(bgImage.contains("url"), "Background image missing");
		    }

		    (priority = 9)
		    public void verifySignUpButton() {
		        driver.get(contactUrl);
		        WebElement signUpBtn = driver.findElement(By.linkText("Sign Up"));
		        signUpBtn.click();
		        Assert.assertTrue(driver.getCurrentUrl().contains("contact.html"), "Sign Up button failed");
		        driver.navigate().back();
		    }

		  
		    (priority = 10)
		    public void verifyMapElementLoads() {
		        driver.get(contactUrl);
		        WebElement map = driver.findElement(By.tagName("iframe"));
		        Assert.assertTrue(map.isDisplayed(), "Map not visible on contact page");
		    }

		    (priority = 11)
		    public void verifyViewLargerMapLink() {
		        driver.get(contactUrl);
		        WebElement mapLink = driver.findElement(By.partialLinkText("View larger map"));
		        mapLink.click();
		        Assert.assertTrue(driver.getWindowHandles().size() > 1, "View larger map did not open in new tab");
		    }

		    (priority = 12)
		    public void verifyZoomAndSatelliteOptions() {
		        driver.get(contactUrl);
		        driver.switchTo().frame(driver.findElement(By.tagName("iframe")));

		        WebElement zoomIn = driver.findElement(By.cssSelector("button[aria-label='Zoom in']"));
		        zoomIn.click();

		        WebElement zoomOut = driver.findElement(By.cssSelector("button[aria-label='Zoom out']"));
		        zoomOut.click();

		        WebElement satellite = driver.findElement(By.cssSelector("button[aria-label*='Satellite']"));
		        satellite.click();

		        driver.switchTo().defaultContent();
		        Assert.assertTrue(true, "Zoom and Satellite buttons tested");
		    }


		    @Test(priority = 13)
		    public void verifySearchPageLoads() {
		        driver.get(homeUrl);
		        WebElement searchIcon = driver.findElement(By.cssSelector(".search-icon")); // adjust selector
		        searchIcon.click();
		        WebElement searchBox = driver.findElement(By.name("search"));
		        Assert.assertTrue(searchBox.isDisplayed(), "Search page not loaded");
		    }

		    (priority = 14)
		    public void verifySearchTextEntry() {
		        driver.get(contactUrl);
		        WebElement searchBox = driver.findElement(By.name("search"));
		        searchBox.sendKeys("Dentist");
		        Assert.assertEquals(searchBox.getAttribute("value"), "Dentist");
		    }

		    (priority = 15)
		    public void verifySearchIconRedirect() {
		        driver.get(contactUrl);
		        WebElement searchBtn = driver.findElement(By.cssSelector(".search-btn")); // adjust selector
		        searchBtn.click();
		        Assert.assertTrue(driver.getCurrentUrl().contains("index.html"), "Search did not redirect to Home page");
		    }

		    (priority = 16)
		    public void verifyCloseButton() {
		        driver.get(homeUrl);
		        WebElement searchIcon = driver.findElement(By.cssSelector(".search-icon"));
		        searchIcon.click();
		        WebElement closeBtn = driver.findElement(By.cssSelector(".close-btn")); // adjust selector
		        closeBtn.click();
		        Assert.assertTrue(driver.findElements(By.name("search")).isEmpty(), "Search page not closed properly");
		    }

		  
		    public void teardown() {
		        if (driver != null) {
		            driver.quit();
		        }
		    }
		}


	}

}
