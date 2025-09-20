package selenium_demo;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Point;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Facebook_Signup {

	public static void main(String[] args) throws InterruptedException, IOException {
		
		System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\Web Driver\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
		driver.manage().window().maximize();
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		Thread.sleep(2000);
		
		Point p=new Point(100,100);
		driver.manage().window().setPosition(p);
		Thread.sleep(2000);
		
		Dimension d=new Dimension(300,700);
		driver.manage().window().setSize(d);
		Thread.sleep(2000);
		
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("/html/body/div[1]/div[2]/div[1]/div/div/div/div[2]/div/div[1]/form/div[5]/a")).click();
		Thread.sleep(1000);
		driver.findElement(By.name("firstname")).sendKeys("Yogesh");
		driver.findElement(By.name("lastname")).sendKeys("Turankar");
		driver.findElement(By.name("reg_email__")).sendKeys("7028364219");
		driver.findElement(By.id("password_step_input")).sendKeys("123456");
		
		WebElement date=driver.findElement(By.xpath("/html/body/div[3]/div[2]/div/div/div[2]/div/div/div[1]/form/div[1]/div[5]/div[2]/span/span/select[1]"));
		Select s=new Select(date);
		s.selectByVisibleText("24");
		WebElement b=s.getFirstSelectedOption();
		String c=b.getText();
		System.out.println(c);
		
		WebElement month=driver.findElement(By.id("month"));
		Select s1=new Select(month);
		s1.selectByIndex(6);
		List<WebElement> l=s1.getOptions();
		int c1=l.size();
		System.out.println(c1);
		for(int i=0;i<c1;i++) {
			String d1=l.get(i).getText();
			System.out.println(d1);
		}
		
		WebElement year=driver.findElement(By.name("birthday_year"));
		Select s2=new Select(year);
		s2.selectByValue("1991");		
		WebElement b2=s2.getFirstSelectedOption();
		String c2=b2.getText();
		System.out.println(c2);
		
		driver.findElement(By.xpath("/html/body/div[3]/div[2]/div/div/div[2]/div/div/div[1]/form/div[1]/div[7]/span/span[1]/input")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/div[3]/div[2]/div/div/div[2]/div/div/div[1]/form/div[1]/div[7]/span/span[2]/input")).click();
		
		File s3=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File d3=new File("F:\\DSS Infotech Oct Batch\\Practice\\Screenshots\\12.bmp");
		FileUtils.copyFile(s3, d3);
		
	}

}
