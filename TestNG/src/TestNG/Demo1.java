package TestNG;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Demo1 {
  
	@BeforeClass
	public void bclass() {
		System.out.println("I am before class");
	}
	
	@AfterClass
	public void aclass() {
		System.out.println("I am after class");
	}
	
	@BeforeMethod
	public void bmethod() {
		System.out.println("I am before method");
	}
	
	@AfterMethod
	public void amethod() {
		System.out.println("I am after method");
	}
	
	@Test
	public void a() {
		System.out.println("I am a method");
	}
	
	@Test
	public void b() {
		System.out.println("I am b method");
	}
}
