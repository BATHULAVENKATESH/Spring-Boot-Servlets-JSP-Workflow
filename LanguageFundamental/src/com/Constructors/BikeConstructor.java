package com.Constructors;

public class BikeConstructor {
	
	int numid;
	
	String numval;
	
	
	BikeConstructor(){
		
		System.out.println("the value");
	}
	
	
	BikeConstructor(int a){
		
		int numid=12;
		
		String numval="String";
		
	  System.out.println(numid+" "+numval);
		
	}
	
	BikeConstructor(int numid, String numval ){
		
		
		this.numid=18;
		
		this.numval="yyy";
		
		System.out.println(numid+" "+numval);
		
	}
	

	public static void main(String[] args) {
		
		BikeConstructor vb = new BikeConstructor();
		
		BikeConstructor vv= new BikeConstructor(100);
		
		BikeConstructor vk= new BikeConstructor(100,"venky");
		
		
		
	}

}
