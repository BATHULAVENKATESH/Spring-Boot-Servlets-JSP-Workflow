package com.Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

public class SortedSetInterface {

	public static void main(String[] args) {
		
		List<Integer> l1 = new ArrayList<Integer>();
		
		l1.add(1);
		l1.add(3);
		l1.add(5);
		l1.add(2);
		l1.add(4);
		
		// insertion is preserved
		System.out.println("Before sorting");
		System.out.println(l1); 
		
		System.out.println("after sorting");
		Collections.sort(l1);
		
		System.out.println(l1);
		
		System.out.println("===============================");
		
		// sorted set implemented with treeset class
		// insertion is not preserved will get elements 
		SortedSet s1 = new TreeSet();
		
		s1.add(3);
		s1.add(2);
		s1.add(6);
		s1.add(8);
		s1.add(1);
		
		//  The elements are ordered using their natural ordering, 
		//  or by a Comparator typically provided at sorted set creation time
		
		System.out.println(s1); // default natural sorting order for sortedset interface 
		
		Object fst = s1.first(); // returns lowest element after sorting done internally
		
		System.out.println(fst);
		
		// Returns the last (highest) element currently in this set.
		
		Object lst = s1.last();
		
		System.out.println(lst);
		
		Object headportion = s1.headSet(8); // Returns a view of the portion of this set whose elements are strictly less than toElement.
		
		System.out.println(headportion); //[1,2,3,6]
		
		SortedSet<Integer> tail_elemts = s1.tailSet(2);
		
		System.out.println(tail_elemts); // Returns a view of the portion of this set whose elements are greater than or equal to fromElement.
		
		SortedSet<Integer> sub_elemts = s1.subSet(3,8); // [3,6]
		
		// Returns a view of the portion of this set whose elements range from fromElement, inclusive, to toElement, exclusive.
		System.out.println(sub_elemts);
		
		
		
		SortedSet s2 = new TreeSet();
		
		s2.add(56);
		s2.add(56);
		// s2.add("venky") // homogenous elements are not allowed -ClassCastException
	    // how do compiler knows when we inserted two diff values. internally compare method is used by sortedset
		
		System.out.println(s2); // duplicate values wont get errors or exceptions but only prints one time
		
		
		Set<String> set = new TreeSet<>();
		
		set.add("B");
		set.add("A");
		set.add("C");
		
		System.out.println(set);
		
		
	}

}
