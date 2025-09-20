package programs;

import java.util.Scanner;

public class ArmStrong_Number {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter Number");
		int number = sc.nextInt();
		int t1 = number;
		int length = 0;

		while (t1 != 0) {
			t1 = t1 / 10;
			length = length + 1;
		}

		int t2 = number;
		int rem;
		int arm = 0;

		while (t2 != 0) {
			rem = t2 % 10;
			int mul = 1;
			for (int i = 1; i <= length; i++) {
				mul = mul * rem;
			}
			arm=arm+mul;
			t2=t2/10;
		}
		
		if (arm==number) {
			System.out.println(number+" is a armstrong number");
		}else {
			System.out.println(number+" is not a armstrong number");
		}
	}

}
