package com.java8;

import java.util.function.Function;

public class TestFunction {

	public static void main(String[] args) {

		Function<Integer, Integer> s = (r) -> r + 12;
		
		

		System.out.println(s.apply(12));

	}

}
