package string_builder_and_buffer;

public class String_Buffer_Demo {

	public static void main(String[] args) {
		
		//StringBuffer append() method.
		StringBuffer sb=new StringBuffer("Hello");
		sb.append("Java");		//Concats "Java" after "Hello".
		System.out.println(sb);	//HelloJava
		
		//StringBuffer insert() method.
		StringBuffer sb1=new StringBuffer("Hello");
		sb1.insert(1, "Java");	//Insert new string at index 1.
		System.out.println(sb1);	//HJavaello
		
		//StringBuffer replace() method.
		StringBuffer sb2=new StringBuffer("Hello");
		sb2.replace(1, 3, "ABC");	//Replace string 1&2
		System.out.println(sb2);	//HABClo
		
		//StringBuffer delete() method.
		StringBuffer sb3=new StringBuffer("Hello");
		sb3.delete(1, 3);		//Delete string at index 1&2.
		System.out.println(sb3);	//Hlo
		
		//StringBuffer reverse() method.
		StringBuffer sb4=new StringBuffer("Hello");
		sb4.reverse();		//reverses string.
		System.out.println(sb4);	//olleH		

	}

}
