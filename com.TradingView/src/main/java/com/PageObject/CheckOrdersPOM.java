package com.PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckOrdersPOM {
	
	WebDriver driver;
	
@FindBy(xpath="//span[@class='title-2DF_iGKj']")
private WebElement paperTrading_drpDown;

@FindBy(xpath="//div[@class='label-2IihgTnv label-2DF_iGKj']//span[contains(text(), 'Reset')]")
private WebElement reset_tarding;

@FindBy(xpath="//span[@class='content-xRobF0EE'][contains(text(),'Reset')]")
private WebElement Btn_reset;

@FindBy(xpath="//div[@class='apply-common-tooltip button-3X2QgaDd buyButton-3X2QgaDd']")
private WebElement actPrice;
	
@FindBy(xpath="//span[@class='titleText-1z0p8Gw0']")
private WebElement clickPaperTrading;

@FindBy(xpath="//div[@class='text-3vc_3r3h'][contains(text(), 'Orders')]")
private WebElement clickOrders;

@FindBy(xpath="//table[@class='ka-table table-VzPHU7U0 orders withVirtualization-VzPHU7U0']//tbody//tr[2]//td[1]")
private WebElement symbol;

@FindBy(xpath="//table[@class='ka-table table-VzPHU7U0 orders withVirtualization-VzPHU7U0']//tbody//tr[2]//td[2]")
private WebElement side;

@FindBy(xpath="//table[@class='ka-table table-VzPHU7U0 orders withVirtualization-VzPHU7U0']//tbody//tr[2]//td[3]")
private WebElement type;

@FindBy(xpath="//table[@class='ka-table table-VzPHU7U0 orders withVirtualization-VzPHU7U0']//tbody//tr[2]//td[4]")
private WebElement qty;

@FindBy(xpath="//table[@class='ka-table table-VzPHU7U0 orders withVirtualization-VzPHU7U0']//tbody//tr[2]//td[5]")
private WebElement price;

public CheckOrdersPOM(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public WebElement getPaperTrading_drpDown() {
	return paperTrading_drpDown;
}

public WebElement getReset_tarding() {
	return reset_tarding;
}

public WebElement getBtn_reset() {
	return Btn_reset;
}

public WebElement getActPrice() {
	return actPrice;
}

public WebElement getClickPaperTrading() {
	return clickPaperTrading;
}

public WebElement getClickOrders() {
	return clickOrders;
}

public WebElement getSymbol() {
	return symbol;
}

public WebElement getSide() {
	return side;
}

public WebElement getType() {
	return type;
}

public WebElement getQty() {
	return qty;
}

public WebElement getPrice() {
	return price;
}


}
