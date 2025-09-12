package seleniumRun;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ButtonInteraction {
	public static void main (String [] args) throws InterruptedException {
	System.setProperty("Webdriver.chrome.driver", "C:\\Users\\periy\\eclipse-workspace\\ecliplide\\seleniumConn\\chromedriver\\chromedriver.exe");
	WebDriver driver = new ChromeDriver();
	
	//driver.get("https://www.google.com");
	
	
	
driver.navigate().to("https://www.google.com")	;
driver.manage().window().maximize();

Thread.sleep(5000);
driver.navigate().refresh();
	//driver.close();
	

}
}