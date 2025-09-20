package String_Programs;

import java.util.HashMap;

public class Count_Occurence_of_Character_in_String {

	public static void main(String[] args) {

		String a = "a bb ccc ddddd abc";
		int count = 0;
		HashMap<Character, Integer> map = new HashMap<>();
		a = a.replaceAll(" ", ""); // replace spaces

		for (int i = 0; i < a.length(); i++) {
			count = 0;
			for (int j = 0; j < a.length(); j++) {
				if (a.charAt(i) == a.charAt(j)) {
					count++;
				}
			}
			map.put(a.charAt(i), count);
		}
		System.out.println(map);
	}

}
