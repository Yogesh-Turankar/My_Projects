package practice;

import java.util.HashMap;

public class Test1{

	public static void main(String[] args) {
		
		String nm = "abcdbccddd";
		
		HashMap<Character, Integer> map = new HashMap<>();
		
		for(int i=0;i<nm.length();i++) {
			int count=0;
			for (int j = 0; j < nm.length(); j++) {
				if(nm.charAt(i)==nm.charAt(j)) {
					count++;
				}
			}
			map.put(nm.charAt(i), count);
		}
		System.out.println(map);
	}


}
