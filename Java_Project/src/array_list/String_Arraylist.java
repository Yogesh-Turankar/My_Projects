package array_list;

import java.util.ArrayList;

public class String_Arraylist {

	public static void main(String[] args) {
		
		ArrayList<String>b=new ArrayList<>();
		b.add("Selenium");
		b.add("Testing");
		b.add("Java");
		b.add("World");
		
		System.out.println(b.get(1));
		System.out.println(b.size());
		b.remove(1);
		System.out.println(b.get(1));
		System.out.println(b.contains("Java"));
		System.out.println(b.size());
		System.out.println(b.size());
		b.add("Hello");
		System.out.println(b.size());
		b.clear();
		System.out.println(b.size());
		

	}

}
