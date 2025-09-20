package String_Programs;

import java.util.Arrays;

public class String_Anagram {	//String with same characters but different order

	public static void main(String[] args) {
		
		String str1="Keep";
		String str2="peek";
		
		if(str1.length() != str2.length()) {
			System.out.println("Strings are not anagram");
		}else{
			char[] S1=str1.toLowerCase().toCharArray();
			char[] S2=str2.toLowerCase().toCharArray();
			
			Arrays.sort(S1);
			Arrays.sort(S2);
			if(Arrays.equals(S1, S2)) {
				System.out.println("Strings are anagram");
			}else {
				System.out.println("String are not anagaram");
			}
		}

	}

}
