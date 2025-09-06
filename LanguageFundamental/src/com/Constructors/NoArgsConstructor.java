package com.Constructors;

//If you have already only parameterized constructor
//and if we want to create an Object without passing values
//we must need to have no arg constructor otherwise we will get CE.
public class NoArgsConstructor extends CarConstructor {
	int empAge;
	int empSal;

//	// parameterized constructor
	NoArgsConstructor(int empAge, int empSal) {
		this.empAge = empAge;
		this.empSal = empSal;
	}

	// No arg constructor
	public NoArgsConstructor() {
		// super();
		System.out.println("Hello no arg from employee!!");
	}

	public static void main(String[] args) {
		NoArgsConstructor e3 = new NoArgsConstructor();
		NoArgsConstructor e1 = new NoArgsConstructor(42, 10000);
		NoArgsConstructor e2 = new NoArgsConstructor(32, 10000);
//
		System.out.println(e1.empAge);
		System.out.println(e1.empSal);
////
		System.out.println(e2.empAge);
		System.out.println(e2.empSal);
//
		System.out.println(e3.empAge);
		System.out.println(e3.empSal);
	}
}
