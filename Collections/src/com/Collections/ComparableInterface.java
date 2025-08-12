package com.Collections;

import java.util.TreeSet;

public class ComparableInterface {

	public static void main(String[] args) {
		
		TreeSet t = new TreeSet();
		
		// only wraper classes and String class is implemented comparable interface already
		
		// below is string buffer hence we will get classcastexception
		// if we don't want to get exception we need to implements comparable interface
		
		t.add(new StringBuffer("A"));
		t.add(new StringBuffer("Z"));

		t.add(new StringBuffer("E"));

		t.add(new StringBuffer("K"));
		t.add(new StringBuffer("B"));

		
		System.out.println(t);

	}

}
