package practice;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Random;
import java.util.Set;
import java.util.Vector;

public class Test1 {

	public static void main(String[] args) {
		
	
		 int length = 10;
	        String symbol = "-/.^&*_!@%=+>)"; 
	        String cap_letter = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"; 
	        String small_letter = "abcdefghijklmnopqrstuvwxyz"; 
	        String numbers = "0123456789"; 


	        String finalString = cap_letter + small_letter + 
	                numbers + symbol; 

	        Random random = new Random(); 

	        char[] password = new char[length]; 

	        for (int i = 0; i < length; i++) 
	        { 
	            password[i] = 
	                    finalString.charAt(random.nextInt(finalString.length())); 

	        } 
	        System.out.println(password);
		
	}
}
