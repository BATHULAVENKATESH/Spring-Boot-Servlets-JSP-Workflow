package com.Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestLaptop {

	public static void main(String[] args) {
		
		Laptop l2 = new Laptop("Dell", 90000.00, 16);
		Laptop l3 = new Laptop("Macc", 120000.00, 12);
		Laptop l4 = new Laptop("HP", 60000.00, 8);
		
		List<Laptop> l1 = new ArrayList<Laptop>();
		
		l1.add(l2);
		l1.add(l3);
		l1.add(l4);
		
	
		System.out.println("Before sorting");
		
		for(Laptop laptop : l1) {
			
			System.out.println(laptop);
		}
		
		System.out.println("after sorting");
		
		Collections.sort(l1);
		
		for(Laptop laptop : l1) {
			
			System.out.println(laptop);
		}
		

	}

}
