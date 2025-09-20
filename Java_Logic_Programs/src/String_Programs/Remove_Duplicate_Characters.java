package String_Programs;

public class Remove_Duplicate_Characters {

	public static void main(String[] args) {
		
		String os="abcacdbe";
		String ns="";
		
		for(int i=0;i<os.length();i++) {
			if(os.charAt(i)!=' ') {
				ns=ns+os.charAt(i);
				os=os.replace(os.charAt(i), ' ');
		
			}
		}
		
		System.out.println(ns);
		

	}

}
