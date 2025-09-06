package com.EncapsulationWithAbstraction;

public interface AbstractionWithInterface {
	
/*	- interface is a keyword to create interfaces..
	- interface is a Blueprint of a class ..
	- interface is a SRS (Service Requirement Specification) but not implementation.
	- interface is a contract between the client and developers.
	- For interfaces we cannot create Objects.
	- interface methods will be implementing by classes when we use implements keyword for class.
*/
	
	
	// by default all variables in interface public static final
			
	final public static int a = 100;
	
	// no implementation for interfaces
	
	// by default all methods in interfaces public abstract
	// Abstract methods do not specify a body in interfaces
	// Declaration or Specification but not Implementation
	
     public abstract void eat();
	
	 public abstract void sleep();
	
	 public abstract void walk();
	 
	 
		// Yes we can have main method in interfaces from 1.8 onwards
		// If we want to run interfaces we can run ...
	 
	 public static void main(String[] args) {
		 
		//stractionWithInterface interfaceobject = new bstractionWithInterface(); we cannot create a object for interface
		 
		breath();
		 
		 
	 }
	 
		// static methods provides in interface for achieving constant behavior for all
		// the classes
		// static methods we cannot override.
		public static void breath() {
			System.out.println("Every animal must breath ");
			
		}
	
		
//		private methods introduced in 1.9 version for providing common functionalities
//		these methods we can use only within the class, private methods should not be available for any other class.
//		We can access private methods only in default methods but not in static
		
		
		private void method1() {
			System.out.println("Hello method1 ");
		}
		
		
		// default methods
		// default methods must have the implementation
		// using default methods in interfaces we can achieve
		// Backward compatibility
		// And default methods we can override in the classes
		
		public default void run() {
			
			System.out.println("animal can run");
			method1();
			
		}
	
	
	

	
	
	}
	




