package com.Typesofmethods;

public class TestDemoMethods12 {

	public static void main(String[] args) {
		
		TestDemoMethods12 vc = new TestDemoMethods12();
		
	   //vc.venky(34,67); // not applicable for the argument (char, char)
		
		vc.venky('A', 'B');
		
		vc.venky1('A', 'B');
		
		vc.venky1('\u0000', '\uffff'); // 65,535
		
		int a = 'A'; // converting ASCII code into integer and giving value
		
		char b = 'A'; // gives directly 'A'
		
		System.out.println(a);
		
		System.out.println(b);
		
		char a1 =65;
		
	}
		
      	void venky(char c , char b) {
			
		int d = c+ b; 
			
			System.out.println(d);
			
		}
		
		void venky1(int a , int b) {
			
			int c = a+b; // converting into ASCII code and giving value
			
			System.out.println(c);
			
			
		}

	
}
