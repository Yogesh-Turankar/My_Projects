package selenium_demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Functions_of_Webelements {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\Web Driver\\chromedriver.exe");
		WebDriver f=new ChromeDriver();
		f.get("https://www.google.com/");
		f.manage().window().maximize();
		String abc=f.findElement(By.tagName("a")).getText();
		System.out.println(abc);
		
		Boolean pqr=f.findElement(By.linkText("Images")).isEnabled();
		System.out.println(pqr);
		
		f.get("https://www.ironspider.ca/forms/checkradio.htm");
		WebElement abc1 =f.findElement(By.xpath("/html/body/div[1]/div[3]/div[1]/blockquote[1]/form/input[2]"));
		abc1.click();
		boolean xyz = abc1.isSelected();
		System.out.println(xyz);			//true
		abc1.click();						//unclick
		boolean a1=abc1.isSelected();
		System.out.println(a1);				//false
		
		f.get("https://itera-qa.azurewebsites.net/home/automation");
		WebElement abc2=f.findElement(By.xpath("/html/body/div/div[3]/div[2]/div[4]/label/input"));
		boolean pqr1=abc2.isSelected();
		System.out.println(pqr1);
		abc2.click();
		boolean pqr2=abc2.isSelected();
		System.out.println(pqr2);

	}

}
