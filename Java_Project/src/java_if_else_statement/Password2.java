package java_if_else_statement;

import java.util.Scanner;

public class Password2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your username");
		int UID=sc.nextInt();
		
		if(UID==123){
			System.out.println("Enter password for user "+UID);
		}
		else if(UID!=123) {
			System.out.println("Incorrect username");
		}
		int PWD=sc.nextInt();
		if(PWD==456) {
			System.out.println("Login Successfull");
		}
		else {
			System.out.println("Incorrect password");
		}
		
		
		
	}
}

	

