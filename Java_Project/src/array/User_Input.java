package array;

import java.util.Scanner;

public class User_Input {		//Program to user input for array

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of rows::");
		int row = sc.nextInt();
		System.out.println("Enter number of coloums::");
		int col = sc.nextInt();
		
		int abc[][]=new int[row][col];//Initialize array
		
		System.out.println("Enter row wise values::");
		
		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++) {
				abc[i][j]=sc.nextInt();
			}
		}
		System.out.println("Matrix is ::");
		for(int i=0;i<row;i++) {
			System.out.println(" ");
			for(int j=0;j<col;j++) {
				System.out.print(abc[i][j]+" ");
			}

	}
	}
}


