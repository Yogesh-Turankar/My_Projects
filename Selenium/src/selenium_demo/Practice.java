package selenium_demo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Practice {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\Web Driver\\chromedriver.exe");
		WebDriver driver =new ChromeDriver();
		driver.get("http://demo.automationtesting.in/Register.html");
		driver.manage().window().maximize();
		
		WebElement skill=driver.findElement(By.id("Skills"));
		Select s=new Select(skill);
		List<WebElement> se=s.getOptions();
		System.out.println(se.size());
		
		for(WebElement list:se) {
			String element=list.getText();
			System.out.println(element);
			Thread.sleep(1000);
		}
		}
		
	}


