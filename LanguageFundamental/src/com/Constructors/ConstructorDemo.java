package com.Constructors;

public class ConstructorDemo {
	
	public  ConstructorDemo(){
	
		this(method(67));
		}
	
	private static int method(int i) {
		
		System.out.println(i);
		return i;
		
	}

	public ConstructorDemo(Object m) {
		
		// this(method(67));
	}

	public static void main(String[] args) {
		
		ConstructorDemo vs  = new ConstructorDemo(67);
		
		ConstructorDemo v  = new ConstructorDemo();
		

	}

}
