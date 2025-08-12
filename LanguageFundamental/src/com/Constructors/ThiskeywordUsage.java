package com.Constructors;

public class ThiskeywordUsage {
	
	int a;
	String name;
	
	ThiskeywordUsage(){
		
		// this keyword is used to access the fields of current object 
		
		this.a=a;
		this.name=name;
		System.out.println(a+" "+name);
		System.out.println("the this keyword usage");
	}
	
	ThiskeywordUsage(int a , String name){
		
		
		this.a=a;
		this.name=name;
		
		System.out.println(a+" "+name);
	}

	public static void main(String[] args) {
		
	ThiskeywordUsage vv = new ThiskeywordUsage();
		
	 ThiskeywordUsage v = new ThiskeywordUsage(6,"venky");
		
		
		
		
		
	}

}
