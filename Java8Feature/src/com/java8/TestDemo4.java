package com.java8;

import java.util.function.Predicate;

public class TestDemo4 {
	

	public static void main(String[] args) {
		//Predicate example
		 Predicate<Integer> p1 = (i) -> i%2 == 0;
		 System.out.println(p1.test(15));
		 System.out.println(p1.test(10));
		 
		 Predicate<String> p2 = (s) -> s.contains("h");
		 Predicate<String> p3 = (s) -> s.length() > 5;
		 
		 Predicate<String> p4 = p2.or(p3);
		 
		 String[] names = {"hee", "hey" ,"hui", "ee"};
		 
		 for(String name: names) {
			 
			 if(p4.test(name)) {
				 
				 System.out.println(name);
			 }
		 }

	}

}
