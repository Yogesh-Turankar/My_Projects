package selenium_demo;

import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Total_Number_of_Broken_Links {

	public static void main(String[] args) throws MalformedURLException{
		
		System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\Web Driver\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("http://www.deadlinkcity.com/");
		driver.manage().window().maximize();
		
		int validlinks=0;
		int brokenlinks=0;
		
		List<WebElement> links=driver.findElements(By.tagName("a"));
		
		for(WebElement element:links) {
			String url=element.getAttribute("href");
			
			URL link=new URL(url);
			
			try {
				HttpURLConnection httpcon=(HttpURLConnection) link.openConnection();
				httpcon.setConnectTimeout(3000);
				httpcon.connect();
				
				if(httpcon.getResponseCode()<400) {
					System.out.println(url+" is a valid link");
					validlinks++;
				}
				else {
					System.out.println(url+" is a broken link");
					brokenlinks++;
				}
				
			}catch(Exception e) {
				
			}
			
		}
		System.out.println("Total valid links: "+validlinks);
		System.out.println("Total broken links: "+brokenlinks);
		
		
		}
	}


