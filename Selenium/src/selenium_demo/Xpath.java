package selenium_demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\Web Driver\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("http://www.google.com");		//open google
		driver.manage().window().maximize();		//maximize window
		driver.findElement(By.xpath("//a[@class='gb_f']")).click();		//xpath by attributes, click gmail on top
		driver.findElement(By.xpath("//a[text()='For work']")).click();	//xpath by text, click For Work
		driver.navigate().back();
		driver.findElement(By.xpath("//a[contains(text(),'Sign')]")).click();	//xpath by contains, click on Sign in
		driver.navigate().back();
		driver.findElement(By.xpath("//span[@class='laptop-desktop-only'][1]")).click();	//xpath by index, click on Create an account
		Thread.sleep(2000);
		driver.navigate().back();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Learn more']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/header/div/div/div/a[3]/span[2]")).click();//Absolute xpath, click on Create an account
		
	}

}
