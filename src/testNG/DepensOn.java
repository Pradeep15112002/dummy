package testNG;

import org.testng.annotations.Test;

public class DepensOn {
@Test(dependsOnMethods="number3")
	  public void number1() {
		  System.out.println("method  no: 1");
	  }
	  @Test()
	  public void number2() {
		  int x=2;
		  if(x==1) {
		  System.out.println("method  no: 2");
		  }
		  
		  
	  
	  }
	  @Test(dependsOnMethods="number2", priority = -1)
	  public void number3() {
		  
		  System.out.println("method  no: 3");
	  }
	     
	  
	  @Test(priority = 0)
	  public void number4() {
		  System.out.println("method  no: 4");
		  
	  }
		@Test  
	  public void number5() {
		  System.out.println("method  no: 5");
		  
	  }
	
}
