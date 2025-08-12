package com.String;

public class TestDemo2 {

	public static void main(String[] args) {
		
		//Note : If we creates String Literals, it will create only object in String constant pool.
		///If we creates String Object, it will create two objects, whereas one  in String constant pool and another one in Heap Area..
		//== operator is always comparing the addresses of the object but not content.
		//.equals is method is String class which compares the content of the String but not addresses.
		
		String s = "Venky";
		
		String s1 = "Venky";
		
		System.out.println(s);
		
		System.out.println(s1);
		
		
		if(s==s1) {
			
			System.out.println("Both are same"); // true Becoz two string values refers to same(one) string value in SCP	
		}
		else {
			
			System.out.println("Both are not same");
		}
		
		if(s.equals(s1)) {
			
			System.out.println("both strings are same");
			
		}
		else {
			
			System.out.println("both strings arw not same");
		}
		
	  // these two creates two diff objects in heap area 
		
		String s2 = new String("venky");
		
		String s3 = new String("venky");
		
		if(s2==s3) {
			
			System.out.println("Both are same");
		}
		else {
			
			System.out.println("both are not same"); // both are not same becoz it will creates two diff objects in heap area along with scp also
		}
		
		
		if(s2.equals(s3)) {
			
			System.out.println("both strings are same");
		}
		
		else {
			
			System.out.println("both strings are not same");
		}
		
		
		// we have read from above that once we create string object it will create one object in heap as well as scp. 
		// then these two scp and heap value are same or not?
		
		String s4 = new String("venky");
		
		String s5= "Venky";
		
		if(s4==s5) {
			
			System.out.println("both are same");
		}
		
		else {
			
			System.out.println("both are not same"); // both are not same
		}
		

	}

}
