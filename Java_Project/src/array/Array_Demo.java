package array;

import java.util.Scanner;

public class Array_Demo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the array length");
		int num = sc.nextInt();//5
		
		System.out.println("Enter the " +num +" array element");
		
		int ab[]= new int[num];	
		
		for(int i=0;i<=num-1;i++) {//0 1 2 3 4
			ab[i] = sc.nextInt();//1 2 3 4 5
		}
		
	
		
		System.out.println("Array elements is::");
		
		for(int i=0;i<=num-1;i++) {
			System.out.println(ab[i]);
		}
		
	}

}
