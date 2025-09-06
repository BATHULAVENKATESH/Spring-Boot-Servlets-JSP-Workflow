package com.Collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.Set;

public class CountofEachCharFromStringUsingMap {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String str = sc.nextLine();
		//crating a map with key,value pairs
		Map<Character, Integer> map = new HashMap<>();
	    //converting string to character
		
		char[] ch = str.toCharArray();
		
		System.out.println("Map+" +map);
		
		for(char c: ch) {
			if(map.containsKey(c)) {
			 map.put(c, map.get(c)+1);
			}
			else {
				map.put(c,1);
			}
		}
		
		Set<Entry<Character, Integer>> entries = map.entrySet();
		
		for(Entry<Character, Integer> entry : entries) {
			
			System.out.println(entry.getKey()+ "-" +entry.getValue());
			
			
		}
	}


}
