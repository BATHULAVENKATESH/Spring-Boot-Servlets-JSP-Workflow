package com.Typesofmethods;

public class TestDemoMethodreturnwithint {

	public static void main(String[] args) {
		
		
		char a =65;
	 //  byte  a =20;
		byte  b=39;
		
        int n = a+b;
		
		char m= 'A';
		
		char s = 'B';
		
		int k = m+s; // accepted but not accepted in method 
		
	//	char v=m+s; // not accepted 
		
		
		
	
		
		
		
		System.out.println(venky(10,20));
		
		// System.out.println(naga(34,56));n  implicitly conversion cannot possible
		
		// System.out.println(vcube('A','B'));
	//	char t = 65;
		
		// char t1=67;
		
		
		
		int aa = vcube('A','b');
		
		System.out.println(aa);
		
		
	
	}
	
	static int  venky(int b, int c) {
		
		int a = b+c;
		return a;
	}
	
	
	static int naga(byte a,byte b) {
		
		int c=a+b; // implicitly conversion cannot possible
			
		
		return c;
		
	}
	  static  int vcube(char c, char d) {  // 
     	int  f = c+d;
	
    	return f;
		
   }

}
