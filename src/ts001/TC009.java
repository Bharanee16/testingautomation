package ts001;

public class TC009 {

	public static void main(String[] args) {
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;
		import org.openqa.selenium.support.ui.Select;

		public class VerifyDoctorDropdown {
		    public static void main(String[] args) {
		        
		        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");

		        WebDriver driver = new ChromeDriver();

		        try {
		           
		            driver.get("file:///E:/DENTAL%20CARE/dentcare-1.0.0/index.html");
		            driver.manage().window().maximize();

		           
		            WebElement doctorDropdown = driver.findElement(By.id("doctor"));

		        
		            Select selectDoctor = new Select(doctorDropdown);

		        
		            selectDoctor.selectByVisibleText("Dr. John Smith");

		        
		            WebElement selectedOption = selectDoctor.getFirstSelectedOption();
		            String selectedText = selectedOption.getText();

		            if (selectedText.equals("Dr. John Smith")) {
		                System.out.println("PASS: Doctor selected successfully -> " + selectedText);
		            } else {
		                System.out.println("FAIL: Doctor selection failed. Current value: " + selectedText);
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
