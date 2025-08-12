package com.Typesofmethods;

public class TestDemoMethod15 {
	
	void m1(long a) {
		
		System.out.println(a);
		
	}
	
	void m2(byte b) {
		
		System.out.println(b);
		
	}
	
	void m3(short c) {
		
		System.out.println(c);
	}

	public static void main(String[] args) {
		
		TestDemoMethod15 vb = new TestDemoMethod15();
		
		vb.m1(80987678);
		
		byte b = 67;
		vb.m2(b);
	
		byte c = 90;
		vb.m3(c);
		
		
		

	}

}
