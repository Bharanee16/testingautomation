package ts001;

public class TC007 {

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class VerifyTimePicker {
	    public static void main(String[] args) {
	    
	        System.setProperty("webdriver.chrome.driver", "C:\\Users\\BHARANEE\\Downloads\\chromedriver-win64 (1)");

	        WebDriver driver = new ChromeDriver();

	        try {
	         
	            driver.get("file:///E:/DENTAL%20CARE/dentcare-1.0.0/index.html");
	            driver.manage().window().maximize();
	            WebElement timeTextBox = driver.findElement(By.id("time")); 

	            timeTextBox.click();

	            timeTextBox.sendKeys("10:30");  

	       
	            String selectedTime = timeTextBox.getAttribute("value");

	            if (selectedTime.equals("10:30")) {
	                System.out.println("PASS: Time is selected successfully -> " + selectedTime);
	            } else {
	                System.out.println("FAIL: Time selection failed. Current value: " + selectedTime);
	            }

	        } catch (Exception e) {
	            System.out.println("Test Failed: " + e.getMessage());
	        } finally {
	        
	            driver.quit();
	        }
	    }
	}

}
