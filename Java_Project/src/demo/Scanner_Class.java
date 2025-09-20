package demo;

import java.util.Scanner;

public class Scanner_Class {
	public void addition()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the first number:");
		int a=sc.nextInt();
		
		System.out.println("Enter the second number:");
		int b=sc.nextInt();
		
		int c=a+b;
		System.out.println("Adittion is:" +c);
	}

	public static void main(String[] args) {
		Scanner_Class add=new Scanner_Class();
		add.addition();		

	}

}
