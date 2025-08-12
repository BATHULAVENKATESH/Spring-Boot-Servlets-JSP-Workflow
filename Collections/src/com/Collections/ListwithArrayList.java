package com.Collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ListwithArrayList {

	public static void main(String[] args) {
		
		List<Integer> l1 =new ArrayList<>();
		
		List<Integer> l2 = new ArrayList<Integer>();
		
	/*	List<String> l33= Arrays.asList("A","B","C");
		
		l33.add("D"); // we should not perform any operation here becoz aslist is static type 
		
		System.out.println(l33);*/
		
	   // add() method- Appends the specified element to the end of this list
		
	 	l2.add(null); // null values accepted
    	l2.add(null);
		
		l2.add(0,1);
		l2.add(2);
		l2.add(3);
		l2.add(4);
		
		
       // add(int index, Element) Inserts the specified element at the specified position in this list
		
		l2.add(1,5);
		l2.add(1,6);
		l2.add(0,7);
		// l2.add(-1,11);  // IndexOutOfBoundsException  Index: -1, Size: 7
		
		// l2.add(10,10);  // IndexOutOfBoundsException- Index: 10, Size: 7	
		
		System.out.println(l2);
		
		//types initialization of List
		List<Byte> l4 = new ArrayList<Byte>();
		
		List<Short> l5 = new ArrayList<Short>();
		
		List<Integer> l6 =new ArrayList<Integer>();
		
	    List<Float> l7=new ArrayList<Float>();
	    
	    List<Double> l8 = new ArrayList<Double>();
	    
	    List<Integer> l3 =new ArrayList<Integer>();
	  
	  
	    // l3.add(1, 3); // list index start from 0 
	    l3.add(5);      // duplicates are allowed
	    l3.add(5);
	    
	    l3.add(null);  // null insertion possible
	    l3.add(2,12);  // adding at specified index and return type is void
	    l3.add(9);    
	    
	    l3.addAll(l2); // adds all
	    
	    l3.addAll(3, l2);// adds from specified index
	    
	   // l3.clear();  //removes all the elements with return type is void
	    
	    boolean blue = l3.contains(6);// checks weather the specified object is present in the list are not
	    
	    boolean blue1 = l3.containsAll(l2);// checks weather specified collection objects present in specified list
	    
	    int index = l3.get(3); //Returns the element at the specified position in this list.
	     
	    int hashvalue = l3.hashCode();
	    
	    int checkIndex    =  l3.indexOf(12); //return specfied index of element if not present return 0.
	    
	    boolean isempty = l3.isEmpty();
	    
	    l3.set(10,0); // replace current value and set the specified value
	    
	    int lindex = l3.lastIndexOf(1); // Returns the index of the last occurrence of the specified element in this list, or -1 if this list does not contain the element.
	   
	    l3.listIterator();
	    
	    System.out.println(lindex);
	    
	    l3.subList(1,2); // Returns a view of the portion of this list between the specified fromIndex, inclusive, and toIndex, exclusive.
	     
	     System.out.println(l3);
	    
	    
	    /* Iterator<Integer> itr = l3.iterator();
	              
	            while(itr.hasNext()) {
	            	
	            	itr.next();
	            	
	            	itr.remove();
	            	System.out.println(l3);
	          
	            } */
	   
	   List<Integer> list51 = new ArrayList<Integer>();
	    
	    list51.add(5);
	    list51.add(6);
	    list51.add(7);
	    list51.add(8);
	    list51.add(9);
	    
	   List<Integer> list54 =  list51.subList(2,5); //[2, 5)
	   
	   ListIterator<Integer> li   = list51.listIterator();
	   
	   while(li.hasNext())
	   {
		   
		   li.next();
		  // li.remove();
		   
	   }
	   System.out.println(list51);
	   
	   while(li.hasPrevious()) {
		   
		  // li.next();
		   
		  // System.out.println(list51);
	   }
	  
	   // System.out.println(list51);
	   
	   
	   List<Integer> list = new ArrayList<Integer>();
	   
	   list.add(10);
	   list.add(20);
	   list.remove(0);
	   
	   System.out.println(list);
	   
	     
	}

}
