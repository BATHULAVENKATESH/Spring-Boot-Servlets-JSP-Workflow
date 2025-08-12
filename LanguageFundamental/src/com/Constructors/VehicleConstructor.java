package com.Constructors;


public class VehicleConstructor extends CycleConstructor{
	
	int a=10;
	int b=67;
	
	VehicleConstructor(){
		
		
		System.out.println("the vehicle value ");
		
	}
	
	
	VehicleConstructor(int a , int b){
		
		this();
		
		System.out.println("the virat");
	}
	
	
	
	public static void main(String[] args) {
		
		// for every creation of child class object  it will call parent constructor 
		
		VehicleConstructor v = new VehicleConstructor();
		
	//	VehicleConstructor vv = new VehicleConstructor(12,34);
		
		
		
	}
	
	
}
