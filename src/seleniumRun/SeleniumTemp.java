package seleniumRun;


 import org.openqa.selenium.Point;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumTemp {
	
	
	
	 static WebDriver driver;


	public  static  void  main(String[] args){
		System.setProperty("webdriver.chrome.driver","C:\\Users\\periy\\eclipse-workspace\\ecliplide\\seleniumConn\\chromedriver\\chromedriver.exe");
	driver =new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		 
//		//WebElement el=  driver.findElement(By.className("RNmpXc"));
//		By el=By.className("RNmpXc");
//	
//		
//	Point	 p1 =el.getLocation();
//		System.out.println(p1.getX());
//		System.out.println(p1.getY());
//		driver.close();
		
//WebElement element = driver.findElement(By.id("APjFqb"));
//element.sendKeys("dhoni"+Keys.ENTER);
By element =By.id("APjFqb");
element.sendKeys("dhoni"+Keys.ENTER);





	}

}
