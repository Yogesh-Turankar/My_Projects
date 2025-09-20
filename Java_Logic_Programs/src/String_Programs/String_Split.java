package String_Programs;

public class String_Split {

	public static void main(String[] args) {
		
		String a= "java,selenium,maven";
				
		String b[] =a.split(",");		//(",") splits the string after comma
		for(int i=0;i<b.length;i++) {
		System.out.println(b[i]);
				
		}
		
		
	}

}
