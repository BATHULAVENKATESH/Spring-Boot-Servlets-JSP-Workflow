package com.Collections;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class LinkedHashMapClass {
	
	// used to built cache based applications
	public static void main(String[] args) {
		
		
		// it is child class of hashmap 
		// check small differences in text book
		
		Map<Integer, String> m2 = new LinkedHashMap<>();
	
		HashMap<Integer, String> m1 = new LinkedHashMap<>();
		
		LinkedHashMap<Integer, String> m3 = new LinkedHashMap<>();

		// insertion order preserved
		 m1.put(1,"venky");
		 m1.put(2, "virat");
		 m1.put(6, "virk");
		 m1.put(3, "hardik");
		 m1.put(3, "monkey");
		 m1.put(1, "venkat");
		 
		 System.out.println(m1);
		 
		// heterohenous elements are allowed same linke hashmap
		
         Map map = new LinkedHashMap<>();
         
         map.put("venky", 89);
         map.put(67, "values");
         
         System.out.println(map);	

	}

}
