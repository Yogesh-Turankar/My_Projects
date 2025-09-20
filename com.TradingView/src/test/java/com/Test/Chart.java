package com.Test;

import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.PageObject.ChartPOM;
import com.Utility.BaseClass;
import com.Utility.Library;
import com.Utility.ObjectRepo;
import com.aventstack.extentreports.Status;

public class Chart extends BaseClass {
	
	@Test
	public static void TC_001() {
		ChartPOM chart = new ChartPOM(driver);
		Login.TC_001();
		
		Library.custom_click(chart.getHamburgerMenu(), "Hamburger Menu");
		Library.custom_click(chart.getChart(), "Chart");
		Actions ac = new Actions(driver);
		
		try {
			Library.custom_click(chart.getTradingPanel(), "Trading Panel");
		}catch(Exception e){
			ObjectRepo.test.log(Status.PASS, "Broker already selected");
		}
		
		try {
			ac.moveToElement(chart.getPaperTrading()).build().perform();
			Library.custom_click(chart.getConnect1(), "Connect");
			Library.custom_click(chart.getConnect2(), "Connect");
			Library.custom_click(chart.getMinimize(), "Minimize");
		}catch(Exception e) {
			ObjectRepo.test.log(Status.PASS, "Broker already selected");
		}
		
		String expURL = "https://www.tradingview.com/chart/iqSQaBCW/";
		String actURL = driver.getCurrentUrl();
		
		Assert.assertEquals(actURL, expURL);
	}

}
