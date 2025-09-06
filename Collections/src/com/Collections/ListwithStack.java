package com.Collections;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Stack;

public class ListwithStack {

	public static void main(String[] args) {
		
		// we can define or implements list using stack with manyy  forms withh wrapper objcts as data types and without data types  
		
		List vs = new Stack<>();
		
	//	vs.add("venky");
		
		Stack s1 = new Stack<>();// it will get the methods of its parent class -vector  
		 
	//	s1.addElement("venky");
		
	//	System.out.println(s1); 
		
	//	s1.push(vs); // we can push object reference of object to another object
		
	//	System.out.println(s1);
		
		s1.push("67");
		s1.push(56);
		s1.add(78);
	  //  s1.pop(); // pop last  element -78
	    
	    System.out.println(s1);
	    
		int index = s1.search(78);
		
		int index1 = s1.search("67");
		
		System.out.println(index1); 
		
		 Object peekele = s1.peek();	
		 
		 System.out.println(peekele);
		 
	    boolean  ch = s1.empty();
	
		System.out.println(ch);
		
		Iterator itr = s1.iterator();		
		
		    while(itr.hasNext()) {
		    	
		    	itr.next();
		    	 System.out.println(s1);
		    	
		    }
		    
		    ListIterator litr = s1.listIterator();
		    
		    while(litr.hasNext()) {
		    	
		          litr.hasPrevious();
		          System.out.println(s1);
		          break;
		    }
		    
		    Enumeration enume = s1.elements();
		    
		    while(enume.hasMoreElements()) {
		    	
		        enume.nextElement();
		        
		        System.out.println(s1); 
		    	
		    }
		    
		 
	}

}
