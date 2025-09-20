package com.Test;

import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.PageObject.PlaceBuyOrderPOM;
import com.Utility.BaseClass;
import com.Utility.Library;
import com.Utility.ObjectRepo;
import com.aventstack.extentreports.Status;

public class PlaceBuyOrder extends BaseClass {
		
	@Test
	public static void TC_001() throws Throwable {	//Market Order
				
		Chart.TC_001();
		
		PlaceBuyOrderPOM order = new PlaceBuyOrderPOM(driver);
		
		Library.custom_click(order.getSymbolSearch(), "Search Symbol");
		Library.custom_sendkeys(order.getSearchTextBox(), config.getStockName(), "Stock Name"); //Thread.sleep(3000);
		Actions ac = new Actions(driver);
		ac.sendKeys(Keys.ARROW_DOWN).build().perform();
		ac.sendKeys(Keys.ENTER).build().perform(); Thread.sleep(3000);
		
		Library.custom_click(order.getBtn_Buy(), "Buy Button"); //Thread.sleep(3000);
		order.getQty().sendKeys(Keys.chord(Keys.CONTROL, "A"));
		order.getQty().sendKeys(Keys.DELETE); //Thread.sleep(3000);
		
		Library.custom_sendkeys(order.getQty(), "10", "Order Qty");	//Thread.sleep(3000);
		Library.custom_click(order.getBtn_placeOrder(), "Button place order");	//Thread.sleep(3000);
		
		boolean placedMsg=false;
		try {
			placedMsg = order.getMsg_OrderPlaced().isDisplayed();
		} catch (Exception e) {
			ObjectRepo.test.log(Status.FAIL, e);
		}		
		Assert.assertTrue(placedMsg);	
	}
	
	@Test(enabled = false)
	public void TC_002() throws InterruptedException {	//Limit Order
		Chart.TC_001();
		PlaceBuyOrderPOM order = new PlaceBuyOrderPOM(driver);
		
		Library.custom_click(order.getSymbolSearch(), "Search Symbol");
		Library.custom_sendkeys(order.getSearchTextBox(), config.getStockName(), "Stoch Name");
		Actions ac = new Actions(driver);
		ac.sendKeys(Keys.ARROW_DOWN).build().perform();
		ac.sendKeys(Keys.ENTER).build().perform();
		
		String actPrice = order.getBtn_Buy().getText();
		System.out.println(actPrice);
		double dPrice = Double.parseDouble(actPrice);
		System.out.println(dPrice);
		double limit = dPrice - 1;
		String limitPrice = String.format("%.2f", limit);
		
		Library.custom_click(order.getBtn_Buy(), "Buy Button");		
		Library.custom_click(order.getLimitTab(), "Limit");
		
		order.getLimitPrice().sendKeys(Keys.chord(Keys.CONTROL, "A", Keys.DELETE));
		Library.custom_sendkeys(order.getLimitPrice(), limitPrice, "Limit Price");
		
		order.getLimitQty().sendKeys(Keys.chord(Keys.CONTROL, "A", Keys.DELETE));
		Library.custom_sendkeys(order.getLimitQty(), "10", "Limit Qty");
		
		Library.custom_click(order.getBtn_placeOrder(), "Place order");
		
		boolean msgPlaced = order.getMsg_OrderPlaced().isDisplayed();Thread.sleep(3000);Thread.sleep(3000);
		Assert.assertTrue(msgPlaced);
		
	}

}
