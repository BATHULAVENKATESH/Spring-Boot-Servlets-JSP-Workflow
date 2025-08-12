package com.Constructors;

public class TestConstructor {
	
	
     TestConstructor(TestConstructor somevalue){
		System.out.println("obj1");
	
	}

	public TestConstructor(int i) {
		
		System.out.println(8);
		
	}

	public static void main(String[] args) {
		
		TestConstructor obj = new TestConstructor(new TestConstructor(6));

	}

}
