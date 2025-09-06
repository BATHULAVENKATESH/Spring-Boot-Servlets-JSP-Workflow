package com.Collections;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSetClass {

	public static void main(String[] args) {
		
		
		// LinkedHashSet is Child of HashSet and HashSet is child of Set 
		// LikedHashSet-> HashSet, Set
		
		HashSet s1 = new LinkedHashSet();
		
		Set s2 = new LinkedHashSet();
		
		LinkedHashSet s3 = new LinkedHashSet();
		
		// Insertion Order is preserved
		// DS is HashtTable and linkedlist
		s1.add(1);
		s1.add(3);
		s1.add(2);
		s3.add(5);
		s1.add("venky");
		s1.add(null);
		s1.add(0);
		s1.add(0); // dubplicates allowed but only one time will print
		
		
		System.out.println(s1);
	
	}

}
