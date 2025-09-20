package java_loops;

public class Enhanced_for_loop {		//Working of enhanced for loop

	public static void main(String[] args) {
		int[] numbers= {3,4,5,0};
		int sum=0;
		
		for(int number:numbers) {
			sum+=number;
		}
		System.out.println("Sum = "+sum);

	}

}

// Explanation of program

// Iteration 1		number=3 & sum=0+3=3
// Iteration 2		number=4 & sum=3+4=7
// Iteration 3		number=5 & sum=7+5=12
// Iteration 4		number=0 & sum=12+0=12