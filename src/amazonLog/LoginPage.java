package amazonLog;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class LoginPage {
	
	 static WebDriver driver;
	
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\periy\\eclipse-workspace\\ecliplide\\seleniumConn\\chromedriver\\chromedriver.exe");
		driver =new ChromeDriver();
		driver.quit();
		driver.close();
		
	}

}
