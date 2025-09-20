package TestNG;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class Demo2 {
	
	@BeforeTest
	public void btest() {
		System.out.println("I am before test");
	}
	
	
	@Test
  public void c() {
		System.out.println("I am c method");
  }
}
