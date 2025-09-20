package TestNG;

import java.io.FileInputStream;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Data_Provider {		//DataProvider with data from  excel sheet.

	WebDriver driver;
	
	@DataProvider(name="TestData")
	public Object[][] dataProvider() throws Exception{
		FileInputStream excel=new FileInputStream("F:\\DSS Infotech Oct Batch\\Practice\\Login_Test_Data.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(excel);
				
		Object[][] data=new Object[2][2];
		data[0][0]=wb.getSheet("Sheet1").getRow(0).getCell(0).getStringCellValue();
		data[0][1]=wb.getSheet("Sheet1").getRow(0).getCell(1).getStringCellValue();
		data[1][0]=wb.getSheet("Sheet1").getRow(1).getCell(0).getStringCellValue();
		data[1][1]=wb.getSheet("Sheet1").getRow(1).getCell(1).getStringCellValue();
		
		return data;
	}
	
	@Test(dataProvider="TestData")
	public void login(String username, String password) {
		System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\Web Driver\\chromedriver.exe");
		driver=new ChromeDriver();
		driver.get("http://www.facebook.com");
		driver.manage().window().maximize();
		
		driver.findElement(By.id("email")).clear();
		driver.findElement(By.id("email")).sendKeys(username);
		driver.findElement(By.id("pass")).clear();
		driver.findElement(By.id("pass")).sendKeys(password);
		driver.findElement(By.name("login")).click();
		String forgot=driver.findElement(By.xpath("//*[@id=\"loginform\"]/div[2]/div[2]")).getText();
		System.out.println(forgot);
		
	}
}
