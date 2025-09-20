package com.PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PlaceBuyOrderPOM {
	
	WebDriver driver;
	
@FindBy(xpath="//div[@id='header-toolbar-symbol-search']")
private WebElement symbolSearch;

@FindBy(xpath="//input[@class='search-RSKUFnp7 upperCase-RSKUFnp7 input-CcsqUMct']")
private WebElement searchTextBox;

@FindBy(xpath="//div[@class='apply-common-tooltip button-LlcFLhWF buyButton-LlcFLhWF']")
private WebElement btn_Buy;

@FindBy(xpath="//body/div[@id='overlap-manager-root']/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[5]/div[1]/div[1]/span[1]/span[1]/span[1]/input[1]")
private WebElement qty;

@FindBy(xpath="//div[@data-name='tab-item-1']")
private WebElement limitTab;

@FindBy(xpath="/html/body/div[5]/div/div/div[1]/div/div/div/div[5]/div[1]/span/span/span[2]/span[1]/input")
private WebElement limitPrice;

@FindBy(xpath="/html/body/div[5]/div/div/div[1]/div/div/div/div[5]/div[2]/div/span/span/span[1]/input")
private WebElement limitQty;

@FindBy(xpath="//button[@class='button-AUtedaek buy-AUtedaek popup-AUtedaek']")
private WebElement btn_placeOrder;

@FindBy(xpath="//h2[@class='title-x9aer5B8 adjust-for-close-button-x9aer5B8'][contains(text(), 'placed')]")
private WebElement msg_OrderPlaced;

@FindBy(xpath="//h2[@class='title-x9aer5B8 adjust-for-close-button-x9aer5B8'][contains(text(), 'executed')]")
private WebElement msg_OrderExecuted;

public PlaceBuyOrderPOM(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public WebElement getSymbolSearch() {
	return symbolSearch;
}

public WebElement getSearchTextBox() {
	return searchTextBox;
}

public WebElement getBtn_Buy() {
	return btn_Buy;
}

public WebElement getQty() {
	return qty;
}

public WebElement getBtn_placeOrder() {
	return btn_placeOrder;
}

public WebElement getMsg_OrderPlaced() {
	return msg_OrderPlaced;
}

public WebElement getMsg_OrderExecuted() {
	return msg_OrderExecuted;
}

public WebElement getLimitTab() {
	return limitTab;
}

public WebElement getLimitPrice() {
	return limitPrice;
}

public WebElement getLimitQty() {
	return limitQty;
}


}
