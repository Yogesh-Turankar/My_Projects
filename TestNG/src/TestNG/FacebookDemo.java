package TestNG;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class FacebookDemo {
	
	public WebDriver driver;
  
@BeforeSuite
public void setup() throws InterruptedException {
	System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\Web Driver\\chromedriver.exe");
	driver=new ChromeDriver();
	Thread.sleep(2000);
	System.out.println("Setup process is complete");
}

@BeforeTest
public void profilesetup() {
	driver.manage().window().maximize();
	System.out.println("The profile setup process is complete");
}

@BeforeClass
public void appsetup() {
	driver.get("http://www.facebook.com");
	System.out.println("The app setup process is complete");
}

@BeforeMethod
public void login() {
	driver.findElement(By.name("email")).sendKeys("8329080292");
	driver.findElement(By.name("pass")).sendKeys("Sandip@123");
	driver.findElement(By.name("login")).click();
	System.out.println("The login process on facebook is complete");
}


@Test
public void testcurrenturl() {
	String currenturl=driver.getCurrentUrl();
	Assert.assertEquals(currenturl, "https://www.facebook.com/");
	System.out.println("The URL validation is complete");
}

@AfterMethod
public void screenshot(ITestResult result) throws IOException {
	if(ITestResult.FAILURE==result.getStatus()) {
	File a=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	File s=new File("F:/DSS Infotech Oct Batch/Practice/Screenshots/"+"facebook"+".png");
	FileUtils.copyFile(a, s);
	}
}

@AfterClass
public void closeup() {
	driver.close();
	System.out.println("The closeup process is complete");
}

@AfterTest
public void reportready() {
	System.out.println("Report is ready to be shared with screenshots");
}

@AfterSuite
public void cleanup() {
	System.out.println("All cleanup activity is complete");
}

}
