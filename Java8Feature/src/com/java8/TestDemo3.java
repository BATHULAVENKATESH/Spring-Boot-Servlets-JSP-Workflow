package com.java8;


@FunctionalInterface
interface inter6 {

	void m1();

}

@FunctionalInterface
interface inter7 {

	void m2();

}

@FunctionalInterface
interface inter8 extends inter7{

	
}

public class TestDemo3 {

	public static void main(String[] args) {

		inter7 ref = () -> {

			System.out.println("interf1 executed");
		};

		ref.m2();
		
		inter8 ref2 =()->{
			
			System.out.println("inter8 executed");
		};
		
		ref2.m2();
		
	}

}
