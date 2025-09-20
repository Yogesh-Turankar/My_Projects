package banking;

import java.util.Scanner;

public class ATM_Machine {
	

	public static void main(String[] args) throws InterruptedException {
		int balance=1000; 
		int withdraw, deposit;
		String answer;
		Scanner sc=new Scanner(System.in);
				
		System.out.println("Welcome to Axis Bank ATM");
		System.out.println("------------------------");
		Thread.sleep(2000);
		System.out.println("Please Insert your card");
		
		Thread.sleep(3000);
		
		do {
		System.out.println("-----------------------");	
		System.out.println("Select your Transaction::");
		Thread.sleep(1000);
		System.out.println("Press 1 to Withdraw Money");
		Thread.sleep(1000);
		System.out.println("Press 2 to Deposit Money");
		Thread.sleep(1000);
		System.out.println("Press 3 to Check Balance");
		Thread.sleep(1000);
		System.out.println("Press 4 to Exit");
		System.out.println("------------------------");
		
		int n=sc.nextInt();
		
		switch(n){
		
		case 1:
			System.out.println("Enter withdrawal amount");
			withdraw=sc.nextInt();
			if(withdraw<=balance) {
				System.out.println("------------------------");
				System.out.println("Please Collect your cash");
				System.out.println("------------------------");
				balance=balance-withdraw;	
				Thread.sleep(1500);
				System.out.println("--------------------------------------------------------------");
				System.out.println("Do you want your new account balance to be displayed on screen");
				System.out.println("Press 'Y' for yes & 'N' for No");
				System.out.println("--------------------------------------------------------------");
				String display=sc.next();
				
				if(display.equalsIgnoreCase("Y")) {
					System.out.println("----------------------------------------");
					System.out.println("Your new account balance is Rs "+balance);
					
				}
			}
			else {
				System.out.println("Insufficient balance");
			}
			break;
			
		case 2:
			System.out.println("Enter amount to be deposited");
			deposit=sc.nextInt();
			balance=balance+deposit;
			System.out.println("-------------------------------------");
			System.out.println("Deposit of Rs."+deposit+" successfull");
			Thread.sleep(1500);
			System.out.println("--------------------------------------------------------------");
			System.out.println("Do you want your new account balance to be displayed on screen");
			System.out.println("Press 'Y' for yes & 'N' for No");
			System.out.println("--------------------------------------------------------------");
			String display=sc.next();
			
			if(display.equalsIgnoreCase("Y")) {
				System.out.println("----------------------------------------");
				System.out.println("Your new account balance is Rs "+balance);
				
			}
			
			break;
			
		case 3:
			System.out.println("Your account balance is Rs "+balance);
			break;
			
		case 4:
			Thread.sleep(1000);
			System.out.println("---------------------------------------------------------------");
			System.out.println("Thank you for using Axis Bank ATM, your transaction is complete");
			System.out.println("---------------------------------------------------------------");
			System.exit(0);
			
		default:
			System.out.println("Invalid Input");
		}
		Thread.sleep(2000);
		System.out.println("----------------------------------------------------------------------");
		System.out.println("Do you want to perform another transaction, press Y for yes & N for No");
		System.out.println("----------------------------------------------------------------------");
		answer=sc.next();
		}
		while(answer.equalsIgnoreCase("y"));
		
		Thread.sleep(2000);
		System.out.println("---------------------------------------------------------------");
		System.out.println("Thank you for using Axis Bank ATM, your transaction is complete");
		System.out.println("---------------------------------------------------------------");
		sc.close();
		}

	}

