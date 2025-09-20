package array;

public class Declaration_of_array {

	public static void main(String[] args) {
		
		
		int abc[]=new int[4];		//creating array
		abc[0]=10;
		abc[1]=20;
		abc[2]=30;
		abc[3]=40;
		
		System.out.println(abc[0]);	//10
		System.out.println(abc[1]);	//20
		System.out.println(abc[2]);	//30
		System.out.println(abc[3]);	//40
		System.out.println(abc[0]+abc[1]);	//30
		System.out.println(abc[0]-abc[1]);	//-10
		System.out.println(abc[0]*abc[1]);	//200
		System.out.println(abc[1]/abc[0]);	//2
		System.out.println(abc[0]>abc[1]);	//false
		System.out.println(abc[0]<abc[1]);	//true
		System.out.println(abc[0]==abc[1]);	//false
		System.out.println(abc[0]!=abc[1]);	//true
		
		System.out.println("-------------------");
		
		int xyz[]= {10,20,30,40};		//creating array
		
		System.out.println(xyz[0]);	//10
		System.out.println(xyz[1]);	//20
		System.out.println(xyz[2]);	//30
		System.out.println(xyz[3]);	//40
		System.out.println(xyz[0]+xyz[1]);	//30
		System.out.println(xyz[0]-xyz[1]);	//-10
		System.out.println(xyz[0]*xyz[1]);	//200
		System.out.println(xyz[1]/xyz[0]);	//2
		System.out.println(xyz[0]>xyz[1]);	//false
		System.out.println(xyz[0]<xyz[1]);	//true
		System.out.println(xyz[0]==xyz[1]);	//false
		System.out.println(xyz[0]!=xyz[1]);	//true
		
		
		
		
		
		
		
		
		

	}

}
