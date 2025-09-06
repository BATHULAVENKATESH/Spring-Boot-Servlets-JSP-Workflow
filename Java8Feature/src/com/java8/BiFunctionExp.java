package com.java8;

import java.util.function.BiFunction;

public class BiFunctionExp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		BiFunction<Integer, Integer, Integer> v1 = (u, u1) -> {

			return u + u1;

		};

		System.out.println(v1.apply(12, 13));

	}

}
