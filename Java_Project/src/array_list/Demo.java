package array_list;

import java.util.ArrayList;

public class Demo {

	public static void main(String[] args) {
		
		ArrayList<Integer>a=new ArrayList<>();
		
		a.add(100);		//add elements to array
		a.add(200);		//add elements to array
		a.add(300);		//add elements to array
		
		System.out.println(a.get(2));	//print an array element at index 2. (i.e 300).
		System.out.println(a.get(1));	//print an array element at index 1. (i.e 200).
		System.out.println(a.size());	//print size of array.	
		
		a.remove(1);					//remove array at index 1, value at index 2 gets shifted to index 1.
		
		System.out.println(a.get(1));
		System.out.println(a.contains(100));	//check's if arraylist contains value 100 or not, if yes then output will be "True".
		System.out.println(a.contains(400));	//false
		System.out.println(a.size());			//2
		
		a.add(400);		//adding new elements
		a.add(500);		//adding new elements
		System.out.println(a.size());	//prints new array size that is 4.
		
		a.clear();						//clears all values from array
		
		System.out.println(a.size());	// 0
				
	}

}
