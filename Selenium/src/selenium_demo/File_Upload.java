package selenium_demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class File_Upload {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\Web Driver\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		driver.get("http://demo.guru99.com/test/upload");
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		WebElement upload=driver.findElement(By.name("uploadfile_0"));
		upload.sendKeys("F:\\DSS Infotech Oct Batch\\Notes\\Selenium\\15.File upload and download.docx");
		Thread.sleep(3000);
		driver.findElement(By.name("terms")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("submitbutton")).click();
		Thread.sleep(3000);
		driver.navigate().to("https://chromedriver.storage.googleapis.com/index.html?path=2.10/");//download
		Thread.sleep(3000);
		driver.findElement(By.linkText("chromedriver_win32.zip")).click();//download		
		
	}

}
