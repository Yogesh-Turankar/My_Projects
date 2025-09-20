package Array_Programs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class Array_Sorting {

	public static void main(String[] args) {	//Printing Arraylist
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array");
		int n=sc.nextInt();
		
		ArrayList<Integer> array=new ArrayList<>();
		System.out.println("Enter "+n+" number of array elements");
		
		for(int i=0;i<n;i++) {
			array.add(sc.nextInt());
		}
		
		Collections.sort(array,Collections.reverseOrder());
		System.out.println(array);

	}

}
