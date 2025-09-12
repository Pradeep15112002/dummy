package testNG;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ParameterTest {
  @Test
  public void f() {
	  System.out.println("hi");
  }
  @BeforeTest
  public void f1() {
	  System.out.println("hello");
  }
 @AfterMethod
  public void f2() {
	  System.out.println("welcome");
  }
 @BeforeMethod
 public void f3() {
	 System.out.println("chennai");
 }
}
