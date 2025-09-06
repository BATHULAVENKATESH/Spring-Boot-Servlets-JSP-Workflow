package com.String;

public class TestDemo4 {

	public static void main(String[] args) {
		
		// Two objects will be created one in heap area and another one in scp
		
		String s = new String("venky");
		
		// only one object will be created in scp 
		
		String s1 = "virat";
		
		String s3 = "virat";
		
		// zero objects will create in scp for this statements
		
		String s2 = "venky";
		
		
		
		System.out.println(s==s1); // false
		
		System.out.println(s1==s3); // true
		
		
	}

}
