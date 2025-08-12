package com.Interface;

public interface interface1 {

	public static void method1() {

		System.out.println("method1");

	}

	// abstract method
	abstract void method();

	
	// default method writing and implements also inside the interface
	public default int method4() {

		// calling private methods inside the default method
		
		System.out.println("default method");
		
		method5();
		return 0;

	}

	private void method5() {
		
		System.out.println("method 5");

	}
	
	public int method6(); 
	

	public class venky {

		static void method2() {

			System.out.println("method2");
		}

		// implementing abstract method inside the innerclass(nested class) and we can
		// call this method using objectreference and class name

		void method() {

			System.out.println("abstract method");
		}

		// writing non static methods inside the innerclass
		void method3() {

		}

	}

	public static void main(String[] args) {

		method1();

		interface1.venky innerObject = new interface1.venky();

		innerObject.method2(); // calling static methods using innerclass reference variable
		
		venky.method2(); // 

		innerObject.method();// calling abstract method using innerclass reference variable(object)

		venky.method2(); // calling abstract method using innerclass name

	}

}
