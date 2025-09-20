package java_loops;

import java.util.Scanner;

public class Square_Root {		//Program to print Square root of given number range.

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first number");
		int num1=sc.nextInt();
		System.out.println("Enter second number");
		int num2=sc.nextInt();
		System.out.println("--------------");
		sc.close();
				
		if(num2>=num1)
		{
		for(int i=num1;i<=num2;i++) {
			System.out.println("Square Root of " +i+ " = " +Math.sqrt(i));
		}
		}
		else {
			System.out.println("Invalid Input, enter numbers in ascending order");
		}
		}

	}

