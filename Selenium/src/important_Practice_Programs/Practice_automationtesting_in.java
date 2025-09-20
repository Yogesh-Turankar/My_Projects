package important_Practice_Programs;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import junit.framework.Assert;

public class Practice_automationtesting_in {	//Verify 3 new arrivals by clicking on them

	public static void main(String[] args) throws InterruptedException, IOException {
		System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\Web Driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		driver.manage().window().maximize();

		driver.get("http://practice.automationtesting.in/");
		List<WebElement> New = driver.findElements(By.xpath("//div[@class='themify_builder_sub_row clearfix gutter-default   sub_row_1-0-2']/div"));
		ArrayList<String> c1=new ArrayList<>();		
		
		
		for(int i=0;i<New.size();i++) {
			c1.add(New.get(i).getAttribute("class"));
		}
		
		for(int i=0;i<New.size();i++) {
			String name1=driver.findElement(By.xpath("//div[@class='"+c1.get(i)+"']//h3")).getText();
			//System.out.println(name1);
			driver.findElement(By.xpath("//div[@class='"+c1.get(i)+"']")).click();
			String name2=driver.findElement(By.xpath("//h1[@class='product_title entry-title']")).getText();
			Assert.assertEquals(name1, name2);
			System.out.println("Test Pass");
			driver.navigate().back();
		}
		
		driver.close();

	}

}
