package String_Programs;

public class String1 {		//Print string characters one by one in ascending order

	public static void main(String[] args) {
		
		String ctry="India";
		String ctry1="";
		
		for(int i=0;i<ctry.length();i++) {
			ctry1=ctry1+ctry.charAt(i);
			System.out.println(ctry1);
			
		}

	}

}
