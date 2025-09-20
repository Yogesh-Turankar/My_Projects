package switch_statement;

import java.util.Scanner;

public class Switch_Case {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Value");
		int iSwitch=sc.nextInt();
		sc.close();
		switch(iSwitch) {
		
		case 0:
			System.out.println("ZERO");
			break;
			
		case 1:
			System.out.println("ONE");
			break;
			
		case 2:
			System.out.println("TWO");
			break;
			
		case 3:
			System.out.println("THREE");
			break;
			
		case 4:
			System.out.println("FOUR");
			break;
			
		case 5:
			System.out.println("FIVE");
			break;
			
		default:
			System.out.println("Not in list");
			
		}
		

	}

}
