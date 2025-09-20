package strings;

public class String_Comparison {

	public static void main(String[] args) {
		String str1="SELENIUM";
		String str2="Selenium";
		String str3="SELENIUM";
		String str4="ZSelenium";
		
		System.out.println(str1==str3);
		System.out.println(str1==str2);
		System.out.println(str1==str4);
		System.out.println(str1!=str4);
		
		System.out.println(str1.equals(str2));
		System.out.println(str1.equals(str3));
		
		System.out.println(str1.compareTo(str2));
		System.out.println(str2.compareTo(str1));
		System.out.println(str1.compareTo(str3));

	}

}
