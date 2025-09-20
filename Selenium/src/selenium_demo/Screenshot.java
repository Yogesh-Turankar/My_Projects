package selenium_demo;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Screenshot {

	public static void main(String[] args) throws IOException {
		
		System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\Web Driver\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		
//		File a=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//		File s=new File("F:\\DSS Infotech Oct Batch\\Practice\\Screenshots\\"+"16"+".bmp");
//		FileUtils.copyFile(a, s);
		
		String location="D:/11.png";
		TakesScreenshot scr=(TakesScreenshot)driver;
		File scr1=scr.getScreenshotAs(OutputType.FILE);
		File scr2=new File(location);
		FileUtils.copyFile(scr1, scr2);
	}

}
