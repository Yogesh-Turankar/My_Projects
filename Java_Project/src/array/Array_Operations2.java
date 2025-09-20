package array;

public class Array_Operations2 {

	public static void main(String[] args) throws InterruptedException {
		
		int abc[];  //creating array
		abc=new int[4];
		abc[0]=10;
		abc[1]=20;
		abc[2]=30;
		abc[3]=40;

		System.out.println(abc[0]);//10
		System.out.println(abc[1]);//20
		System.out.println(abc[2]);//30
		System.out.println(abc[3]);//40
		System.out.println(abc[0]+abc[1]); // 10+20=30
		System.out.println(abc[0]-abc[1]);//10-20=-10
		System.out.println(abc[0]*abc[1]); //10*20=200
		System.out.println(abc[0]/abc[1]); //10/20= 0 int value so
		System.out.println(abc[0]>abc[1]); // false
		System.out.println(abc[0]<abc[1]); //true
		System.out.println(abc[0]==abc[1]); //false
		System.out.println(abc[0]!=abc[1]); //true
	
		int pqr[]= {5,15,25,35,45,55}; // Creating array by another way
		
		for(int a:pqr) {
			System.out.println(a);  // using enhanced for loop
		}
		System.out.print("Length of array is=  ");
			System.out.println(pqr.length); // to chk length of array
			
			for(int i=0;i<pqr.length;i++) {
				System.out.print(pqr[i]+ "  "); // printing of array elements using for loop in horizontal 
	

			}
	}

}
