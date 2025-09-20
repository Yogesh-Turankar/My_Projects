package practice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.junit.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestClass1 {

	@Test
	public void test1() {
		SoftAssert ass = new SoftAssert();
		String str="Google";
		ass.assertTrue(false);
		ass.assertTrue(true);
		
		System.out.println("Failed");
		ass.assertAll();
	}
  
  
   
  
}
