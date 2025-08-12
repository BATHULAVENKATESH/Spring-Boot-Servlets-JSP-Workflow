package com.java8;

interface inter11 {
	
	void m1();
}

interface inter12 extends inter11{
	
	void m1();
	
}

interface inter123 extends inter11, inter12{
	

}

public class TestDemo2 {
	
	public static void main(String[] args) {
		
		inter12 i1 = ()->
		{
			System.out.println("enter values");
			
		};	
		i1.m1();
		
	}

}
