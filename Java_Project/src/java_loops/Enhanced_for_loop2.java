package java_loops;

public class Enhanced_for_loop2 {		//why use enhanced for loop instead of for loop

	public static void main(String[] args) {
		char[] vowels= {'a','e','i','o','u'};
		
		for(int i=0;i<vowels.length;i++) {		//using for loop to print array
			System.out.println(vowels[i]);
		}
		
		System.out.println("---------------");
		
		for(char item:vowels) {
			System.out.println(item);		//using enhanced for loop to print array
		}
	}
}

// Here, the output of both blocks is the same. However, the for-each loop is easier to write and understand.

// This is why the enhanced for loop(for-each loop) is preferred over the for loop when working with arrays and collections.
