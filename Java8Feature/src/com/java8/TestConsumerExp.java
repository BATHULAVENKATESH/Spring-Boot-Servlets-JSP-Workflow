package com.java8;

import java.util.function.Consumer;

public class TestConsumerExp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Consumer<Integer> t1 = (u) -> {

			System.out.println(u);
			System.out.println(u);
			
			// you caanot write anything without print

		};

		int i = 10;

		t1.accept(i);

	}

}
