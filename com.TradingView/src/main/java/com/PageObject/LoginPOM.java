package com.PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPOM {
	
	WebDriver driver;
	
@FindBy(xpath="//button[@type='button'][1]")
private WebElement logo;

@FindBy(xpath="//div[@class='label-4TFSfyGO'][contains(text(), 'Sign in')]")
private WebElement signIn;

@FindBy(xpath="//span[@class='tv-signin-dialog__social tv-signin-dialog__toggle-email js-show-email']")
private WebElement byEmail;

@FindBy(xpath="//input[@name='username']")
private WebElement userName;

@FindBy(xpath="//input[@name='password']")
private WebElement password;

@FindBy(xpath="//span[@class='tv-button__loader']")
private WebElement btnSignIn;

@FindBy(xpath="//button[@class='tv-header__user-menu-button tv-header__user-menu-button--logged js-header-user-menu-button']")
private WebElement user;

@FindBy(xpath="//span[@class='username-z4eZp6QD']")
private WebElement userNameAct;

@FindBy(xpath="//button[@class='button-YKkCvwjV size-xsmall-YKkCvwjV color-brand-YKkCvwjV variant-primary-YKkCvwjV']")
private WebElement acceptCookies;


public LoginPOM(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public WebElement getLogo() {
	return logo;
}

public WebElement getSignIn() {
	return signIn;
}

public WebElement getByEmail() {
	return byEmail;
}

public WebElement getUserName() {
	return userName;
}

public WebElement getPassword() {
	return password;
}

public WebElement getBtnSignIn() {
	return btnSignIn;
}

public WebElement getUser() {
	return user;
}

public WebElement getUserNameAct() {
	return userNameAct;
}

public WebElement getAcceptCookies() {
	return acceptCookies;
}

}
