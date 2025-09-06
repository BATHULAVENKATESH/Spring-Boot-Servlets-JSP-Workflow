package com.java8;

import java.util.function.Consumer;

public class TestDemo7 {

	public static void main(String[] args) {

		// Consumer
		Consumer<String> c1 = (s) -> System.out.println(s);

		c1.accept("venky");

		// Performs this operation on the given argument.

	}

}
