package practice;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class Demo {

	public static void main(String[] args) throws IOException, Throwable {
			
		System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\Web Driver\\chromedriver.exe");
				
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://techcanvass.com/Examples/multi-select.html");
		
		WebElement a  = driver.findElement(By.xpath("/html/body/div/form/fieldset/select"));

		Select s = new Select(a);

		List<WebElement> b = s.getOptions();
		int c =b.size();//6
		System.out.println(c);
		
		for (WebElement webElement : b) {
			String d=webElement.getText();
			System.out.println(d);
		}
				
		}
		
	}


