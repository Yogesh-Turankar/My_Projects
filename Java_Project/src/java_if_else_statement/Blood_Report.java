package java_if_else_statement;

import java.util.Scanner;

public class Blood_Report {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Hemoglobin Value");
		float Hb=sc.nextFloat();
		if(Hb>=12 && Hb<=14) {
			System.out.println("Hemoglobin is normal");
		}
		else {
			System.out.println("Hemoglobin levels are not within limits");
		}
		System.out.println("Enter BP Value");
		int bp=sc.nextInt();
		if(bp>120) {
			System.out.println("Your Blood Pressure is High");
		}
		else if(bp<80) {
			System.out.println("Your Blood Pressure is low");
		}
		else if(bp>=80 && bp<=120) {
			System.out.println("Your Blood Pressure is normal");
		}
		
		

	}

}
