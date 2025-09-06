package com.java8;

import java.util.function.BiConsumer;

public class BiConsumerExp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		BiConsumer<Integer, Integer> t1 = (u, u1) -> {

			// System.out.println(u);

			for (int i = 0; i < u + u1; i++) {

				System.out.println(i);

			}

			// System.out.print(t1.accept(u, u1));

		};

		t1.accept(12, 15);

	}

}
