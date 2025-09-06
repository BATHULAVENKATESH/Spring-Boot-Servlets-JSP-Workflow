package com.Collections;

import java.security.KeyStore.Entry;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class MapwithHashMap {

	public static void main(String[] args) {
		//Map is inteface here his one of class hashmap using it we are implementing
	    // internally hashset is also stores on the basis of map<key,value>
		// Hashmap works on the bases of hashcodes and hashtable
		
		Map<Integer, String> m = new HashMap<>();
		
		//put(): Associates the specified value with the specified key in this map.
		m.put(1, "virat");
		m.put(4, "GG");
		m.put(9, "kohli");
		m.put(4, "Yuviraj");
		m.put(5, "Hardik");
		m.put(0, "Bumrah");
		m.put(7, "NKR");
		m.put(0, "Chahal");
		
		//{0=Bumrah, 1=virat, 4=Yuviraj, 5=Hardik, 7=NKR, 9=kohli}
		System.out.println(m);
		
		Boolean b = m.containsKey(9);// chech  if specified key  is contains in map  or not, if return true else false
		
		System.out.println(b);
		
	    Boolean v =	m.containsValue("Yuviraj");
	    
	    System.out.println(v);
	   
	   // Inside Map we have Map.Entry Interface which contains below methods
	    
        Map m4 = new HashMap<>();
        
        //heterogeneous elements are allowed and its stores based on hashcodes of keys
        m4.put(5, "hash");
        m4.put("hashing", 8);
        m4.put("venky", 7);
        m4.put(1, "v");
       
       // m4.clear();// it removes all mappings from the map
        
       Set<Entry> entrie =m4.entrySet(); // no arguments
       
        Object element =  m4.get(5);
        // Returns the value to which the specified key is mapped,
        // or null if this map contains no mapping for the key.
     
        System.out.println(element);
       
    	Set keys= m4.keySet();// returns all keys in map
    	
    	System.out.println(keys);
    	
    	m4.remove(5);
    	
    	System.out.println(m4);
    	
    	Object rem = m4.remove(5); 
    	//Removes the mapping for the specified key from this map if present.
    	
    	System.out.println(rem);
        
    	boolean ob = m4.remove("venky", 7);
    	//Removes the entry for the specified key only if it is currently mapped to the specified value.
    	
    	System.out.println(m4);
    	
    	System.out.println(ob);
    	
    	m4.replace(1, "new_element"); // replacing specified key value with new entered value
    	
    	System.out.println(m4);
    	
    	int sizee = m4.size();
    	
    	System.out.println(sizee);
  
        Collection valuess= m4.values(); // returns total values       
        
        System.out.println(valuess);
          
  
	}

}
