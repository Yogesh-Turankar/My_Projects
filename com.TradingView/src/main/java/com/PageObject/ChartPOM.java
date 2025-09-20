package com.PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ChartPOM {
	
	WebDriver driver;
	
@FindBy(xpath="//button[@class='tv-header__hamburger-menu js-header-main-menu-mobile-button']")
private WebElement hamburgerMenu;

@FindBy(xpath="//div[@class='label-4TFSfyGO'][contains(text(), 'Chart')]")
private WebElement chart;

@FindBy(xpath="//span[text()='Strategy Tester']/following::span[text()='Trading Panel']")
private WebElement tradingPanel;

@FindBy(xpath="//div[@data-broker='Paper']")
private WebElement paperTrading;

@FindBy(xpath="//div[@data-broker='Paper']//span[contains(text(), 'Connect')]")
private WebElement connect1;

@FindBy(xpath="//button[@name='broker-login-submit-button']")
private WebElement connect2;

@FindBy(xpath="//button[@class='button-glKypJku apply-common-tooltip'][1]")
private WebElement minimize;

public ChartPOM(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public WebElement getHamburgerMenu() {
	return hamburgerMenu;
}

public WebElement getChart() {
	return chart;
}

public WebElement getTradingPanel() {
	return tradingPanel;
}

public WebElement getPaperTrading() {
	return paperTrading;
}

public WebElement getConnect1() {
	return connect1;
}

public WebElement getConnect2() {
	return connect2;
}

public WebElement getMinimize() {
	return minimize;
}


}
