package Array_Programs;

import java.util.Scanner;

public class Even_Odd_Using_Array {	//program to take array input from user and check even & odd numbers.

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Please enter the size of array");
		int n=sc.nextInt();
		int even=0;
		int odd=0;
		int a[]=new int[n];
		
		System.out.println("Please enter "+n+" array elements");
		for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
		}
		
		for(int j=0;j<n;j++) {
			if(a[j]%2==0) {
				even++;
			}
			else {
				odd++;
			}
		}
		System.out.println("Total even numbers in array are: "+even);
		System.out.println("Total odd numbers in array are: "+odd);
	}	

}
