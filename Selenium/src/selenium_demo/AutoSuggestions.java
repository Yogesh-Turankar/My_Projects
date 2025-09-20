package selenium_demo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestions {

	public static void main(String[] args) throws Exception {
		
		System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\Web Driver\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("http://www.google.com");
		driver.manage().window().maximize();
		
		driver.findElement(By.name("q")).sendKeys("Selenium");
		List<WebElement> auto=driver.findElements(By.tagName("li"));
		System.out.println(auto.size());
		
		for(int i=0;i<auto.size();i++) {
			String abc=auto.get(i).getText();
			System.out.println(abc);
			Thread.sleep(1000);
		}

	}

}
