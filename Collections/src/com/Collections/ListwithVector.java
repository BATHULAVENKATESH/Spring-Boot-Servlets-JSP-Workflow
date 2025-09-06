package com.Collections;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

public class ListwithVector {

	public static void main(String[] args) {
		
		//list implementing using vector class
		
	   List<Integer> v1 = new Vector<Integer>();
		List<Byte>  v2 = new Vector<Byte>();
		List<Short> v3 = new Vector<Short>();
		List<Long>  v4 = new Vector<Long>();
		List<Float> v5 = new Vector<Float>();
		List<Double> v6 = new Vector<Double>();
		
		List<Integer> v7 = new Vector<>();
		List<Long> v8 = new Vector<>();
		List<Float> v9 = new Vector<>();
		List<Double> v10 = new Vector<>();
		List<Short> v11 = new Vector<>();
		List<Byte> v12 = new Vector<>();
		
		List v13 = new Vector<>();
		
		Vector v14 = new Vector<>();
		
		Vector<Integer> v19 = new Vector<>();
		Vector<Long> v20 = new Vector<>();
		Vector<Double> v21 = new Vector<>();
		Vector<Short> v22 = new Vector<>();
		Vector<Byte> v23 = new Vector<>();
		

		Vector<Integer> v24 = new Vector<Integer>();
		Vector<Long> v25 = new Vector<Long>();
		Vector<Double> v26 = new Vector<Double>();
		Vector<Short> v27 = new Vector<Short>();
		Vector<Byte> v28 = new Vector<Byte>();
		
		
		List str = new Vector<>(); // with using this type of list implementation we only implements the methods which  was present inside the list not withh the  vector methods because vector methods and vector class uis legacy classes
		
		
		str.add(null); // null insertion is possible 
		
		str.add("venky");
		
		str.add("virat");
		 
		str.add("venky"); // duplicates allowed
		
   	Vector strr = new Vector<>();// this type of vector class implemts all methods which were present inside thye vector class 
		
		strr.addElement(12);
		
		strr.add(34);
		
		strr.add("virat");
		
	//	strr.remove("virat");
		
	//	strr.removeElement("virat");
		
	//	strr.removeElementAt(2);
		
	  Object enu = strr.elementAt(0);
	  
	           Enumeration en =  strr.elements(); // enumeration
	           
	           while(en.hasMoreElements()) {
	        	   
	        	    en.nextElement();
	        	    
	        	    System.out.println(strr);
	        	    
	           }
	           
	      Iterator itr = strr.iterator(); // iterator also used becoz it is universal cursor
	         
	      Object h =  strr.firstElement();
	      
	      System.out.println(h);
	      
	     Object f =  strr.lastElement();
	      
	      System.out.println(f);
	      
	      strr.setElementAt("VK", 0);
	     
	      // strr.removeAllElements();
	      
	      Object obj =  strr.elementAt(0);
		
	    	System.out.println(obj);
	    	
	    	
	}

}
