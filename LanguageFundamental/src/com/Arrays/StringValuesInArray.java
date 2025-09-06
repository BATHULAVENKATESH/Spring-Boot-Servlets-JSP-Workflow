package com.Arrays;

public class StringValuesInArray {

	public static void main(String[] args) {

		String[] st = new String[3]; // the maximum value an array can be taken is @2147483647

		st[0] = "venky";
		st[1] = "gfg";
		st[2] = "greesh";
		st[3] = "uday";
		st[4] = "sai";


		for (int i = 0; i < 5; i++) {

			System.out.println(st[i]);
		}
		
		// Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 3
		// out of bounds for length 3
		// at com.Arrays.StringValuesInArray.main(StringValuesInArray.java:12)


		
		String[] stt = new String[-3];

		System.out.println(stt);
		
		// Exception in thread "main" java.lang.NegativeArraySizeException: -3
		// at com.Arrays.StringValuesInArray.main(StringValuesInArray.java:24)
		
		
		
	

		String[] vs = new String[5];

		vs[0] = "venky";
		vs[1] = "gfg";
		vs[2] = "greesh";

		for (int i = 0; i < vs.length; i++) {

			System.out.println(vs[i]);

		}
	// out put : 
	//	venky
	//	gfg
	//	greesh
	//	null
	//	null
		
		
		String[] v = new String[4]; 
		
		for(int i=0; i<v.length;i++) {
			
			System.out.println(v[i]);
		}
		
	//	null
	//	null
	//	null
	//	null  output for without  of values in array 
		
		
		
	//	String[] k = new String[]; compulsory need to mention values
		
		
		
		

		
		
		
	}

}
