package selenium_demo;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Open_Link_in_New_Tab {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\Web Driver\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.tutorialspoint.com/about/about_careers.htm");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		String click1=Keys.chord(Keys.CONTROL,Keys.ENTER);	// Keys.Chord string-used to simulate pressing many keys at once.
		driver.findElement(By.xpath("//*[text()='Terms of Use']")).sendKeys(click1);	//send string click1 in sendkeys.
		Thread.sleep(5000);
		driver.findElement(By.xpath("/html/body/footer/div/ul/li[4]/a")).sendKeys(Keys.chord(Keys.CONTROL, Keys.ENTER));
				
		Set<String> s=driver.getWindowHandles();
		Iterator<String> it=s.iterator();
		String w1st=it.next();
		String w2nd=it.next();
		String w3rd=it.next();
		driver.switchTo().window(w1st);
		Thread.sleep(2000);
		driver.switchTo().window(w2nd);
		Thread.sleep(2000);
		driver.switchTo().window(w3rd);
		
	}

}
