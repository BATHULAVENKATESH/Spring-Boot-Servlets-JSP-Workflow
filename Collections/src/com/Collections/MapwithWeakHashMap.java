package com.Collections;

import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

public class MapwithWeakHashMap {

	public static void main(String[] args) throws InterruptedException {
		
		// MapwithWeakHashMap obj = new MapwithWeakHashMap();
		
		Hello h = new Hello();
		
		// System.out.println(obj);
		
		Map<Object, String> map1 = new HashMap<>();
		
		map1.put(h, "Virat");
		
	//	h=null; // when we make our reference key value is null eventho it is null it cannot be removed from the hashtable for the case of hashmap
		System.gc();
	
		System.out.println(map1); 
		
		
		
		Map<Object, String> map = new WeakHashMap<>();
		
	//	Hello h = new Hello();
		
		map.put(h, "virat");
		
		h = null;// when we remove value of key from a map then it 
		
		System.gc();
	
		System.out.println(map);
		
	
	}

}

class Hello{
	
	public String toString() {
		
		return "Hello";
		
	}
	
	protected void finalize() {
		
		System.out.println("finalize method called");
	}
	
	
}
