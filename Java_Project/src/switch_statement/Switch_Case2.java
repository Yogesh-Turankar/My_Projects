package switch_statement;

import java.util.Scanner;

public class Switch_Case2 {

	public static void main(String[] args) {
		String yn;
		do {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Value");
		int iSwitch=sc.nextInt();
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
		System.out.println("Do you want to continue(Press Y for Yes & N for No)");
		yn=sc.next();
		}
		while(yn.equals("y") || yn.equals("Y"));
		

	}

}
