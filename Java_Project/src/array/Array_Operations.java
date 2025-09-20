package array;

public class Array_Operations {

	public static void main(String[] args) throws InterruptedException {
		int array1[]= {1,2,3,4,5};		//creating array
		int array2[]=array1;		//copying array1 to array2
		
		System.out.println(array2.length);		//prints array length
		
		for(int abc:array2) {		//using enhanced for loop to print array
		System.out.println(abc);
		Thread.sleep(500);
		}
		
		System.out.println("------------");
		
		for(int i=0;i<array2.length;i++) {		//using for loop to print array
			System.out.println(array2[i]);
			Thread.sleep(1000);
		}
		
		

	}

}
