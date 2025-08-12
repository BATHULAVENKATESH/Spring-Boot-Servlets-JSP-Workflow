package com.Stream;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class TestForEachExp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> l =  Arrays.asList(1,2,4,8,9,3,5);
		
	//	l.stream().forEach(System.out::print);
		
		Consumer<Integer> c = s-> System.out.println("Heloo" +s);
		  l.stream().forEach(c);
	}

}
