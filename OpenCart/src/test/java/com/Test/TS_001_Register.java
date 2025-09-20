package com.Test;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.PageObject.TS_001_RegisterPOM;
import com.Utility.BaseClass;
import com.Utility.Library;
import com.Utility.ObjectRepo;

public class TS_001_Register extends BaseClass {

	TS_001_RegisterPOM reg;
	
	@Test(enabled=false)
	public void TC_001() {
		reg = new TS_001_RegisterPOM(driver);
		Library.custom_click(reg.getMyAccount(), "My Account");
		Library.custom_click(reg.getRegister(), "Register");
		
		Library.custom_sendkeys(reg.getFirstName(), TestData.FirstName, "First Name");
		Library.custom_sendkeys(reg.getLastName(), TestData.LastName, "Last Name");
		Library.custom_sendkeys(reg.getEmail(), TestData.Email, "Email");
		Library.custom_sendkeys(reg.getTelephone(), TestData.Mobile, "Telephone");
		Library.custom_sendkeys(reg.getPassword(), TestData.Password, "Password");
		Library.custom_sendkeys(reg.getConfirmPassword(), TestData.Password, "Confirm Password");
		Library.custom_click(reg.getAgreePolicy(), "Agree Policy");
		Library.custom_click(reg.getBtn_continue(), "Continue");
		
		boolean successMsg = driver.findElement(By.xpath("//h1[contains(text(), 'Your Account') ]")).isDisplayed();
		boolean contMsg = driver.findElement(By.xpath("//a[@class='btn btn-primary']")).isDisplayed();
		Assert.assertTrue(reg.getBtn_continue2().isDisplayed());
		
		if(successMsg==true && contMsg==true) {
			Assert.assertTrue(true);
		}else {
			Assert.assertTrue(false);
		}ObjectRepo.test.info("Hello Java");
		
		Library.custom_click(reg.getBtn_continue2(), "Continue");
	
	}
	
	@Test()
	public void TC_002() {
		reg = new TS_001_RegisterPOM(driver);
		Library.custom_click(reg.getMyAccount(), "My Account");
		Library.custom_click(reg.getRegister(), "Register");
		
		Library.custom_sendkeys(reg.getFirstName(), TestData.FirstName, "First Name");
		Library.custom_sendkeys(reg.getLastName(), TestData.LastName, "Last Name");
		Library.custom_sendkeys(reg.getEmail(), TestData.Email, "Email");
		Library.custom_sendkeys(reg.getTelephone(), TestData.Mobile, "Telephone");
		Library.custom_sendkeys(reg.getPassword(), TestData.Password, "Password");
		Library.custom_sendkeys(reg.getConfirmPassword(), TestData.Password, "Confirm Password");
		Library.custom_click(reg.getNewsYes(), "Newsletter Yes Radio Button");
		Library.custom_click(reg.getAgreePolicy(), "Agree Policy");
		Library.custom_click(reg.getBtn_continue(), "Continue");
		boolean successMsg = driver.findElement(By.xpath("//h1[contains(text(), 'Your Account') ]")).isDisplayed();
		boolean contMsg = driver.findElement(By.xpath("//a[@class='btn btn-primary']")).isDisplayed();
		Assert.assertTrue(reg.getBtn_continue2().isDisplayed());
		
		if(successMsg==true && contMsg==true) {
			Assert.assertTrue(true);
		}else {
			Assert.assertTrue(false);
		}
		
		Library.custom_click(reg.getBtn_continue2(), "Continue");
	
	}	

}
