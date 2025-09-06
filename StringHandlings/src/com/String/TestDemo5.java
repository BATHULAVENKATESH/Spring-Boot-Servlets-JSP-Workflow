package com.String;

import java.util.Scanner;

public class TestDemo5 {

	public static void main(String[] args) {
		
		String s = "SrikanthJava";
		
		// It will return ascii codes at that index value - s[4]=a , a ascii code is 97 
		
		// it will return ascii codes of index - majorly return type is int.
		
		System.out.println(s.codePointAt(4));
		
		String s1 = "ABHI";// 65 66 ----90
		
		String s2 = "abhi";// 97 97 ----122
		
		System.out.println(s1.compareTo(s2)); // 65-97= -32
		
		//Concatenation can be done through this "concat method" it will add one string value with another
		
		String s3 = "Sandeep";
		
     	s3 = s3.concat("Siva").concat("Pawan").concat("Akash");
     	
		System.out.println(s3);

         //check the element is contains are  not in an array with contains method if contains return it.
		
		String[] names = { "Tarun Reddy", "Venkat Reddy", "Pawan", "Datta", "Akhil", "Arun" };
		
		for (String name : names) {
			
			if (name.contains("Reddy")) {
				
				System.out.println(name);
			}
		}
		
		// "equalsignorecase"
		
    	Scanner sc = new Scanner(System.in);
		
		
		System.out.println("enter user name");
		
		String uname = sc.nextLine();
		
		
		System.out.println("enter password");
		
		
		String pssword = sc.nextLine();
		
	
		if(uname.equalsIgnoreCase("ADMIN") && pssword.equals("admin1234")) {
			
			System.out.println("succesfully login");

		}
		else {
			
			System.out.println("succesfully rejected");
		}
		
		
		
		String s4 = "Java is Simple in Vcube ";
		
		
		System.out.println(s4.replace('a', 'A')); // it will replace a with A and return string
		
		
		System.out.println(s4.replaceAll(s4 , "venky is perfect")); // it will replace s4(total values) with venky is perfect
		
		
		System.out.println(s4.replaceFirst("is", "will be")); // it will replace is with will be
		
		
		String str = "virat kohli is don of cricket , he loves playing against australia";
		
		str=str.replaceAll( "is(.*)", "is simple");
		
		System.out.println(str);
		
		String s5 = "     venky is fan of virat    ";
		
		System.out.println(s5);
		
		System.out.println(s5.trim()); // it will only trim spaces at starting and ending
		
		s5 = s5.replaceAll("\s", ""); // it will remove spaces of each substring
		
		System.out.println(s5);

		

		
			
		
	}
}

