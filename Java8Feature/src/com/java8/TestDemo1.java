package com.java8;

interface inter1 {

	void m1(int x);
}

interface inter2 {

	void m2();
}

interface inter3 {

	int m3(int x, int b);

}

interface inter4 {

	int m4(int x, int g);
}

public class TestDemo1 {

	public static void main(String[] args) {

		// calling argument type
		inter1 i = (int a) -> System.out.println("hii welcome to java8 features");
		i.m1(7);

		// calling no arguments
		inter2 i2 = () -> System.out.println("interface2");
		i2.m2();

		inter3 i3 = (int a, int b) -> {
			a = 18;
			b = 10;
			System.out.println(a + b);
			return a + b;
		};

		int value = i3.m3(3, 7);
		System.out.println(value);

		inter4 i4 = (int h, int k) -> {

			return h * k;

		};

		System.out.println(i4.m4(6, 0));

	}
}
