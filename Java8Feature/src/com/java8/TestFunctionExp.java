package com.java8;

import java.util.function.Function;

public class TestFunctionExp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Function<Integer, String> t1 = (u) -> "This is Venky" +u;

		
		Function<Integer, String> t2 = (u) -> Integer.toString(u);

		Function<Integer, String> t3 = (u) -> u+"";

		for (int i = 0; i < 10; i++) {

			System.out.println(t3.apply(i));
		}

	}

}
