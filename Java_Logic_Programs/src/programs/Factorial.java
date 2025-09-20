package programs;

import java.util.Scanner;

public class Factorial {	//e.g factorial of 5 is 1*2*3*4*5=120

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Please enter a number");
		int no=sc.nextInt();
		int fact=1;
		
		for(int i=1;i<=no;i++) {
			fact=fact*i;		
			
		}
		System.out.println("Factorial of "+no+" is "+fact);
	}

}
