package com.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.Utility.BaseClass;

public class Register extends BaseClass{

	@Test(priority=1)
	public void TC_001() {
		driver.findElement(By.xpath("//a[text()='My Account']")).click();
		driver.findElement(By.xpath("//input[@id='reg_email']")).sendKeys(TestData.Email);
		driver.findElement(By.xpath("//input[@id='reg_password']")).sendKeys("Pass@97913576125375");
		driver.findElement(By.name("register")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, 10);
		
		boolean successMsg=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='woocommerce-MyAccount-content"))).isDisplayed();
				
		Assert.assertTrue(successMsg);
	}
}
