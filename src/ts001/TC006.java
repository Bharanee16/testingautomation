package ts001;

public class TC006 {

	public static void main(String[] args) {
		
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;

		public class VerifyDatePicker {
		    public static void main(String[] args) {
		        
		        System.setProperty("webdriver.chrome.driver", "C:\\Users\\BHARANEE\\Downloads\\chromedriver-win64 (1)");

		        WebDriver driver = new ChromeDriver();

		        try {
		          
		            driver.get("file:///E:/DENTAL%20CARE/dentcare-1.0.0/index.html");
		            driver.manage().window().maximize();

		           
		            WebElement dateTextBox = driver.findElement(By.id("date")); 

		           
		            dateTextBox.click();

		     
		            dateTextBox.sendKeys("2025-09-25"); 

		         
		            String selectedDate = dateTextBox.getAttribute("value");

		            if (selectedDate.equals("2025-09-25")) {
		                System.out.println("PASS: Date is selected successfully -> " + selectedDate);
		            } else {
		                System.out.println("FAIL: Date selection failed. Current value: " + selectedDate);
		            }

		        } catch (Exception e) {
		            System.out.println("Test Failed: " + e.getMessage());
		        } 


	}

}
