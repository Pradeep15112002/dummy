package testNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestngWithSelenium {
	@Test(priority = 0)
	public void step() {
		System.setProperty("Webdriver.chrome.driver", "C:\\Users\\periy\\eclipse-workspace\\ecliplide\\seleniumConn\\chromedriver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		//driver.get("https://www.google.com");
		
		
		
	driver.navigate().to("https://www.google.com")	;
	driver.manage().window().maximize();
	System.out.println("first run");

	
	
	driver.quit();
	}
	

}
