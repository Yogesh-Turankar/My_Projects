package com.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import com.PageObject.EditPersonalDetailsPOM;
import com.PageObject.LoginPom;
import com.PageObject.MyInfoPOM;
import com.Utility.BaseClass;
import com.Utility.Library;

public class EditPersonalDetails extends BaseClass {

	@Test
	public void TC_MyInfo_006() throws Exception {

		LoginPom login = new LoginPom(driver);
		Library.custom_Sendkeys(login.username(), excel.getStringData("Sheet1", 0, 0), "username");
		Library.custom_Sendkeys(login.password(), excel.getStringData("Sheet1", 1, 0), "password");
		Library.custom_click(login.Login_Btn(), "Login Button");

		MyInfoPOM myinfo = new MyInfoPOM(driver);
		Library.custom_click(myinfo.getMyInfo(), "MyInfo");
		Library.custom_click(myinfo.getPersonal_Details(), "Personal Details");

		EditPersonalDetailsPOM edit = new EditPersonalDetailsPOM(driver);
		Library.custom_click(edit.getEdit_btn(), "Edit Button");
		Library.custom_clearData(edit.getFirstName());
		Library.custom_Sendkeys(edit.getFirstName(), RandomUtils.Firstname(), "First Name");
		Library.custom_clearData(edit.getMiddleName());
		Library.custom_Sendkeys(edit.getMiddleName(), RandomUtils.Firstname(), "Middle Name");
		Library.custom_clearData(edit.getLastName());
		Library.custom_Sendkeys(edit.getLastName(), RandomUtils.Lastname(), "Last Name");
		Library.custom_clearData(edit.getOtherID());
		Library.custom_Sendkeys(edit.getOtherID(), RandomUtils.EmpID(), "Other ID");		
		Library.custom_click(edit.getGenderMale(), "Gender Male");
		Library.custom_DropDown(edit.getMaritalStatus(), "Married", "Marital Status");
		Library.custom_DropDown(edit.getNationality(), "British", "Nationality");
		date_picker();

	}

	public void date_picker() {
		WebElement datePicker = driver.findElement(By.id("personal_txtLicExpDate"));
		datePicker.click();

		WebElement year = driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"));
		Library.custom_DropDown(year, "2025", "Year");

		WebElement month = driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));
		Library.custom_DropDown(month, "Apr", "Month");

		String Date = "5";
		WebElement date = driver.findElement(By.xpath("//a[@class='ui-state-default'][contains(text(),'"+Date+"')]"));
		date.click();
	}

}
