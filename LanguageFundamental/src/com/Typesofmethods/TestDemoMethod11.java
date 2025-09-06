package com.Typesofmethods;

public class TestDemoMethod11 {

	public static void main(String[] args) {
		
		
		char a = 'A';
		
		char b = 'B';
		
		// char c = a+b; // error cannot convert from int to char
	
	TestDemoMethod11 vv = new TestDemoMethod11 ();
	
	vv.method1(10,20);
	
	vv.method11(110, 220);
	
	
	
	// vv.method12(45, 34); // the method method12(byte, byte) in the type TestDemoMethod11 is not applicable for the arguments (int, int)
	
	vv.method13('A', 'B');
	
	vv.method14('A','B');
	
	}
	
	
	
	

	 void method1(int b , int a) {
		 
		 int c = a+b;
		 
		 System.out.println(c);
	}
	 
    void method11(int a , int b) {
		 
		 int c = a+b;
		 
		 System.out.println(c);
	}
    
    void method12(byte a, byte b) {
    	
    	// byte c = a +b; // cannot convert from integer to byte
    	
    	int c = a + b; // error at calling 
    	
    	System.out.println(c);
    	
    	
    }
    
    void method13(int a , int b) {
    	
    	int c = a+b;
    	
    	System.out.println(c);
    	
    	
    }
    
    void method14(char a , char b) {
    	
    	// char c = a+b; // arguments are taking the values 
    	
    	
    	System.out.println("tj");
    }
	

	

}
