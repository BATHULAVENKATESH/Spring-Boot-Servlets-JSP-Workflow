package com.statickeyword;

public class StaticBlocks {

	static int var = 10;

	int va = 12;

	{

		System.out.println("non static blocks");
		
	}

	static {

		System.out.println("static blocks");
	}

	void m1() {

		System.out.println("method1");
	}

	static void m2() {

		System.out.println("method2");
	}

	public static void main(String[] args) {

		StaticBlocks v = new StaticBlocks();

		m2();
		v.m1();
	

	}

}
