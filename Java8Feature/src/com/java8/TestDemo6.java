package com.java8;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

// public class TestDemo6 implements Comparator<Integer>{	
//	@Override
//	public int compare(Integer o1, Integer o2) {
//		
//	if(o1<o2) {
//		
//		return 1;
//	}
//	else if(o1<o2) {
//		return -1;
//	}
//	else {
//		return 0;
//	}
// }

   public class TestDemo6{
	   
	public static void main(String[] args) {
		
		ArrayList<Integer> a1 = new ArrayList<Integer>();
			
			a1.add(0);
			a1.add(2);
			a1.add(1);
			a1.add(3);
			a1.add(5);
			
			
			Comparator<Integer> c1 = (o1,o2)->(o1<o2?1:o1>o2?-1:0);
			
			System.out.println(a1);
			//Collections.sort(a1,c1);
			//System.out.println(a1);
  }
}
