package Failed_TaseCase_Screenshot;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;


public class Facebookscrshot extends Screenshot {
		
  @BeforeSuite
  public void Openbrowser() {
	  System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\Web Driver\\chromedriver.exe");
		driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();		
  }
  
  @Test
  public void checkurl() {
	  String actualtitle = driver.getTitle();
	  String expectedtitle="Google1";
	  Assert.assertEquals(expectedtitle, actualtitle);
	  System.out.println("Title verified");
  }
  @Test
  public void login() {
	  driver.findElement(By.linkText("Gmail")).click();
	  String actualtitle=driver.getTitle();
	  String expectedtitle="Gmail: Free, Private & Secure Email | Google Workspace1";
	  Assert.assertEquals(actualtitle, expectedtitle);
	  System.out.println("Title Verified");
	  
  }
}
