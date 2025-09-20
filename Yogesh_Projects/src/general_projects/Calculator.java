package general_projects;

import java.util.Scanner;

public class Calculator {
	
	public void addition() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first number for addition");
		float num1=sc.nextFloat();
		System.out.println("Enter second number for addition");
		float num2=sc.nextFloat();
		double num3=num1+num2;
		System.out.println("------------------");
		System.out.printf("Addition is %.2f",num3);		//printf used for formatting, %2f formats output to 2 decimal places.
		System.out.println("");
		System.out.println("------------------");
	}
	
	public void substraction() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first number for substraction");
		float num1=sc.nextFloat();
		System.out.println("Enter second number for substraction");
		float num2=sc.nextFloat();
		double num3=num1-num2;
		System.out.println("--------------------");
		System.out.println("Substraction is "+num3);
		System.out.println("--------------------");
	}
	
	public void multiplication() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first number for multiplication");
		float num1=sc.nextFloat();
		System.out.println("Enter second number for multiplication");
		float num2=sc.nextFloat();
		double num3=num1*num2;
		System.out.println("---------------------");
		System.out.println("Multiplication is "+num3);
		System.out.println("---------------------");
	}
	
	public void division() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first number for division");
		float num1=sc.nextFloat();
		System.out.println("Enter second number for division");
		float num2=sc.nextFloat();
		double num3=num1/num2;
		System.out.println("---------------------");
		System.out.printf("Division is %.2f",num3);
		System.out.println("");
		System.out.println("---------------------");
	}

	public static void main(String[] args) throws InterruptedException {
		Calculator obj=new Calculator();
		String answer;
		Scanner sc=new Scanner(System.in);
		System.out.println("---------------------");
		System.out.println("Welcome to Calculator");
		Thread.sleep(1000);
		
		
		do {
		System.out.println("-----------------------");
		System.out.println("Please select operation");
		System.out.println("-----------------------");
		Thread.sleep(500);
		System.out.println("Press 1 for Addition");
		Thread.sleep(500);
		System.out.println("Press 2 for Substraction");
		Thread.sleep(500);
		System.out.println("Press 3 for Multiplication");
		Thread.sleep(500);
		System.out.println("Press 4 for Division");
		System.out.println("---------------------");
		int operation=sc.nextInt();
		
		switch(operation) {
		
		case 1:
			obj.addition();
			break;
			
		case 2:
			obj.substraction();
			break;
			
		case 3:
			obj.multiplication();
			break;
			
		case 4:
			obj.division();
			break;
		}
		System.out.println("Do yo want to continue, if Yes then press Y");
		answer=sc.next();
		}
		while(answer.equalsIgnoreCase("y"));
	}

}
