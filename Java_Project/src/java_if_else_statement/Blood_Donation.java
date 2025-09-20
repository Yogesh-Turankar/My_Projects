package java_if_else_statement;

import java.util.Scanner;

public class Blood_Donation {

	public static void main(String[] args) {
		Scanner ab=new Scanner(System.in);
		System.out.println("Enter your age");
		int age=ab.nextInt();
		System.out.println("Enter your weight");
		int weight=ab.nextInt();
		
		if(age>=18 && weight>50) {
			System.out.println("You are eligible to donate blood");
		}
		else if(age<18 && weight>50) {
			System.out.println("You are not eligible to donate blood due to underage");
		}
		else if(weight<=50 && age>18) {
			System.out.println("You are not eligible to donate blood due to underweight");
		}
		else if(age<18 && weight<50) {
			System.out.println("You are not eligible to donate blood");
		}

	}

}
