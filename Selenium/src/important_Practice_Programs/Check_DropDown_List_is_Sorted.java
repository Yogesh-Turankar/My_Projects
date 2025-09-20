package important_Practice_Programs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Check_DropDown_List_is_Sorted {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\Web Driver\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://itera-qa.azurewebsites.net/home/automation");
		driver.manage().window().maximize();
		
		WebElement drpDown=driver.findElement(By.xpath("/html/body/div/div[4]/div[2]/div/select"));
		Select se=new Select(drpDown);
		
		ArrayList originallist=new ArrayList();
		ArrayList templist=new ArrayList();
		
		List<WebElement> options=se.getOptions();
		
		for(WebElement option:options) {
			originallist.add(option.getText());
			templist.add(option.getText());			
		}
		
		Collections.sort(templist);
		
		System.out.println(originallist);
		System.out.println(templist);
		
		if(originallist.equals(templist)) {
			System.out.println("Drop Down is sorted");
		}
		else {
			System.out.println("Drop Down is unsorted");
		}
		
		driver.quit();
	}

}
