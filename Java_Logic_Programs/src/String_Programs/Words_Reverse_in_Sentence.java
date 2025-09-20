package String_Programs;

public class Words_Reverse_in_Sentence {

	public static void main(String[] args) {
		
		String a = "This is Java Demo";
		String[]b=a.split(" ");
		String e="";
		
		for(int i=0;i<=b.length-1;i++) {
			String c=b[i];
			String d="";
			for(int j=c.length()-1;j>=0;j--) {
				d=d+c.charAt(j);
			}
			
			e=e+d+" ";
		}
		e=e.trim();
		System.out.println(e);

	}

}
