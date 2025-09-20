package important_Practice_Programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class WebTable_Dynamic {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\Web Driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.opencart.com/admin/");
		driver.manage().window().maximize();
		
		//Login
		driver.findElement(By.id("input-username")).clear();
		driver.findElement(By.id("input-username")).sendKeys("demo");
		driver.findElement(By.id("input-password")).clear();
		driver.findElement(By.id("input-password")).sendKeys("demo");
		driver.findElement(By.xpath("//button[@class='btn btn-primary']")).click();
		
		//Click Sales & Order
		driver.findElement(By.xpath("//li[@id='menu-sale']")).click();
		driver.findElement(By.xpath("//a[text()='Orders']")).click();
		
		//Find total number of pages
		String text = driver.findElement(By.xpath("//div[@class='col-sm-6 text-right']")).getText();
		String page = text.substring(text.indexOf("(")+1, text.indexOf("Pages")-1);
		int totalPages = Integer.parseInt(page);
		System.out.println("Total number of pages are "+totalPages);
		
		//Total number of rows on each page
		for (int i = 1; i <= 5; i++) {
			WebElement actPage = driver.findElement(By.xpath("//ul[@class='pagination']//li/span"));
			actPage.click();
			String actPageNo=actPage.getText();
						
			int rows = driver.findElements(By.xpath("//table[@class='table table-bordered table-hover']/tbody/tr")).size();
			System.out.println("Total rows on page "+actPageNo+" are "+rows);
			
			for (int j = 1; j <= rows; j++) {
				String orderID = driver.findElement(By.xpath("//table[@class='table table-bordered table-hover']//tbody//tr["+j+"]/td[2]")).getText();
				String Customer = driver.findElement(By.xpath("//table[@class='table table-bordered table-hover']//tbody//tr["+j+"]/td[3]")).getText();
				String Status = driver.findElement(By.xpath("//table[@class='table table-bordered table-hover']//tbody//tr["+j+"]/td[4]")).getText();
				String Total = driver.findElement(By.xpath("//table[@class='table table-bordered table-hover']//tbody//tr["+j+"]/td[5]")).getText();
								
				System.out.println(orderID+"	"+Customer+"	"+Status+"	"+Total);
			}			
			
			String pageNo=Integer.toString(i+1);
			driver.findElement(By.xpath("//ul[@class='pagination']//li/a[text()='"+pageNo+"']")).click();
		}

	}

}
