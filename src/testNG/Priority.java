package testNG;

import org.testng.annotations.Test;

public class Priority {
  @Test(priority = 0)
  public void number1() {
	  System.out.println("method  no: 1");
  }
  @Test(priority = 2)
  public void number2() {
	  System.out.println("method  no: 2");
	  
  
  }
  @Test(priority = 1)
  public void number() {
	  
	  System.out.println("method  no: 3");
  }
     
  
  @Test(priority = -1)
  public void number4() {
	  System.out.println("method  no: 4");
	  
  }
	@Test  
  public void number5() {
	  System.out.println("method  no: 5");
	  
  }
	  
  
  
  
  
}
