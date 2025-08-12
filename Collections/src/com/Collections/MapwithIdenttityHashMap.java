package com.Collections;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

public class MapwithIdenttityHashMap {

	// Identityhashmap
	public static void main(String[] args) {
		
		
		// as of now we know hashmap not allowed dublicate keys but values can be dupllicated
		
		//Note : Whether it is String Literals or String with new object,
		//HashMap will be working internally based on equals method only.
		// hence here it things two venky dublicate keys so only one venky with associated value will print

		Map<String, String> m = new HashMap<>();
		
		//String str1 = "Venky";
		//String str2 = "Venky";
		
		String str3 = new String("venky");
		String str4 = new String("venky");
		
		
		m.put(str3, "virat");
		m.put(str4, "Suresh");
		
		System.out.println(m); // so o/p: is venky=suresh
		
		// Now IdentityHashMap
		
		Map m1 = new IdentityHashMap<>();
		
		// String str4 = "Virat";
		
		
		// when we declare string as string literal it works same as hashmap equals method
	    // String str5 = "Virat";
	   // String str6 = "Virat";
	    
		
		// when we delcare string with new keyword it internally works with ==s operator
		// hence it believe str7 and str8 are two diff objects and prints two key with value
	   
		String str7 = new String("Virat");
	    String str8 = new String("Virat");
	
	    m1.put(str7, "Java");
	    m1.put(str8, "Full Stack");
	    
	    
		System.out.println(m1);
		
		
		
	
		

	}

}
