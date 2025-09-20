package com.PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPom {
	WebDriver driver;
	
@FindBy(id="email")								private WebElement email;
@FindBy(id="pass")								private WebElement pass;
@FindBy(name="login")							private WebElement btn_login;

public LoginPom(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public WebElement getEmail() {
	return email;
}

public WebElement getPass() {
	return pass;
}

public WebElement getBtn_login() {
	return btn_login;
}
}
