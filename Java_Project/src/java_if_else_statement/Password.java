package java_if_else_statement;

import java.util.Scanner;

public class Password {
	public void Pass()
	{
		Scanner ab=new Scanner(System.in);
		System.out.println("Enter your password for User ABC");
		int Password=ab.nextInt();
		
		if(Password==1234){
		System.out.println("Password is correct");
		}
		else{
			System.out.println("Password is incorrect");		
		System.out.println("Verify you are a human");
		System.out.println("Enter answer for below problem");
		System.out.println("33-13=");
		int Value=ab.nextInt();
		
		if(Value==20) {
			System.out.println("Proceed with login");
		}
		else {
			System.out.println("Verification failed, Please try again");
		}
	}
	}
	
	public static void main(String[] args) {
		Password a=new Password();
		a.Pass();
		

	}

}
