package java_if_else_statement;

import java.util.Scanner;

public class If_else_if_statement {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number");
		int Number=sc.nextInt();
		
		if(Number>0) {
			System.out.println("Number is POSITIVE");
		}
		else if(Number<0) {
			System.out.println("Number is NEGATIVE");
		}
		else {
			System.out.println("Number is ZERO");
		}
		

	}

}