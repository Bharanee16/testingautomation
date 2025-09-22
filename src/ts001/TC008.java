package ts001;

public class TC008 {

	public static void main(String[] args) {
		
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;
		import org.openqa.selenium.support.ui.Select;

		public class VerifyServiceDropdown {
		    public static void main(String[] args) {
		        
		        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");

		        WebDriver driver = new ChromeDriver();

		        try {
		           
		            driver.get("file:///E:/DENTAL%20CARE/dentcare-1.0.0/index.html");
		            driver.manage().window().maximize();

		            
		            WebElement serviceDropdown = driver.findElement(By.id("service"));

		            Select selectService = new Select(serviceDropdown);

		            selectService.selectByVisibleText("Dental Cleaning");

		            WebElement selectedOption = selectService.getFirstSelectedOption();
		            String selectedText = selectedOption.getText();

		            if (selectedText.equals("Dental Cleaning")) {
		                System.out.println("PASS: Service selected successfully -> " + selectedText);
		            } else {
		                System.out.println("FAIL: Service selection failed. Current value: " + selectedText);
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
