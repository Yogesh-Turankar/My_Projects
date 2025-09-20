package practice;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Amazon {

	public static void main(String[] args) throws Exception {
		
		Amazon amz= new Amazon();
		amz.boat_earphones();
		}
	
	public void place_order() throws Exception {
		System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\Web Driver\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(15, TimeUnit.SECONDS);
		driver.get("https://www.amazon.in");
		
		WebElement ctry=driver.findElement(By.xpath("//span[@class='icp-nav-flag icp-nav-flag-in']"));
		Actions as=new Actions(driver);
		as.moveToElement(ctry).build().perform();
		as.moveByOffset(0, 250).build().perform();
		
		
		//amazon signin
		driver.findElement(By.xpath("//span[contains(text(),'Hello, Sign in')]")).click();
		driver.findElement(By.id("ap_email")).clear();
		driver.findElement(By.id("ap_email")).sendKeys("9765395447");
		driver.findElement(By.id("continue")).click();
		driver.findElement(By.id("ap_password")).clear();
		driver.findElement(By.id("ap_password")).sendKeys("yogesh1123");
		driver.findElement(By.id("signInSubmit")).click();
				
		//product search
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("boat earphones");Thread.sleep(2000);
		Actions action=new Actions(driver);
		action.sendKeys(Keys.ARROW_DOWN).build().perform();
		action.sendKeys(Keys.ARROW_DOWN).build().perform();
		action.sendKeys(Keys.ENTER).build().perform();
						
		//product select
		JavascriptExecutor  js= (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,200)");
		driver.findElement(By.xpath("(//span[contains(text(),'boAt Bassheads 100')])[position()=2]")).click();
		
		
		//switch window
		Set<String> window=driver.getWindowHandles();
		Iterator<String> it=window.iterator();
		String W1st=it.next();
		String W2nd=it.next();
		driver.switchTo().window(W2nd);
		
		//buy now
		driver.findElement(By.id("buy-now-button")).click();
		
		try {
			driver.findElement(By.id("ap_password")).clear();
			driver.findElement(By.id("ap_password")).sendKeys("yogesh1123");
			driver.findElement(By.id("signInSubmit")).click();
		}catch(Exception e) {
			System.out.println("Again Sign in not necesarry");
		}
		
		//address select
		driver.findElement(By.xpath("//*[@id=\"address-book-entry-0\"]/div[2]/span/a")).click();
		
		//CVV enter
		driver.findElement(By.xpath("(//div[contains(text(),'Enter CVV')]//child::input)[position()=1]")).sendKeys("512");
		
		//click continue
		driver.findElement(By.name("ppw-widgetEvent:SetPaymentPlanSelectContinueEvent")).click();
	}
	
	public void boat_earphones() throws Exception {
		System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\Web Driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		driver.manage().window().maximize();

		driver.get("http://www.amazon.in");
		String parent = driver.getWindowHandle();
		
		WebElement ctry=driver.findElement(By.xpath("//span[@class='icp-nav-flag icp-nav-flag-in']"));
		Actions as=new Actions(driver);
		as.moveToElement(ctry).build().perform();
		as.moveByOffset(0, 250).build().perform();
		
		
		//amazon signin
		driver.findElement(By.xpath("//span[contains(text(),'Hello, Sign in')]")).click();
		driver.findElement(By.id("ap_email")).clear();
		driver.findElement(By.id("ap_email")).sendKeys("9765395447");
		driver.findElement(By.id("continue")).click();
		driver.findElement(By.id("ap_password")).clear();
		driver.findElement(By.id("ap_password")).sendKeys("yogesh1123");
		driver.findElement(By.id("signInSubmit")).click();
				
		//product search
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("boat earphones");Thread.sleep(2000);
		Actions action=new Actions(driver);
		action.sendKeys(Keys.ARROW_DOWN).build().perform();
		action.sendKeys(Keys.ARROW_DOWN).build().perform();
		action.sendKeys(Keys.ENTER).build().perform();
		
		List<WebElement> list = driver.findElements(By.xpath("//h2//span[starts-with(text(),'boAt')]"));
		int count=0;
		for(int i=1;i<=list.size();i++) {
			WebElement boat = driver.findElement(By.xpath("(//h2//span[starts-with(text(),'boAt')])[position()="+i+"]"));
			boat.click();
			driver.switchTo().window(parent);
			count++;
		}
		System.out.println(count);
		driver.quit();
	}

}
