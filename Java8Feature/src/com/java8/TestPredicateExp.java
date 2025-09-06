package com.java8;

import java.util.function.Predicate;

public class TestPredicateExp {

	public static void main(String[] args) {

		Predicate<Integer> t1 = (u) -> {

			boolean result = u % 2 == 0;
			// System.out.println("this is result" +result);
			return result;
		};

		Predicate<Integer> t2 = (u) -> u + u == 10;

		for (int u = 0; u <= 9; u++) {

			System.out.println(t2.test(u));
		}

		Predicate<String> t3 = (s) -> s.contains("sh");

		String[] str = { "Virat", "Venkatesh", "UdayKiran" };

		for (int i = 0; i < str.length; i++) {

		         
		}

		boolean b = t1.test(6);

		System.out.println(b);

	}

}
