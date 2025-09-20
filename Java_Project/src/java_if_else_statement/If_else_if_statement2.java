package java_if_else_statement;

import java.util.Scanner;

public class If_else_if_statement2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the marks");
		int marks=sc.nextInt();
		
		if(marks<50) {
			System.out.println("Fail");
		}
		else if(marks>50 && marks<60) {
			System.out.println("D grade");
		}
		else if(marks>60 && marks<70) {
			System.out.println("C grade");
		}
		else if(marks>70 && marks<80) {
			System.out.println("B grade");
		}
		else if(marks>80 && marks<90) {
			System.out.println("A grade");
		}
		else if(marks>90 && marks<100) {
			System.out.println("A+ grade");
		}
		
		

	}

}