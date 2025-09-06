package com.Collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.NavigableSet;
import java.util.Scanner;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

public class NavigableSetwithTreeSet {

	public static void main(String[] args) {
		
		NavigableSet<Integer> s = new TreeSet<Integer>();
		
		s.add(34);
		s.add(1);
		s.add(89);
		s.add(67);
		s.add(99);
		s.add(100);
		s.add(400);
		s.add(500);
		s.add(1000);
	  System.out.println(s);
		
	SortedSet<Integer> ng =	s.subSet(1, 1000);
	// Returns a view of the portion of this set whose elements range from fromElement, 
	// inclusive, to toElement, exclusive.
	
	 Integer i = s.floor(100);
	 //Returns the greatest element in this set less than or equal to the given element,
	 // or null if there is no such element.
	
	 System.out.println(i);
	 
	 Integer e=  s.ceiling(100);
	//Returns the least element in this set greater than or equal to the given element,
    //or null if there is no such element.
	 
	 System.out.println(e);
	 
	 Integer higher =s.higher(68);
	 //Returns the least element in this set strictly greater than the given element,
	 // or null if there is no such element.
	
	 System.out.println(higher);
	 
	 Integer v=  s.lower(98);
	 //Returns the greatest element in this set strictly less than the given element, 
	 // or null if there is no such element.
	 
	  System.out.println(v);
	
      Integer c =s.pollFirst();
	  //Retrieves and removes the first (lowest) element, 
	  // or returns null if this set is empty.
      
      System.out.println(c);
      
      Integer n =s.pollLast();
      //Retrieves and removes the last (highest) element, 
      // or returns null if this set is empty.
      
      System.out.println(n);
      
      NavigableSet<Integer> sub =s.descendingSet();
      
      //Returns a reverse order view of the elements contained in this set.
      
      System.out.println(sub);
      
      NavigableSet s1 = new TreeSet();
      
      s1.add("venky");
      s1.add("virat");
      s1.add("Apple");
      s1.add("Banana");
      s1.add("venky virat");
      s1.add("MS Dhoni"); //Storing on the basis of Alphabetics

      System.out.println(s1);
      
      //There is no special methods in TreeSet class
      
	    
		}
	}
		

