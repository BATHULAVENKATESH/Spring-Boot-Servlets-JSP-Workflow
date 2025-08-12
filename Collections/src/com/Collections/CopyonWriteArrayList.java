package com.Collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class CopyonWriteArrayList {

	//FailFast : Whenever we are modifying on ArrayList while iterating elements
	//in iterator or enhanced for loop or for each loop,
	//it is going to through ConcurrentModificationException
	
	//FailSafe : Whenever we are modifying on CopyOnWriteArrayList
	//while iterating the elements in Iterator or for each loop,
	//it is not going to through any Exception.
	
	public static void main(String[] args) {
		
	/*	List<Integer> li = new CopyOnWriteArrayList<>();
		
		li.add(2);
		li.add(3);
		li.add(4);
		li.add(5);
		
		Iterator<Integer> itr = li.iterator();
		
		while(itr.hasNext()) {
			
			System.out.println(itr.next());
			// li.add(10);
			
		}
		
		for(Integer it :li) {
			
			System.out.println(li);
			   li.add(10);
		}
			
//		for (int i = 0; i < li.size(); i++) {
//			System.out.println(li.get(i));
//			li.add(10);
//		}
//		System.out.println(li);
		
		List<Integer> le = new ArrayList<>();
		
		le.add(1);
		le.add(2);
		le.add(3);
		le.add(4);
		
	//	System.out.println(le);
		
	   Iterator<Integer> its = le.iterator();
	   
	   while(its.hasNext()) {
		   
		   its.next();
		  System.out.println(le);
       }
	   
	   for(Integer itss :le) {
			
			System.out.println(le);
			   li.add(10);
		}
	   */
	   
	   
	// Java code to demonstrate remove
	// case in Fail-fast iterators

	        ArrayList<Integer> al = new ArrayList<>();
	        al.add(1);
	        al.add(2);
	        al.add(3);
	        al.add(4);
	        al.add(5);

	        Iterator<Integer> itrss = al.iterator();
	        while (itrss.hasNext()) {
	            if (itrss.next() == 2) {
	                // will not throw Exception
	                itrss.remove();
	            }
	        }

	        System.out.println(al);

	        itrss = al.iterator();
	        while (itrss.hasNext()) {
	            if (itrss.next() == 3) {
	                // will throw Exception on
	                // next call of next() method
	                al.remove(3);
	            }
	    
	        
	     // Java code to illustrate
	     // Fail Safe Iterator in Java
	        
	             CopyOnWriteArrayList<Integer> list
	                 = new CopyOnWriteArrayList<Integer>(new Integer[] { 1, 3, 5, 8 });
	             Iterator itrs= list.iterator();
	             while (itrs.hasNext()) {
	                 Integer no = (Integer)itrs.next();
	                 System.out.println(no);
	                 if (no == 8)

	                     // This will not print,
	                     // hence it has created separate copy
	                     list.add(14);
	             }    
	        }
	}
	}

