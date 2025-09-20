package automation;

import java.io.File;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Point;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Demo_Automation_Testing {

	public static void main(String[] args) throws Exception {
		
		System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\Web Driver\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("http://demo.automationtesting.in/Register.html");	//form fillup
		
		Point p=new Point(100,100);
		driver.manage().window().setPosition(p);Thread.sleep(2000);
		Dimension d=new Dimension(300,700);
		driver.manage().window().setSize(d);Thread.sleep(2000);
		driver.manage().window().maximize();Thread.sleep(2000);
		
		driver.switchTo().newWindow(WindowType.TAB);		//slider
		driver.get("http://demo.automationtesting.in/Slider.html");
		
		driver.switchTo().newWindow(WindowType.TAB);		//checkbox, dropdown
		driver.get("https://itera-qa.azurewebsites.net/home/automation");
		
		driver.switchTo().newWindow(WindowType.TAB);		//iframes
		driver.get("https://www.globalsqa.com/demo-site/frames-and-windows/#iFrame");
		
		driver.switchTo().newWindow(WindowType.TAB);		//alert
		driver.get("http://demo.automationtesting.in/Alerts.html");
		
		driver.switchTo().newWindow(WindowType.TAB);		//scroll & screenshot
		driver.get("http://www.flipkart.com");
		
		driver.switchTo().newWindow(WindowType.TAB);		//fileupload
		driver.get("http://demo.guru99.com/test/upload/");
		
		driver.switchTo().newWindow(WindowType.TAB);		//actionclass
		driver.get("http://demo.automationtesting.in/");
		
		driver.switchTo().newWindow(WindowType.TAB);		//total links & deadlinks
		driver.get("http://www.deadlinkcity.com");
		
		Set<String> windows=driver.getWindowHandles();
		Iterator<String> it=windows.iterator();
		String w1st=it.next();
		String w2nd=it.next();
		String w3rd=it.next();
		String w4th=it.next();
		String w5th=it.next();
		String w6th=it.next();
		String w7th=it.next();
		String w8th=it.next();
		
		Thread.sleep(3000);
		
		//First page http://demo.automationtesting.in/Register.html
		driver.switchTo().window(w1st);
		driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[1]/div[1]/input")).sendKeys("Yogesh");
		
		driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[1]/div[2]/input")).sendKeys("Turankar");
		
		driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[2]/div/textarea")).sendKeys("Pimpri");
		
		driver.findElement(By.xpath("//*[@id=\"eid\"]/input")).sendKeys("yrt@gmail.com");
		
		driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[4]/div/input")).sendKeys("9765395446");
		
		driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[5]/div/label[1]/input")).click();
		
		driver.findElement(By.id("checkbox2")).click();
		
		driver.findElement(By.xpath("//*[@id=\"msdd\"]")).click();
		driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[7]/div/multi-select/div[2]/ul/li[8]/a")).click();
		driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[7]/div/multi-select/div[2]/ul/li[16]/a")).click();
		
		WebElement listbox2=driver.findElement(By.id("Skills"));		//skills
		Select s2=new Select(listbox2);
		s2.selectByValue("Java");
		WebElement t2=s2.getFirstSelectedOption();
		String text2=t2.getText();
		System.out.println(text2);
		
		driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[10]/div/span/span[1]/span/span[2]")).click();
		WebElement country=driver.findElement(By.xpath("/html/body/span/span/span[1]/input"));
		country.sendKeys("India");
		country.sendKeys(Keys.ENTER);
		
		WebElement listbox3=driver.findElement(By.id("yearbox"));
		Select s3=new Select(listbox3);
		s3.selectByValue("1995");
		WebElement t3=s3.getFirstSelectedOption();
		String text3=t3.getText();
		System.out.println(text3);
		
		WebElement listbox4=driver.findElement(By.xpath("//*[@id=\"basicBootstrapForm\"]/div[11]/div[2]/select"));
		Select s4=new Select(listbox4);
		s4.selectByValue("May");
		WebElement t4=s4.getFirstSelectedOption();
		String text4=t4.getText();
		System.out.println(text4);
		
		WebElement listbox5=driver.findElement(By.id("daybox"));
		Select s5=new Select(listbox5);
		s5.selectByValue("19");
		WebElement t5=s5.getFirstSelectedOption();
		String text5=t5.getText();
		System.out.println(text5);
		
		driver.findElement(By.id("firstpassword")).sendKeys("12345678");
		driver.findElement(By.id("secondpassword")).sendKeys("12345678");
		driver.findElement(By.id("submitbtn")).click();
		Thread.sleep(5000);
		
		//Second page http://demo.automationtesting.in/Slider.html
		driver.switchTo().window(w2nd);
		Actions a=new Actions(driver);
		a.dragAndDropBy(driver.findElement(By.xpath("//*[@id=\"slider\"]/a")), 300, 0).perform();
		Thread.sleep(3000);
		
		//Third page https://itera-qa.azurewebsites.net/home/automation
		driver.switchTo().window(w3rd);
		driver.findElement(By.id("male")).click();
		driver.findElement(By.id("monday")).click();
		driver.findElement(By.xpath("//label[text()='3 years']")).click();
		driver.findElement(By.xpath("//label[text()='TestNG']")).click();
		
		WebElement listbox6=driver.findElement(By.xpath("/html/body/div/div[4]/div[2]/div/select"));
		Select s6=new Select(listbox6);
		s6.selectByIndex(6);
		WebElement t6=s6.getFirstSelectedOption();
		String text6=t6.getText();
		System.out.println(text6);
		List<WebElement> alloptions=s6.getOptions();
		System.out.println(alloptions.size());
		for(WebElement options:alloptions) {
			String countries=options.getText();
			System.out.println(countries);
		}
		Thread.sleep(3000);
		
//		Fourth page https://www.globalsqa.com/demo-site/frames-and-windows/#iFrame
//		driver.switchTo().window(w4th);
//		WebElement sel=driver.findElement(By.xpath("//iframe[contains(text(),'<br />')]"));
//		Actions a1=new Actions(driver);
//		a1.moveToElement(sel).perform();
//		a1.click().perform();
		
		//Fifth page http://demo.automationtesting.in/Alerts.html
		driver.switchTo().window(w5th);
		driver.findElement(By.xpath("//button[@class='btn btn-danger']")).click();
		Thread.sleep(3000);
		driver.switchTo().alert().accept();Thread.sleep(3000);
		
		driver.findElement(By.xpath("//a[@href='#CancelTab']")).click();
		driver.findElement(By.xpath("//button[@class='btn btn-primary']")).click();
		Thread.sleep(3000);
		driver.switchTo().alert().dismiss();
		
		driver.findElement(By.xpath("//a[@href='#Textbox']")).click();
		driver.findElement(By.xpath("//button[@class='btn btn-info']")).click();
		driver.switchTo().alert().sendKeys("Yogesh");
		Thread.sleep(3000);
		driver.switchTo().alert().accept();
		Thread.sleep(3000);
		
		//Sixth page http://www.flipkart.com
		driver.switchTo().window(w6th);
		try {
		driver.findElement(By.xpath("/html/body/div[2]/div/div/button")).click();
		}catch(Exception e) {
			
		}
		Thread.sleep(3000);
		JavascriptExecutor scroll=(JavascriptExecutor) driver;
		scroll.executeScript("window.scrollBy(0,500)");Thread.sleep(3000);
		scroll.executeScript("window.scrollBy(0,500)");
		
		File a1=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File f1=new File("F:\\DSS Infotech Oct Batch\\Practice\\Screenshots\\15.bmp");
		FileUtils.copyFile(a1, f1);
		Thread.sleep(3000);
		
		//Seventh page http://demo.guru99.com/test/upload
		driver.switchTo().window(w7th);
		driver.findElement(By.id("uploadfile_0")).sendKeys("F:\\DSS Infotech Oct Batch\\New Text Document.txt");
		driver.findElement(By.id("terms")).click();
		driver.findElement(By.id("submitbutton")).click();
		scroll.executeScript("window.scrollBy(0,500)");		
		
	}

}
