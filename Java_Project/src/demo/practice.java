package demo;

import java.util.Scanner;

public class practice {
	

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number::");
		int no=sc.nextInt();//1221
		
	
		int temp = no;//1221
		int rev=0;
		while(temp!=0) {
			rev = rev*10+temp%10;//1221
			temp=temp/10;//.0
		}
		System.out.println("Reverse is: " +rev);

		
	}
	
}