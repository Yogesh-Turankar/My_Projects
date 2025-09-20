package important_Practice_Programs;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePicker {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\Web Driver\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.hyrtutorials.com/p/calendar-practice.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		
		String exptDate="10-December-2024";
		String edate=exptDate.split("-")[0];
		String emonth=exptDate.split("-")[1];
		String eyear=exptDate.split("-")[2];
				
		System.out.println(edate+"-"+emonth+"-"+eyear);
		
		driver.findElement(By.xpath("//img[@class='ui-datepicker-trigger']")).click();
		
		String cmonth=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText().trim();
		String cyear=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText().trim();
		
		System.out.println(cmonth+"-"+cyear);
		
		WebElement next;
		
		while(true ) {
			next=driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']"));	
			next.click();
			cmonth=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText().trim();
			cyear=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText().trim();
			if(cmonth.equalsIgnoreCase(emonth) && cyear.equalsIgnoreCase(eyear)){
				driver.findElement(By.xpath("//a[text()="+edate+"]")).click();
				break;
			}
		}		

	}

}
