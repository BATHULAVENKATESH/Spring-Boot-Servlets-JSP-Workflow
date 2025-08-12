package com.Constructors;

public class ThisOfKeywordUsage {
	
	
	// this() (this off) keyword is used to call the current object parameterized constructor 
	
	int a;
	
	String vs;
	
	void m1() {
		
		this.m2(10);
		
	}
	
	void m2(int a) {
		
		System.out.println("m2");
	}
	
	
	
	
	ThisOfKeywordUsage(){
		
		this(23,"venky");
		
		this.a=a;
		this.vs=vs;
		
		System.out.println(a+" "+vs);
		
		System.out.println("this Off keyword usage");
		
	}
	
	ThisOfKeywordUsage(int a , String name){
		
		System.out.println(a+" "+name);
		

		// System.out.println("this keyword usage2");
	}
	
	
	
	public static void main(String[] args) {
		ThisOfKeywordUsage v = new ThisOfKeywordUsage();
		
		v.m1();
	}

}
