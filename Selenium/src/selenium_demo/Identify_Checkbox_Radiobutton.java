package selenium_demo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Identify_Checkbox_Radiobutton {

	public static void main(String[] args) throws Exception {
		
		System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\Web Driver\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		driver.get("http://demo.guru99.com/test/radio.html");
		driver.manage().window().maximize();
		
		List<WebElement> checkbox=driver.findElements(By.name("webform"));
		System.out.println(checkbox.size());
		
		for(WebElement listbox:checkbox) {
			listbox.click();
			Thread.sleep(1000);
			
		}

	}

}
