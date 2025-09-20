package facebook_login_Verify;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;



public class Login {
	
	WebDriver driver;
	
	@BeforeClass
	public void OpenBrowser() {
		System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\Web Driver\\chromedriver.exe");
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");			
	}	
	
	@Test(priority=1)
	public void VerifyPage() {		//To verify facebook is opened.
		String ExpTitle="Facebook – log in or sign up";
		String ActTitle=driver.getTitle();		
		Assert.assertEquals(ExpTitle, ActTitle);		
	}
	
	@Test(dataProvider="data", dataProviderClass=Data_Provider.class, priority=2)	//To access dataprovider from different class, make dataprovider method static and in Test class provide dataprovider class.
	public void VerifyLogin(String username, String pwd, String datatype) throws Exception {	//To verify login is successful with valid & invalid data.
		driver.manage().deleteAllCookies();
		driver.findElement(By.name("email")).clear();
		driver.findElement(By.name("email")).sendKeys(username);
		driver.findElement(By.name("pass")).clear();
		driver.findElement(By.name("pass")).sendKeys(pwd);
		driver.findElement(By.name("login")).click();Thread.sleep(3000);
		String ExpTitle="Facebook";
		String ActTitle=driver.getTitle();
						
		if(datatype.equalsIgnoreCase("valid")) {			
			if(ExpTitle.equalsIgnoreCase(ActTitle)) {
				driver.findElement(By.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[4]/div[1]/span[1]/div[1]/div[1]")).click();	//logout
				driver.findElement(By.xpath("//span[contains(text(),'Log Out')]")).click();		//logout
				Assert.assertTrue(true);				
			}
			else {
				Assert.assertTrue(false);
			}
		}
		else if(datatype.equalsIgnoreCase("invalid")) {
			if(ExpTitle.equalsIgnoreCase(ActTitle)) {
				driver.findElement(By.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[4]/div[1]/span[1]/div[1]/div[1]")).click();	//logout
				driver.findElement(By.xpath("//span[contains(text(),'Log Out')]")).click();		//logout
				Assert.assertTrue(false);
			}
			else {
				Assert.assertTrue(true);
			}
		}
		
	}		
	
	
	
}
