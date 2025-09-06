package com.Stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TestStreamExp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//filter(Predicate)
		List<String> s = Arrays.asList("Venkatesh", "Suresh","Venkatesh", "Harish", "Virat", "Dhoni");
		
		 List<String> s1 = s.stream()
				           .filter(g->g.contains("sh"))
				           .distinct()
				           .sorted()
				           .collect(Collectors.toList());
				           
		                   
		         System.out.println(s1); 
		                

	}

}
