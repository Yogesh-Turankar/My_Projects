package com.Test;

import java.util.Locale;

import org.testng.annotations.Test;

import com.github.javafaker.Faker;

public class TestData {

	public static Faker faker = new Faker(new Locale("en-IND"));
	
	public static String FirstName = Firstname();
	public static String LastName = Lastname();
	public static String Email = Email();
	public static String Mobile = Mobile();
	public static String Password = Password();
	
	
	public static String Firstname() {
		String firstname = faker.name().firstName();
		return firstname;
	}
	
	public static String Lastname() {
		String lastname = faker.name().firstName();
		return lastname;
	}
	
	public static String Email() {
		String email = faker.internet().emailAddress();
		return email;
	}
	
	public static String Mobile() {
		String mobile = faker.phoneNumber().cellPhone();
		mobile = mobile.replaceAll("\\W", "");
		if(mobile.length()==11) {
			mobile=mobile.substring(0, 11);
		}
		return mobile;
	}
	
	public static String Password() {
		String pass = faker.internet().password(12, 20, true, true, true);
		return pass;
	}
	
		
}
