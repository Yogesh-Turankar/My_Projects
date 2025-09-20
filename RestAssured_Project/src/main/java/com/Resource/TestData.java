package com.Resource;

import java.util.Locale;
import java.util.Random;

import org.testng.annotations.Test;

import com.github.javafaker.Faker;

public class TestData {

	public static Faker faker = new Faker(new Locale("en-IND"));
		
	
	public static String Name() {
		String name = faker.name().fullName();
		return name;
	}	
	
	public static String Email() {
		String email = faker.internet().emailAddress();
		return email;
	}
	
	public static String Gender() {
		String[] gend= {"male","female"};
		Random random = new Random();
		int select = random.nextInt(gend.length);
		String gender = gend[select];
		return gender;
	}
	
	public static String Status() {
		String[] stat= {"active","inactive"};
		Random random = new Random();
		int select = random.nextInt(stat.length);
		String status = stat[select];
		return status;
	}
		
}
