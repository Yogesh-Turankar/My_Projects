package com.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.Utility.BaseClass;

public class Shop extends BaseClass {

	@Test
	public void TC_001() {
		driver.findElement(By.xpath("//a[text()='Shop']")).click();
		Actions ac = new Actions(driver);
		WebElement drag = driver
				.findElement(By.xpath("//span[@class='ui-slider-handle ui-state-default ui-corner-all'][2]"));

		while (true) {
			ac.dragAndDropBy(drag, -1, 0).build().perform();
			String price1 = driver.findElement(By.xpath("//span[@class='to']")).getText();
			String price2 = price1.replaceAll("\\W", "");
			int price = Integer.parseInt(price2);
			if (price == 450) {
				driver.findElement(By.xpath("//button[@class='button']")).click();
				break;
			}
		}

		List<WebElement> price1 = driver
				.findElements(By.xpath("//span[@class='price']/span[@class='woocommerce-Price-amount amount']"));
		for (WebElement price2 : price1) {
			String price3 = price2.getText();
			String price4 = price3.substring(1);
			double price = Double.parseDouble(price4);

			if (price <= 450) {
				Assert.assertTrue(true);
			} else {
				Assert.assertTrue(false);
			}
		}

		List<WebElement> price2 = driver.findElements(By.xpath("//span[@class='price']//ins"));

		for (WebElement price3 : price2) {
			String price4 = price3.getText();
			String price5 = price4.substring(1);
			double price = Double.parseDouble(price5);

			if (price <= 450) {
				Assert.assertTrue(true);
			} else {
				Assert.assertTrue(false);
			}
		}
	}

	@Test
	public void TC_002() {
		driver.findElement(By.xpath("//a[text()='Shop']")).click();
		List<WebElement> list = driver.findElements(By.xpath("//ul[@class='products masonry-done']//li"));
		ArrayList<String> list1 = new ArrayList<String>();

		for (int i = 0; i < list.size(); i++) {
			list1.add(list.get(i).getAttribute("class"));
		}

		for (int i = 0; i < list1.size(); i++) {
			String heading1 = driver.findElement(By.xpath("//li[@class='" + list1.get(i) + "']//h3")).getText();
			driver.findElement(By.xpath("//li[@class='" + list1.get(i) + "']//img")).click();
			String name2 = driver.findElement(By.xpath("//h1")).getText();
			System.out.println(name2);

			if (heading1.equals(name2)) {
				Assert.assertTrue(true);
			} else {
				Assert.assertTrue(false);
			}
			driver.navigate().back();

		}
	}

	@Test
	public void TC_003() {
		driver.findElement(By.xpath("//a[text()='Shop']")).click();
		driver.findElement(By.xpath("//li//a[contains(text(),'JavaScript')]")).click();
		ArrayList<WebElement> list = new ArrayList<WebElement>(driver.findElements(By.xpath("//h3")));

		for (WebElement element : list) {
			String name = element.getText();
			if (name.contains("JavaScript") || name.contains("JS")) {
				Assert.assertTrue(true);
			} else {
				Assert.assertTrue(false);
			}
		}
	}

	@Test
	public void TC_004() {
		driver.findElement(By.xpath("//a[text()='Shop']")).click();
		WebElement drpdown = driver.findElement(By.xpath("//select[@name='orderby']"));
		Select s = new Select(drpdown);

		s.selectByValue("popularity");
		ArrayList<WebElement> list = new ArrayList<WebElement>(driver.findElements(By.xpath("//h3")));

		String name = list.get(0).getText();
		if (name.equals("Selenium Ruby")) {
			Assert.assertTrue(true);
		} else {
			Assert.assertTrue(false);
		}

	}

	@Test(timeOut = 10000)	//Sorting by Newness
	public void TC_005() {
		driver.findElement(By.xpath("//a[text()='Shop']")).click();
		WebElement sortby = driver.findElement(By.name("orderby"));
		Select sc = new Select(sortby);
		sc.selectByVisibleText("Sort by newness");
		List<WebElement> books = driver.findElements(By.xpath("//a[@class='woocommerce-LoopProduct-link']//h3"));

		String[] actualBooks = { "HTML5 WebApp Develpment", "HTML5 Forms", "JS Data Structures and Algorithm",
				"Functional Programming in JS", "Android Quick Start Guide", "Mastering JavaScript", "Thinking in HTML",
				"Selenium Ruby" };		
		String[] bookNames = new String[books.size()];

		for (int i = 0; i < bookNames.length; i++) {
			bookNames[i] = books.get(i).getText();
		}
		Arrays.sort(actualBooks);
		Arrays.sort(bookNames);

		if (Arrays.toString(actualBooks).equals(Arrays.toString(bookNames))) {
			Assert.assertTrue(true);
		} else {
			Assert.assertTrue(false);
		}
	}
	
