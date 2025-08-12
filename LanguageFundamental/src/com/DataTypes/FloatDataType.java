package com.DataTypes;

public class FloatDataType {
	
     float f1 ;
     
     float f2 =  -3.4E3f;
     
     float f3 = 3.4E37f;

    		 
     // range  -3.4E38 to 3.4E38
     
     // we cannot do type casting because float is out of range error will appear
     
	
	public static void main(String[] args) {
		
		
		FloatDataType t5 = new FloatDataType();
		
	
		System.out.print("the value" +t5.f1);
		
		System.out.print("the value" +t5.f2);
		
		System.out.print("the value" +t5.f3);
		

	}

}
