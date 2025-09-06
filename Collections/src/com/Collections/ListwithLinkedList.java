package com.Collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class ListwithLinkedList {

	public static void main(String[] args) {
		
        List li = new ArrayList<>();
        
        List li2 = new LinkedList<>();
        
        
        // Number of ways to implementiong List using LinkeList 
        
        List<Integer> li3 = new LinkedList<Integer>();
        List<Byte> li4 = new LinkedList<Byte>();
        List<Short> li5 = new LinkedList<Short>();
        List<Float> li6 = new LinkedList<Float>();
        List<Long> li7 =new LinkedList<Long>();
        List<Double> li8 = new LinkedList<Double>();
        
        List<Integer> li9 = new LinkedList<>();
        List<Byte> li10 = new LinkedList<>();
        List<Short> li11 = new LinkedList<>();
        List<Float> li12 = new LinkedList<>();
        List<Long> li13 =new LinkedList<>();
        List<Double> li14 = new LinkedList<>();
        
        List l15 = new LinkedList<>();
        List l16 = new LinkedList<>();
        List li17 = new LinkedList<>();
        List li18 = new LinkedList<>();
        List li19 =new LinkedList<>();
        List li20 = new LinkedList<>();
        
        // implementing linkedlist class
        LinkedList<Integer> li21 = new LinkedList<>();
        LinkedList<Byte> li22 = new LinkedList<>();
        LinkedList<Short> li23 = new LinkedList<>();
        LinkedList<Float> li24 = new LinkedList<>();
        LinkedList<Long> li25 =new LinkedList<>();
        LinkedList<Double> li26 = new LinkedList<>();
        
        
        // Data Structutre for linkedlist is  
         List<Integer> li27 = new LinkedList<Integer>();

         li27.add(null); // null inerstion possible
         
         li27.add(21);
         li27.add(22); // duplicates are allowed
         
        li27.add(0, null);
        
        li27.add(1,56);  // index based insertion using 
        
        li27.addFirst(89);
        li27.addLast(90);
        
      boolean check =  li27.contains(21);
        
      System.out.println(check);
      
       Object le = li27.get(2);
       
       System.out.println(le);
       
      Integer lie = li27.getFirst();
      
      System.out.println(lie);
      
      Integer lastobject = li27.getLast();
      
      System.out.println(lastobject);
      
      Integer ki = li27.removeFirst();
      
      System.out.println(ki);
      
       Integer kl = li27.removeLast();
      
       System.out.println(kl);
       
       Iterator<Integer> itr= li27.iterator(); // unniversal cursor will present everywhere sny collection
            
       System.out.println();
            
        
       System.out.println(li27); 
 

        
	}

}
