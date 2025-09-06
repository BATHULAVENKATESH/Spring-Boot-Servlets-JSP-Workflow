package com.Collections;

import java.util.HashSet;
import java.util.Set;

public class SetWithHashSet {

	public static void main(String[] args) {
		
		Set<Integer> s1 = new HashSet<Integer>();
		
		// Storing on the basis of hascodes the initial capatacity of hashtable is 16 and fill ratio is 0.75
		// stores on the basis of value reainder  from 0 to 15
		// if two remainder values are same then its going to store on the basis of linkedlist ,
		// the element should waits on linkedlist way,
		// linkedlist has next next property
		
		s1.add(1);
		s1.add(2);
		s1.add(3);
		s1.add(4);
		s1.add(5);
		s1.add(3);
		s1.add(5);
		s1.add(15);
		s1.add(14);
		s1.add(13);
		s1.add(16);
		s1.add(17);
		s1.add(0);
	    s1.add(null);
	    s1.add(null);
	    s1.add(0);
	    
	    System.out.println(s1);
	    
	    Set<Integer> s11 = new HashSet<Integer>(2);
	    
	    // When you initialize a HashSet in Java with an initial capacity of 2, 
	    // it means that the internal structure will start with a capacity sufficient for at least 2 elements,
	    // but due to how HashSet works, it dynamically expands when it reaches about 75% of its capacity.
	    
	    
	    // The initial capacity of 2 can technically hold around 1.5 (75%) before resizing happens.
	    // Adding a third element forces the HashSet to resize, as the load factor threshold (0.75) is exceeded.
	    
	    s11.add(1);
	    s11.add(2);
	    s11.add(3);
	    s11.add(4);
	    s11.add(null);
	    
	   
	  //  System.out.println(s11);
		
		
		boolean check = s1.add(5);
		System.out.println(check); // it return false if value is already inserted
		
	
	}

}
