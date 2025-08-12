package com.Inheritance;

public class ImplementClass implements Interf1,Interf2 {
	


	public static void main(String[] args) {
		
		//ImplementClass obj = new ImplementClass();
		Interf1 f=(Interf1)new ImplementClass();
		f.m1();
		
	//	obj.m1();
			
	}

	@Override
	public void m1() {
	
		Interf2.super.m1();
		
	}

}
