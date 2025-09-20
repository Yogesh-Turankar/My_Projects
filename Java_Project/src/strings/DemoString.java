package strings;

public class DemoString {

	public static void main(String[] args) {
		String mytool="Selenium";
		String mytools[]= {"UFT","Selenium","RFT"};
		
		System.out.println(mytool);
		
		for(String tools:mytools) {
			System.out.println(tools);
		}
		
		String str1="Selenium";
		String str2="Testing";
		System.out.println(str1+str2);
		System.out.println("Selenium"+1+1);
		System.out.println(1+1+"Selenium");
		System.out.println("1"+"1"+str1+1+1);

	}

}