	@Test
	public void TC_010() {
		driver.findElement(By.xpath("//a[text()='Shop']")).click();
		
		String bookName=driver.findElement(By.xpath("//ul[@class='products masonry-done']/li[1]//a[1]//h3")).getText();
		WebElement addToBasket = driver.findElement(By.xpath("//ul[@class='products masonry-done']/li[1]//a[2]"));
		addToBasket.click();
		WebElement basket = driver.findElement(By.xpath("//a[@class='wpmenucart-contents']"));
		basket.click();
		
		
		WebElement subtotal1=driver.findElement(By.xpath("//table[@class='shop_table shop_table_responsive']//tr[1]//td"));
		String subtotal2=subtotal1.getText().substring(1);
		double subTotal = Double.parseDouble(subtotal2);
		
		WebElement total1=driver.findElement(By.xpath("//table[@class='shop_table shop_table_responsive']//tr[3]//td"));
		String total2=total1.getText().substring(1);
		double total=Double.parseDouble(total2);
		
		if(total>subTotal) {
			Assert.assertTrue(true);
		}else {
			Assert.assertTrue(false);
		}
		
		WebElement btnCheckout =driver.findElement(By.xpath("//a[@class='checkout-button button alt wc-forward']"));
		btnCheckout.click();
		WebElement firstname = driver.findElement(By.name("billing_first_name"));
		firstname.sendKeys("Sanjay");
		WebElement lastname = driver.findElement(By.name("billing_last_name"));
		lastname.sendKeys("Patil");
		WebElement email = driver.findElement(By.name("billing_email"));
		email.sendKeys("sanjayp@gmail.com");
		WebElement phone = driver.findElement(By.name("billing_phone"));
		phone.sendKeys("9860544219");
		WebElement country = driver.findElement(By.xpath("(//span[@class='select2-arrow'])[position()=1]"));
		country.click();
		WebElement countryIndia = driver.findElement(By.xpath("//div[@class='select2-result-label'][text()='India']"));
		countryIndia.click();
		WebElement address1 = driver.findElement(By.name("billing_address_1"));
		address1.sendKeys("Andheri East");
		WebElement address2 = driver.findElement(By.name("billing_address_2"));
		address2.sendKeys("Flat No.62");
		WebElement city = driver.findElement(By.name("billing_city"));
		city.sendKeys("Mumbai");
		WebElement state = driver.findElement(By.xpath("(//span[@class='select2-arrow'])[position()=2]"));
		state.click();
		WebElement stateMH = driver.findElement(By.xpath("//div[@class='select2-result-label'][text()='Maharashtra']"));
		stateMH.click();
		WebElement postalCode = driver.findElement(By.name("billing_postcode"));
		postalCode.sendKeys("441006");
		
		WebElement product = driver.findElement(By.xpath("//table//tr[@class='cart_item']//td[1]"));
		String productName = product.getText();
		if(productName.contains(bookName)) {
			Assert.assertTrue(true);
		}else {
			Assert.assertTrue(false);
		}
		
		WebElement checkOutTotal1 = driver.findElement(By.xpath("//table//tr[@class='order-total']//td[1]"));
		String checkOutTotal2 = checkOutTotal1.getText().substring(1);
		double checkOutTotal=Double.parseDouble(checkOutTotal2);
		Assert.assertEquals(checkOutTotal, total);
		
		WebElement COD = driver.findElement(By.id("payment_method_cod"));
		COD.click();
		WebElement placeOrder = driver.findElement(By.name("woocommerce_checkout_place_order"));
		placeOrder.click();
		
		boolean orderPlaced = driver.findElement(By.xpath("//p[@class='woocommerce-thankyou-order-received']")).isDisplayed();
		Assert.assertTrue(orderPlaced);
		
		String orderPlacedBook = driver.findElement(By.xpath("//table//td[@class='product-name']//a")).getText();
		if(orderPlacedBook.contains(bookName)) {
			Assert.assertTrue(true);
		}else {
			Assert.assertTrue(false);
		}
		
	}

}
