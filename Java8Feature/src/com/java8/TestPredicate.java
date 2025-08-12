package com.java8;

import java.util.function.Predicate;

public class TestPredicate {
	
	// static  Predicate<Integer> p1 = (i) -> i%2 == 0;

	public static void main(String[] args) {
		
		Predicate<String> s1 = (s) -> s.contains("h");
		
		String s2 = "Venkatesh";
		
		String s3 = "Suresh";
		 
		System.out.println(s1.test(s2));
		 
		System.out.println(s1.test(s3));
	}

}
