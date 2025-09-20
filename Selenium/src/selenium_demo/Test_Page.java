package selenium_demo;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Test_Page {

	public static void main(String[] args) throws InterruptedException, IOException {
		
		System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\Web Driver\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://itera-qa.azurewebsites.net/home/automation");
		driver.manage().window().maximize();
		
		driver.findElement(By.id("name")).sendKeys("Yogesh");
		driver.findElement(By.id("phone")).sendKeys("7029364219");
		driver.findElement(By.id("email")).sendKeys("yrt3310@hotmail.com");
		driver.findElement(By.id("password")).sendKeys("12345");
		driver.findElement(By.id("address")).sendKeys("Pimpri, Pune");
		Thread.sleep(2000);
		driver.findElement(By.name("submit")).click();
		driver.findElement(By.id("male")).click();
		driver.findElement(By.id("monday")).click();
		
		WebElement a=driver.findElement(By.xpath("/html/body/div/div[4]/div[2]/div/select"));
		Select s=new Select(a);
		s.selectByVisibleText("Italy");
		
		driver.findElement(By.xpath("//label[contains(text(),'3 years')]")).click();
		driver.findElement(By.xpath("//label[contains(text(),'Selenium Webdriver')]")).click();
		
		File image=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File loc=new File("F:\\DSS Infotech Oct Batch\\Practice\\Screenshots\\13.bmp");
		FileUtils.copyFile(image, loc);		
				
	}

}
