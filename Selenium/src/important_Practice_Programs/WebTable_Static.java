package important_Practice_Programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTable_Static {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\Web Driver\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/web-table-element.php");
		driver.manage().window().maximize();

		// Number of rows
		int rows = driver.findElements(By.xpath("//table[@class='dataTable']//tbody/tr")).size();
		System.out.println("Total number of rows is " + rows);

		// Number of columns
		int columns = driver.findElements(By.xpath("//table[@class='dataTable']//thead/tr/th")).size();
		System.out.println("Total number of columns is " + columns);

		// Retrieve Specific row/column data
		String ColumnData = driver.findElement(By.xpath("//table[@class='dataTable']//tr[3]/td[1]")).getText();
		System.out.println(ColumnData);

		// Retrieve all data from table
		for (int i = 1; i <= rows; i++) {
			for (int j = 1; j <= columns; j++) {
				String data = driver.findElement(By.xpath("//table[@class='dataTable']//tr[" + i + "]/td[" + j + "]"))
						.getText();
				System.out.print(data + "  ");
			}
			System.out.println();
		}
		driver.quit();
	}

}
