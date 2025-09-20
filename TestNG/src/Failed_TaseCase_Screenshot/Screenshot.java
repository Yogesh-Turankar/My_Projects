package Failed_TaseCase_Screenshot;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;

public class Screenshot{
	public static WebDriver driver;
  @AfterMethod
  public void failed(ITestResult result) {
	  
	  if(result.getStatus()==ITestResult.FAILURE) {
		  
		  try {
			  File scrsht=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			  File location=new File("F:\\DSS Infotech Oct Batch\\Practice\\Screenshots\\"+result.getName()+".png");  
			  FileUtils.copyFile(scrsht, location);
		} catch (IOException e) {
			e.printStackTrace();
		}
	  }
  }
}
