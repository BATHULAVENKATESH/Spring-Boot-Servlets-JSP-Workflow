package com.java8;

import java.util.function.BiPredicate;

public class BiPredicateExp {

	public static void main(String[] args) {

		BiPredicate<Integer, Integer> t1 = (u, u1) -> {

			Boolean b = u == u1;

			return b;

		};

		Boolean b2 = t1.test(12, 12);

		System.out.println(b2);

	}

}
