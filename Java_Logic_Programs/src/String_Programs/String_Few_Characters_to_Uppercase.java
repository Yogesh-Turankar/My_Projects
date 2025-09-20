package String_Programs;

public class String_Few_Characters_to_Uppercase {

	public static void main(String[] args) {
		
		String s1 = "how are you";
		
		char[]ch =s1.toCharArray();
		
		for (int i = 0; i < ch.length; i=i+2) {
			ch[i]=Character.toUpperCase(ch[i]);
		}
		
		String s2=new String(ch);
		System.out.println(s2);
	}
}
