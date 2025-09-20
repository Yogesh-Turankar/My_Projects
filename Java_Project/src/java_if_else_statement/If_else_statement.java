package java_if_else_statement;

import java.util.Scanner;

public class If_else_statement {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the age");
		int age=sc.nextInt();
		if(age>18) {
			System.out.println("Age is greater than 18");
		}
		else {
			System.out.println("Age is less than 18");
		}

	}

}
