package Array_Programs;

import java.util.ArrayList;

public class Print_Even_and_Odd_in_Array {

	public static void main(String[] args) {
		
		int [] num= {12,7,11,41,53,6,4,22};
		
		ArrayList<Integer> even = new ArrayList<>();
		ArrayList<Integer> odd = new ArrayList<>();
		
		for(int i=0;i<num.length;i++) {
			if(num[i]%2==0) {
				even.add(num[i]);
			}else {
				odd.add(num[i]);
			}
		}
		
		System.out.println("Even numbers are : "+even);
		System.out.println("Odd numbers are : "+odd);

	}

}
