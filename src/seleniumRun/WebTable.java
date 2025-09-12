package seleniumRun;



import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTable {

	public static void main(String[] args) {
System.setProperty("Webdriver.Chrome.driver","C:\\Users\\periy\\eclipse-workspace\\ecliplide\\seleniumConn\\chromedriver\\chromedriver.exe");
ChromeDriver driver =new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://letcode.in/table");
 WebElement table=driver.findElement(By.xpath("//table[@id='simpletable']"));
 List<WebElement> headers= table.findElements(By.tagName("th"));
 
 for (WebElement head : headers) {
	String text=head.getText();
	System.out.println(text);
}
  List<WebElement> allows = table.findElements(By.cssSelector("tbody tr"));
  int size=allows.size();
  System.out.println(size);


	
	if(size==3) {
	System.out.println("pass");
	}
	else System.out.println("fail");
	/*for(WebElement row : allows) {
		List<WebElement> columns =row.findElements(By.tagName("td"));
		WebElement firsrcolumn = columns.get(0);
		System.out.println(firsrcolumn.getText());
	}*/
	
	for(int i=0;i<size;i++) {
		 List<WebElement> rows=allows.get(i).findElements(By.tagName("td"));
		 WebElement lastname=rows.get(1);
		 String text =lastname.getText();
		 System.out.println(text);
		 
		 
		  
		 if(text.equals("Raj")) {
		 WebElement input = rows.get(3).findElement(By.tagName("input"));
		 input.click();
		 break;
	}
	

}
}}