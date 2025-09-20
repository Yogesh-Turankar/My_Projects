package selenium_demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\Web Driver\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("http://www.google.com");
		driver.manage().window().maximize();
		driver.findElement(By.tagName("a")).click();	//by tagname
		driver.get("http://www.facebook.com");
		driver.findElement(By.id("email")).sendKeys("abc");		//by id
		driver.get("https://www.instagram.com");
		Thread.sleep(2000);
		driver.findElement(By.name("username")).sendKeys("abcd");		//by name
		driver.get("http://www.google.com");
		driver.findElement(By.className("gb_f")).click();		//by class name
		driver.get("http://www.google.com");
		driver.findElement(By.linkText("Images")).click();		//by linktext
		driver.get("http://www.google.com");
		driver.findElement(By.partialLinkText("Gma")).click();		//by partial linktext

	}

}
