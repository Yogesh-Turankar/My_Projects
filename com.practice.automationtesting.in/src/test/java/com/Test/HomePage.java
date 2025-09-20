package com.Test;

import java.text.ParseException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.Utility.BaseClass;

public class HomePage extends BaseClass {

	@Test(priority = 1,groups= {"sanity", "regression"}) // Home Page with three Sliders only
	public void TC_001() {
		driver.findElement(By.xpath("//a[text()='Shop']")).click();
		driver.findElement(By.xpath("//a[text()='Home']")).click();
		int slider = driver.findElements(By.xpath("//div[@class='n2-ss-slider-3']/div")).size();
		Assert.assertEquals(slider, 3);
	}

	@Test(priority = 2, groups= {"sanity"}) // Home page with three Arrivals only
	public void TC_002() {
		TC_001();
		int arrival = driver
				.findElements(
						By.xpath("//div[@class='themify_builder_sub_row clearfix gutter-default   sub_row_1-0-2']/div"))
				.size();
		Assert.assertEquals(arrival, 3);
	}

	@Test(priority = 3, groups= {"regression"}) // Home page - Images in Arrivals should navigate
	public void TC_003() {
		TC_002();
		driver.findElement(By.xpath("//div[@id='text-22-sub_row_1-0-2-2-0']")).click();
		driver.findElement(By.xpath("//button[text()='Add to basket']")).click();
		boolean basket = driver.findElement(By.xpath("//div[@class='woocommerce-message']")).getText()
				.contains("added to your basket");
		Assert.assertTrue(basket);
	}

	@Test(priority = 4,groups= {"sanity"}) // Home page - Arrivals-Images-Description
	public void TC_004() {
		TC_003();
		boolean desc = driver.findElement(By.xpath("//div[@id='tab-description']//p")).getText().contains(
				"It would seem that everything that needs to " + "be written about JavaScript has been written");

		Assert.assertTrue(desc);
	}

	@Test(priority = 5) // Home page - Arrivals-Images-Reviews
	public void TC_005() {
		TC_003();
		driver.findElement(By.xpath("//li[@class='reviews_tab']")).click();
		String review = driver.findElement(By.xpath("//h2[@class='woocommerce-Reviews-title']")).getText();
		Assert.assertEquals(review, "Reviews");
	}

	@Test(priority = 6,groups= {"regression"})	//Home page - Arrivals-Images-Add to Basket
	public void TC_006() {
		TC_003();
		String item = driver.findElement(By.xpath("//li//a[@class='wpmenucart-contents']//span[1]")).getText();
		String price = driver.findElement(By.xpath("//li//a[@class='wpmenucart-contents']//span[2]")).getText();

		Assert.assertEquals(item, "1 Item");
		Assert.assertTrue(price.contains("350.00"));
	}
	
	@Test(priority = 7,groups= {"sanity","regression"})	//Home page - Arrivals-Add to Basket with more books
	public void TC_007(){
		TC_002();
		driver.findElement(By.xpath("//div[@id='text-22-sub_row_1-0-2-2-0']")).click();
		WebElement qty = driver.findElement(By.name("quantity"));
		qty.sendKeys("7050");
		String msg = qty.getAttribute("validationMessage");
		//System.out.println(msg);
		String acqty = driver.findElement(By.xpath("//p[@class='stock in-stock']")).getText();
		String qtyact = acqty.substring(0,4);
		//System.out.println(qtyact);
		String expmsg = "Value must be less than or equal to "+qtyact+".";
		Assert.assertEquals(msg, expmsg);				
	}

	@Test(priority = 8)	//Home-Arrivals-Add to Basket-Items
	public void TC_008() {
		TC_006();
		driver.findElement(By.xpath("//li//a[@class='wpmenucart-contents']")).click();
		boolean checkout = driver.findElement(By.xpath("//a[contains(text(),'Proceed')]")).isDisplayed();
		Assert.assertTrue(checkout);		
	}
	
	@Test(priority=9,groups= {"sanity"})
	public void TC_009() throws InterruptedException{
		TC_008();
		String finalPriceAct = driver.findElement(By.xpath("//strong//span[@class='woocommerce-Price-amount amount']")).getText();
		String finalPrice = finalPriceAct.substring(1);
		double price = Double.parseDouble(finalPrice);
		driver.findElement(By.name("coupon_code")).sendKeys("krishnasakinala");
		driver.findElement(By.name("apply_coupon")).click();
		Thread.sleep(2000);
		
		String DiscPriceAct = driver.findElement(By.xpath("//strong//span[@class='woocommerce-Price-amount amount']")).getText();
		String DiscPrice = DiscPriceAct.substring(1);
		double discPrice = Double.parseDouble(DiscPrice);
		
		double discountPrice = price - 50;
		
		Assert.assertEquals(discPrice, discountPrice);		
	}
	
	@Test(priority=11)
	public void TC_011() throws InterruptedException {
		TC_008();
		driver.findElement(By.xpath("//a[@class='remove']")).click();
		String removemsg = driver.findElement(By.xpath("//div[@class='woocommerce-message']")).getText();
		Assert.assertTrue(removemsg.contains("Mastering JavaScript removed"));
	}
	
	@Test(priority=12)
	public void TC_012() throws InterruptedException, ParseException {
		TC_008();
		
		int qty = 5;
		
		String pr = driver.findElement(By.xpath("//td[@class='product-price']//span[@class='woocommerce-Price-amount amount']")).getText();
		pr=pr.substring(1);
		double price  = Double.parseDouble(pr);		
		double totalActual= price*qty;
		
		driver.findElement(By.xpath("//input[@class='input-text qty text']")).clear();
		driver.findElement(By.xpath("//input[@class='input-text qty text']")).sendKeys(Integer.toString(qty));
		driver.findElement(By.name("update_cart")).click();Thread.sleep(2000);
		
		String tot = driver.findElement(By.xpath("//td[@class='product-subtotal']//span[@class='woocommerce-Price-amount amount']")).getText();
		tot=tot.substring(1);
		tot = tot.replaceAll(",", "");
		double total = Double.parseDouble(tot);
				
		Assert.assertEquals(totalActual, total);				
	}	

	
}
