package com.Typesofmethods;

public class TestDemoMethod14 {

	public static void main(String[] args) {
		
	
		// char a= 'A';
		
		 // char b='B';
		
	int a =	venky('A','B');
	
	System.out.println(a);
	
	System.out.println(vcube('A'));
	
	 double x =d(1000000);
	 
	 System.out.println(x);
	 
	 Object f =f("String", "String2");
	 
	 System.out.println(f);
	 
	 Integer b = wrapper(2);
	 
	 System.out.println(b);
	 
	 System.out.println(wrapper1(78,56));
	 
	// int v = g(67,13); .// error cannot convert byte to int
	 
	 byte d = 12;
	 
	int k = h(d);
	
	System.out.println(k);
	
	Byte m = 7;
	 
	l(m);
	
	System.out.println(m);
	
	// for every method arguments will taken as int type once we passed values into it for that we have to declare them before using variables
	
	short h = 9;
	
	int l = k(h);
	
	System.out.println(l);
	
	
	// cls("String");
	
		System.out.println(cls("String"));
		
		// Object tt = "String";
		
		Object  mm = st("String", "String");
		
		 System.out.println(mm);
		 
		 String mmm = st("String","String");
		 System.out.println(mmm);

	}
	
	public static  int venky(int a, int b) {
		int c = a+b;
		
		System.out.println('#');
		
		return c;
	}
	
	public static int vcube(int a) {
		
		return a;
		
	}
	
	
	static double d(double d) {
		return d ;
	}
	
	// String type to Object Type
	
	static Object f(String s, String s1) {
		
		return s+s1;
	}
	
	// type mismatch object type cannot convert into string type
	
  // static String h(Object s, Object c) {
		
	//	String u= s;
		
	//	return u ;
	// }
	
	
	
	
	
	
	// Primitive type to Wrapper Object --> Auto Boxing
	
	static Integer wrapper(int h) {
		
		
		return h;
		
	}
	
	// Wrapper Object type to Primitive Type -->Auto Un-boxing 
	
	static int wrapper1(Integer a , Integer b) {
		
		return a;
	}
	
	
	static Integer g(Byte b, Byte c) {
		
		Integer d = b+c;
		
		
		
		System.out.println(d);
		
	     return d;
		
	}
	
	
	static int h(byte b) {
		
		int v = b;
		
		
		return v;
	}
	
	static Byte l(byte b) {
		
		Byte c = b;
		
		return c;
	}
     
	static Short k(short j) {
		
		Short r = j;
		
		
		return r;
	}
	
	static String cls(String st) {
		
		String s = st;
		
		
		return s;
		
	}
	
	static String st(Object t,Object y) {
		
	  Object b = t;
		
		Object n = y;
		  
		
		
		return 	n+" "+b ;
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
