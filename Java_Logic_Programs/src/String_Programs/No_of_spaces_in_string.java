package String_Programs;

public class No_of_spaces_in_string {

	public static void main(String[] args) {
		
		String name = "Yogesh Ramkrishna Turankar";
		int space = 0;
		
		for(int i=0;i<name.length();i++) {
			if(name.charAt(i)==' ') {
				space++;
			}
		}
		
		System.out.println(space);

	}

}
