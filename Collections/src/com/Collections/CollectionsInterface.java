package com.Collections;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class CollectionsInterface {

	public static void main(String[] args) {
	
		/*
		// collection class parent is iterable

		Collection c = new ArrayList();
		
	//	Iterator k = (Iterator) new ArrayList(); iterator interface implementation with Arraylist
		

		c.add('V');

		c.add(9);

		c.add("Venky");

		System.out.println(c);

		Collection <Object> v = new ArrayList<Object>();
		

		v.add("Object0");

		v.add("Object1");

		v.add("Object2");

		System.out.println(v);
		
		Collection<Integer> venky  = new ArrayList<Integer>();
		
		venky.add(null);
		
		venky.addAll(c);
		
		System.out.println(venky);
		
		
		// venky.removeAll(venky);
		
		//System.out.println(venky);
		
		// venky.clear();
		
		// System.out.println(venky);
		
		venky.containsAll(c);
		
		System.out.println(venky);
		
		venky.contains(c);
		
		System.out.println(venky);
		
		*/
		
		Collection col = new ArrayList();
		
		
		// add(object o) method returns boolean 
		
		if(col.add("venky")) {
			
			System.out.println("true"); // true
		}
		     
		  boolean value = col.add(null);
		  
		  System.out.println(value); // true
		 
		  if(true) {
			  
			  System.out.println("true"); // true
		  }
		  else {
			  System.out.println("false");
		  }
		  
		  col.add("45");
		
		  // printing added value
		  
		  System.out.println(col);
		
		  // addAll(Collections col) takes collection refer variable as argument and return boolean 
		
		   Collection b = new ArrayList();
		   
		   b.add("a");
		   b.add("b");
		   b.add("c");
		   
		   Collection c = new ArrayList();
		   
		   c.addAll(b);
		   c.addAll(col);
		   
		   System.out.println(c);
		   
            
		 boolean containsCheck = c.containsAll(c); // containsAll() method takes argument as collection ref and return boolean
		    
		  System.out.println(c); // prints all objects present in 'c'
		 
		  
		  System.out.println(containsCheck);
		   
		  boolean check = c.contains("a"); // check if 'a' object is contains return true if contains
		  
		  if(check) {
			
			boolean checkObjectisRemovedOrNot = c.remove("a"); // remove() method removes an object and return true
			  
			System.out.println(checkObjectisRemovedOrNot);
		  }
	
		   System.out.println(c);
		   
		   //removeAll() method is removes All objects from the class
		   
		  boolean checkitRemovesAllObjects = c.removeAll(c); // it will removes all objects which was there inside c
		   
		   System.out.println(checkitRemovesAllObjects); // true
		   
		   System.out.println(c); 
		   
		   
		   //Retains only the elements in this list that are contained in the specified collection.
		   
		    b.retainAll(b); // it can retain all the objects which was present inside collection object ref 'b'
		   
		    System.out.println("retainall"+b);
		    
		    col.retainAll(col); // it can retain all the objects which was present inside collection object ref 'col'
			   
		    System.out.println(col);
		    
		    
		    // containsAll() method to check 
		    
		    c.containsAll(c);
		    
		    System.out.println(c);
		    
		    c.clear();
		    
		    
		    Collection virat = new ArrayList();
		    
		    virat.add("18");
		    
		    virat.add("269");
		    
		    virat.add("80");
		    
		    System.out.println(virat);
		    
		    
		    // clear is void type
		    virat.clear(); //it will deletes all the objects present inside the virat
		    
		    System.out.println(virat);
		    
		    boolean isemptycheck = virat.isEmpty();

		    System.out.println(isemptycheck);
		    
		    if(isemptycheck) {
		    	
		    	virat.add("7");
		    	
		    	System.out.println(virat);
		    }
		    
		    //size() method return size of Class and return int
		    
		  int sizeee = virat.size(); // return size = 1
		    
		   System.out.println(sizeee); 
		    
		   virat.size();
		   
		   System.out.println(virat); // prints not size but values of virat collection ref
		   
		   virat.add("kohli");
		   virat.add("global");
		   
		   Object[] objecttype = virat.toArray();
		  
		   for(Object printeachElement : objecttype) {
			  
			  System.out.println(printeachElement);
			  
		   }
		   
		// Collection is a raw type.
        // References to generic type Collection<E> 
		  
//----------------------------------------------------------------------------------------
		   
		   // Types of Collections Creation
		   
		   Collection<Object> collect = new ArrayList<>();
		   
		   collect.add("venky");
		   collect.add(34);		
		   collect.add('c');
		   collect.add(90f);
		   collect.add(100f);
		   
		   System.out.println(collect);
		   
		   // Object->Number->wrapper objects all(ex:-AtomicInteger, AtomicLong, BigDecimal, BigInteger, Byte, Double, DoubleAccumulator, DoubleAdder, Float, Integer, Long, LongAccumulator, LongAdder, Short
		
		   
		   Collection<Number> obj1 = new ArrayList<>();
		   
		 // obj1.add("venky"); add(Number) in the type Collection<Number> is not applicable for the arguments (String)
		   
		 // obj1.add('c'); add(Number) in the type Collection<Number> is not applicable for the arguments (String)
		  
		   // Numbers type all accepted
		   
		   obj1.add(90f);
		   obj1.add(100f);
		   obj1.add(34);
		   
		   Collection<Number> obj2 = new ArrayList<Number>();
		   
		   // see above initialization
		   
		   Collection<Object> obj3 = new ArrayList<Object>();
		   
		   // see above initialization
		   
		   Collection<Integer> obj4 = new ArrayList<Integer>();
		   
		   obj4.add(null);
		   obj4.add(67); //converting primitive type to wrapper object type is called Auto-boxing
		   obj4.add(89);
		  //obj.add("venky"); can't possible
		   
		   System.out.println(obj4);
		 
		   Collection<Double> obj5 = new ArrayList<Double>();
		   
		   obj5.add(null);
		   obj5.add(67d);
		   obj5.add((double) 68.0f); // converting wrapper object value to primitive type is called un-boxing
		   
		   //float value cannot take as double for that need to do external type casting
		   
		   obj5.add(8999999.99);
		   obj5.add(9090.0d); 
		   obj5.add(0909090d); // double value it will accept but for other values we need to do type casting
		   obj5.add((double) 56); 
		   
		   System.out.println(obj5);
		   
		   Collection<Byte> obj7 = new ArrayList<Byte>();
		   
		   // Default Type of Numeric Literals: In Java, when you write a number like 10, it is treated as an int by default.
		   // for other wrapper types value you need to type cast specially
		   
		   obj7.add(null);
		   obj7.add((byte) 90); // converting primitive type into wrapper object type is called Auto-boxing
		   obj7.add((byte) 99);
		   obj7.add((byte) 78);
		   obj7.add((byte) 788999);
		  
		   System.out.println(obj7);
		   
		   Collection<Float> obj8 = new ArrayList<Float>();
		   
		   obj8.add(null);
		   obj8.add((float) 90);
		   obj8.add((float) 67);
		   obj8.add((float) 890);
		   
		   Collection<Long> obj9 = new ArrayList<Long>();
		   
		   obj9.add(null);
		   obj9.add((long) 1);
		   obj9.add((long) 1);
		   obj9.add((long) 0);
		   System.out.println(obj9);
		   
		   Collection<Short> obj10 = new ArrayList<Short>();
		   
		   obj10.add((short) 64);
		   obj10.add((short) 90);
		   obj10.add((short) 67);
		   obj10.add((short) 890);
		   
	 Collection<BigInteger> obj6 = new ArrayList<BigInteger>();
		   
		   
	 Iterable<Integer> obj11 = new ArrayList<>(); // Iterable is the parent interface of collection interface
		   
	  
	   //Iterable interface doesnot contains collections method- check in oracle apis
	 
	   // Iterable contains iterator() , spliterator(), methods
	 
	    // below implementation of iterator() method
	 
		Iterator<Short> values =  obj10.iterator();
		
		
		 boolean value1 = values.hasNext(); // hasNext() method checks current value and return boolean type .. not next value 
		   
		  System.out.println(value1); 
		  
		  Short value12 =   values.next();
			 
			 System.out.println(value12); // next() method returns current value only not next value of collection interface 
            
		 while(values.hasNext()) {
		
			  // values.remove(); error we cannot use remove() method before next() method
			  
			
			    
			 //  values.remove();
			 
			// System.out.println(values); // we will get only references of objects 
			 
			// System.out.println(obj10);  
			
			  values.next(); // inside whileloop checks by leaving first element and prints the total values by (total number of elements -1) times
			  values.remove();
			
			//System.out.println(obj10);
			 
		 }
		 
	        System.out.println(obj10);
		   
	       // System.out.println(obj11); 
	        
	        
	        Collection<Integer> col3 = new ArrayList<Integer>();
	        
	        col3.add(1);
	        col3.add(2);
	        col3.add(3);
	        col3.add(4);
	        
	        Collection<Integer> col4 = new ArrayList<Integer>();
	        
	        col4.add(10);
	        col4.add(11);
	        col4.add(12);
	        col4.add(13);
	        col4.add(4);
	        
	        
	        col3.retainAll(col4); // retains all the elements which are common in two collections
	      
	        System.out.println(col3);
	        
	        col4.retainAll(col4);
	        
	        System.out.println(col4);
	        
	        col3.retainAll(col4);
	        
	        System.out.println(col3);// it will removes all the elemets which are contains in two collections 
	       
	        col3.retainAll(col4);
	        
	        System.out.println(col4);
	        
	        
	        
	        
	        
	        
	        
	        
	        
	}

}
