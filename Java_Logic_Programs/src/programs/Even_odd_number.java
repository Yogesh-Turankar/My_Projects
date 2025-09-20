package programs;

import java.util.Scanner;

public class Even_odd_number {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Please enter number");
		int a=sc.nextInt();
		
		if(a%2==0) {
			System.out.println("Even Number");
		}
		else {
			System.out.println("Odd Number");
		}

	}

}
