package seleniumRun;
import org.openqa.selenium.WebDriver;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium1 {

	public static void main(String[] args) {
System.setProperty("Webdriver.chrome.driver","C:\\Users\\periy\\eclipse-workspace\\ecliplide\\seleniumConn\\chromedriver");
 // ChromeDriver driver =new ChromeDriver();

WebDriver driver = new ChromeDriver();
//driver.manage().timeouts().implicitlyWait(10);

driver.get("https://letcode.in/edit");
driver.manage().window().maximize();
driver.findElement(By.id("fullName")).sendKeys("pradeep");
 String getAttributr =driver.findElement(By.id("getMe")).getAttribute("value");
 System.out.println(getAttributr);
 driver.findElement(By.xpath("//input[@id='clearMe']")).clear();
  boolean b1=driver.findElement(By.id("noEdit")).isSelected();
  System.out.println(b1);
 //driver.quit();

	}
	
	

}
