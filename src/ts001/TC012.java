package ts001;

public class TC012 {

	import org.openqa.selenium.By;
	import org.openqa.selenium.Dimension;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class VerifyPageResponsiveness {
	    public static void main(String[] args) {
	        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");

	        WebDriver driver = new ChromeDriver();

	        try {
	            driver.get("file:///E:/DENTAL%20CARE/dentcare-1.0.0/index.html");
	            driver.manage().window().maximize();

	            WebElement header = driver.findElement(By.tagName("header"));

	            driver.manage().window().setSize(new Dimension(1366, 768));
	            Thread.sleep(2000);
	            if (header.isDisplayed()) {
	                System.out.println("PASS: Desktop layout is fine.");
	            } else {
	                System.out.println("FAIL: Desktop layout is broken.");
	            }


}
