package com.Test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.PageObject.CheckOrdersPOM;
import com.Utility.BaseClass;
import com.Utility.Library;

public class CheckOrders extends BaseClass {
	
	
	@Test
	public void TC_001() {
		Chart.TC_001();		
		
		CheckOrdersPOM check = new CheckOrdersPOM(driver);
		Library.custom_click(check.getClickPaperTrading(), "Paper Trading");
		Library.custom_click(check.getPaperTrading_drpDown(), "Drop Down");
		Library.custom_click(check.getReset_tarding(), "Reset Trading");
		Library.custom_click(check.getBtn_reset(), "Reset");
	}

	@Test
	public void TC_002() throws Throwable {		
		CheckOrdersPOM check = new CheckOrdersPOM(driver);
		PlaceBuyOrder.TC_001();
		
		Library.custom_click(check.getClickPaperTrading(), "Paper Trading");
		Library.custom_click(check.getClickOrders(), "Orders");
		
		String actPrice = check.getActPrice().getText();
		
		String symbol = check.getSymbol().getText();
		String side = check.getSide().getText();
		String type = check.getType().getText();
		String qty = check.getQty().getText();
		String price = check.getPrice().getText();
		price=price.replaceAll("\\s", "");
		
		Assert.assertEquals(symbol, "NSE:RELIANCE");
		Assert.assertEquals(side, "Buy");
		Assert.assertEquals(type, "Market");
		Assert.assertEquals(qty, "10");
		Assert.assertEquals(price, actPrice);
	}
}
