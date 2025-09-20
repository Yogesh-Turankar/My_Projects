package com.Test;

import java.util.Locale;

import org.apache.commons.lang3.RandomStringUtils;

import com.github.javafaker.Faker;

public class RandomUtils {

public static Faker faker = new Faker(new Locale("en-IND"));
	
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

	public static String EmpID() {
		String ID = RandomStringUtils.randomNumeric(5);
		return ID;
	}
	
	public static String LicNo() {
		String Lic = RandomStringUtils.randomNumeric(8);
		return Lic;
	}
	
	public static String SSN() {
		String ssn = RandomStringUtils.randomNumeric(5);
		return ssn;
	}
	
	public static String SIN() {
		String sin = RandomStringUtils.randomNumeric(4);
		return sin;
	}
	
}
