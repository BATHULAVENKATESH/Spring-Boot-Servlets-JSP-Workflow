package com.Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ComparatorMainClass {

	public static void main(String[] args) {

		ComparatorInterface c1 = new ComparatorInterface(3, "venky", "Kphb");

		ComparatorInterface c2 = new ComparatorInterface(1, "virat", "Banglore");

		ComparatorInterface c3 = new ComparatorInterface(2, "Kohli", "Delhi");

		List al = new ArrayList();

		al.add(c1);
		al.add(c2);
		al.add(c3);
		
	      Comparator<ComparatorInterface> ageComparator = new Comparator<ComparatorInterface>() {
	           
	    	  @Override
	            public int compare(ComparatorInterface p1, ComparatorInterface p2) {
	              
	            	return Integer.compare(p1.getId(), p2.getId());
	            }
	        };
	        
	        
	        System.out.println("before sorting");
	        
	        for(Object comp :al) {	
	        	System.out.println(comp);
	     
	        }
	        
	        System.out.println("after sorting");
	        
			
			for(Object values : al) {
				
				System.out.println(values.toString());
			}
			
	}
		

}
