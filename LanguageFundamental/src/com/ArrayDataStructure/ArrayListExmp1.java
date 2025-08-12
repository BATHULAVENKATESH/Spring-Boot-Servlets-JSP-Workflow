package com.ArrayDataStructure;

import java.util.ArrayList;

public class ArrayListExmp1 {

	public static void main(String[] args) {
		
		ArrayList<Integer> list = new ArrayList<Integer>(1); // ArrayList can take as any size and it will dynamic resize 
		
		list.add(12);
		list.add(56);
		list.add(45);
		
		System.out.println(list);
		

	}

}
