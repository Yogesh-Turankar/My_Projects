package practice;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class Test2 {

	public static void main(String[] args) {
		
		LinkedHashSet<Integer> st1=new LinkedHashSet<>();
		st1.add(2);
		st1.add(6);
		st1.add(3);
		st1.add(2);
		
		for(Integer it:st1) {
			System.out.println(it);
		}

	}

}
