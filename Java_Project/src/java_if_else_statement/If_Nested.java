package java_if_else_statement;

import java.util.Scanner;

public class If_Nested {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Age");
		int Age=sc.nextInt();
		System.out.println("Enter Weight");
		int Weight=sc.nextInt();
		if(Age>=18) {
			if(Weight>50) {
				System.out.println("You are eligible for blood donation");
			}
		}
		if(Age<18) {
			if(Weight>=50) {
				System.out.println("You are not eligible for blood donation due to UNDER AGE");
			}
		}
		if(Age>=18) {
			if(Weight<=50) {
				System.out.println("You are not eligible for blood donation due to UNDER WEIGHT");
			}
		}
		if(Age<18 && Weight<50) {
			System.out.println("You are not eligible for blood donation");
		}

	}

}
