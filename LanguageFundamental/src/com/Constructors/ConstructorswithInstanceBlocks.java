package com.Constructors;

public class ConstructorswithInstanceBlocks {
	
	int a;
	
	int b;
	
	// instance block will execute how many times we create the object. 
	
	// constructor will execute only when we called it through parameters
	
	
	ConstructorswithInstanceBlocks(int a){
		
		System.out.println("the value12");
		
		
	}
      ConstructorswithInstanceBlocks(int b, int a){
		
		System.out.println("the value123");
		
		
	}
       ConstructorswithInstanceBlocks(int c, int h,int j){
	
	System.out.println("the value1234");
	
	
    }
	
	{
		
		System.out.println("instance block one");
	}
	
	{
		System.out.println("instance block two");

	}
	


	public static void main(String[] args) {
		
		
		
		ConstructorswithInstanceBlocks vv = new ConstructorswithInstanceBlocks(23);
		
		ConstructorswithInstanceBlocks vb = new ConstructorswithInstanceBlocks(9,8);
		
	    ConstructorswithInstanceBlocks vc = new ConstructorswithInstanceBlocks(0,0,0);
		
		
	}
	
	
	
	

}
