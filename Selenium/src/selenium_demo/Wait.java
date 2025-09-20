package selenium_demo;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Wait {

	public static void main(String[] args) throws IOException {
		
		System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\Web Driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://chercher.tech/practice/explicit-wait-sample-selenium-webdriver");
//		driver.manage().timeouts().implicitlyWait(50, TimeUnit.SECONDS);
//		
//		driver.findElement(By.xpath("//button[@class='btn btn-primary'][1]")).click();
//		String a = driver.findElement(By.xpath("//h2[contains(text(),'Selenium')]")).getText();
//		System.out.println(a);
//		driver.close();
//		
//		driver.get("\"https://chercher.tech/practice/explicit-wait-sample-selenium-webdriver\"");

		WebDriverWait wait = new WebDriverWait(driver,50);
		driver.findElement(By.xpath("//button[@class='btn btn-primary'][1]")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[contains(text(),'Selenium')]")));
		String b = driver.findElement(By.xpath("//h2[contains(text(),'Selenium')]")).getText();
		System.out.println(b);
		driver.close();
		

		}
		
	}


