package testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SeleniumWithTestng {
	@Test
	public void steps() throws Exception {
		
		System.setProperty("Webdriver.chrome.driver", "C:\\Users\\periy\\eclipse-workspace\\ecliplide\\seleniumConn\\chromedriver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		//driver.get("https://www.google.com");
		
		
		
	driver.navigate().to("https://www.google.com")	;
	driver.manage().window().maximize();
	WebElement search =driver.findElement(By.className("gLFyf"));
	search.sendKeys("dhoni" + Keys.ENTER);
	

	
System.out.println("second run");		
	}

}
