package com.Test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.PageObject.LoginPOM;
import com.Utility.BaseClass;
import com.Utility.Library;

public class Login extends BaseClass{
	public static LoginPOM login;
		
	@Test
	public static void TC_001() {
		login = new LoginPOM(driver);		
		Library.custom_click(login.getLogo(), "Logo");
		Library.custom_click(login.getSignIn(), "SignIn");
		Library.custom_click(login.getByEmail(), "Email");
		Library.custom_sendkeys(login.getUserName(), config.getusername(),"Username");
		Library.custom_sendkeys(login.getPassword(),config.getpassword(), "Password");
		Library.custom_click(login.getBtnSignIn(), "SignIn");
		
		String validation = userValidation();
		
		Assert.assertEquals(validation, "yrt3310");
		Library.custom_click(login.getAcceptCookies(), "Accept Cookies");
	}
	
	public static String userValidation() {
		login = new LoginPOM(driver);
		Library.custom_click(login.getUser(), "UserAccount");			
		String username = login.getUserNameAct().getText();
		return username;
	}

}
