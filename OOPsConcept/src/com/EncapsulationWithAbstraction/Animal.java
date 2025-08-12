package com.EncapsulationWithAbstraction;

public interface Animal {
	
		// Yes we can have main method in interfaces from 1.8 onwards
		// If we want to run interfaces we can run ...
	
	
	    	public static void main(String[] args) {
			System.out.println("Hello main method from interface!!");
//			Animal al = new Animal();//Cannot instantiate the type Animal
			breath();
//			run();
		}
		
		
		// by default all variables in interface public static final
		
		final public static int a = 100;
		// by default all methods in interfaces public abstract
		// Abstract methods do not specify a body
		// Declaration or Specification but not Implementation
		
		
		void sound();
		public abstract void walk();
		public abstract void eat();
		public abstract void sleep();
		
		
//		private methods introduced in 1.9 version for providing common functionalities
//		these methods we can use only within the class, private methods should not be available for any other class.
//		We can access private methods only in default methods but not in static
		
		
		private void method1() {
			System.out.println("Hello method1 ");
		}
		// static methods provides in interface for achieving constant behavior for all
		// the classes
		// static methods we cannot override.
		
		public static void breath() {
			System.out.println("Every animal must breath ");
		}
		
		// default methods
		// default methods must have the implementation
		// using default methods in interfaces we can achieve
		// Backward compatibility
		// And default methods we can override in the same classes 
		
		public default void run() {
			System.out.println("Any animal can run !!");
			method1();
		}
	}

