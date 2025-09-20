package selenium_demo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Open_New_Page_in_New_Window {

	public static void main(String[] args) throws Exception {
		System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\Web Driver\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("http://www.google.com");driver.manage().window().maximize();
		driver.switchTo().newWindow(WindowType.TAB);		//open new tab
		driver.get("http://www.facebook.com");driver.manage().window().maximize();
		driver.switchTo().newWindow(WindowType.WINDOW);		//open new window
		driver.get("http://www.flipkart.com");driver.manage().window().maximize();				
		
		Set<String> windows=driver.getWindowHandles();
		Iterator<String>tabs=windows.iterator();
		String w1st=tabs.next();
		String w2nd=tabs.next();
		String w3rd=tabs.next();
		Thread.sleep(3000);
		
		driver.switchTo().window(w1st);Thread.sleep(3000);
		System.out.println(driver.getCurrentUrl()+" : "+driver.getTitle());
		WebElement google=driver.findElement(By.name("q"));
		google.sendKeys("Selenium");
		google.sendKeys(Keys.ENTER);
		Thread.sleep(3000);
		driver.close();
		
		driver.switchTo().window(w2nd);Thread.sleep(3000);
		System.out.println(driver.getCurrentUrl()+" : "+driver.getTitle());
		driver.findElement(By.id("email")).sendKeys("Yogesh");
		driver.findElement(By.id("pass")).sendKeys("1234567");
		driver.findElement(By.name("login")).click();
		Thread.sleep(3000);
		driver.close();
		
		
		driver.switchTo().window(w3rd);
		System.out.println(driver.getCurrentUrl()+" : "+driver.getTitle());
		driver.findElement(By.xpath("/html/body/div[2]/div/div/button")).click();
		driver.findElement(By.name("q")).sendKeys("Headphones");
		Thread.sleep(3000);
		driver.close();
		
//		ArrayList<String> wnd = new ArrayList<>(driver.getWindowHandles());
//		driver.switchTo().window(wnd.get(0));
//		driver.switchTo().window(wnd.get(2));
//		System.out.println(wnd);
	}

}
