package com.Test;

import org.testng.annotations.Test;

import com.PageObject.LoginPom;
import com.Utility.BaseClass;
import com.Utility.Library;

public class Verify_Login extends BaseClass {

@Test	
public void Verify_tc_001() throws InterruptedException {
	LoginPom loginpage=new LoginPom(driver);
	Library.custom_sendkeys(loginpage.getEmail(), excel.getnumericdata("Sheet1", 0, 0), "username");
	Library.custom_sendkeys(loginpage.getPass(), excel.getstringdata("Sheet1", 1, 0), "password");
	Library.custom_click(loginpage.getBtn_login(), "login button");
 }


}
