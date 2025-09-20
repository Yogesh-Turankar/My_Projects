package com.PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TS_001_RegisterPOM {
	
	WebDriver driver;
	
@FindBy(xpath="//span[contains(text(), 'My Account')]")
private WebElement myAccount;

@FindBy(xpath="//ul//li//a[contains(text(), 'Register')]")
private WebElement register;

@FindBy(xpath="//input[@id='input-firstname']")
private WebElement firstName;

@FindBy(xpath="//input[@id='input-lastname']")
private WebElement lastName;

@FindBy(xpath="//input[@id='input-email']")
private WebElement email;

@FindBy(xpath="//input[@id='input-telephone']")
private WebElement telephone;

@FindBy(xpath="//input[@id='input-password']")
private WebElement password;

@FindBy(xpath="//input[@id='input-confirm']")
private WebElement ConfirmPassword;

@FindBy(xpath="//input[@name='newsletter'][@value='1']")
private WebElement newsYes;

@FindBy(xpath="//input[@name='newsletter'][@value='0']")
private WebElement newsNo;

@FindBy(xpath="//input[@name='agree'][@value='1']")
private WebElement agreePolicy;

@FindBy(xpath="//input[@class='btn btn-primary']")
private WebElement btn_continue;

@FindBy(xpath="//a[@class='btn btn-primary']")
private WebElement btn_continue2;

public TS_001_RegisterPOM(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public WebElement getMyAccount() {
	return myAccount;
}

public WebElement getRegister() {
	return register;
}

public WebElement getFirstName() {
	return firstName;
}

public WebElement getLastName() {
	return lastName;
}

public WebElement getEmail() {
	return email;
}

public WebElement getTelephone() {
	return telephone;
}

public WebElement getPassword() {
	return password;
}

public WebElement getConfirmPassword() {
	return ConfirmPassword;
}

public WebElement getNewsYes() {
	return newsYes;
}

public WebElement getNewsNo() {
	return newsNo;
}

public WebElement getAgreePolicy() {
	return agreePolicy;
}

public WebElement getBtn_continue() {
	return btn_continue;
}

public WebElement getBtn_continue2() {
	return btn_continue2;
}


}
