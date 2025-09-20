package com.Utility;

import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.Status;

public class Library {
	
	public static void custom_sendkeys(WebElement element, String value, String fieldname) {
		try {
		element.sendKeys(value);
		ObjectRepo.test.log(Status.PASS, fieldname+"=Value succesfully send="+value);
		}catch(Exception e) {
			ObjectRepo.test.log(Status.FAIL, "Unable to send value" +e);
		}
	}
	
	public static void custom_click(WebElement element, String fieldname) {
		try {
		element.click();
		ObjectRepo.test.log(Status.PASS, "Clicked successfully="+fieldname);
		}catch(Exception e) {
			ObjectRepo.test.log(Status.FAIL, "Unable to click" +e);
		}
	}

}
