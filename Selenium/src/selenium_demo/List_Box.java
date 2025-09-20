package selenium_demo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class List_Box {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\Web Driver\\chromedriver.exe");
		WebDriver driver =new ChromeDriver();
		
		driver.get("https://techcanvass.com/Examples/multi-select.html");
		driver.manage().window().maximize();
		
		WebElement a=driver.findElement(By.tagName("select"));
		Select s=new Select(a);
		
		List<WebElement> b=s.getOptions();
		int c=b.size();
		System.out.println(c);
		
		for(int i=0;i<c;i++) {
			String d=b.get(i).getText();
			System.out.println(d);
		}
	}

}
