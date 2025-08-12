package com.Typesofmethods;

import java.util.Scanner;

public class TestDemoMethods17 {
	
	static Scanner sc = new Scanner(System.in);
	
	int m1(byte a){
		System.out.println(a+"m1 byte value");
		return sc.nextInt();
		}

		float m2(int b){
		System.out.println(b);
		return 0;//sc.nextFloat();
		}

		double m3(float c){
		System.out.println(c);
		return m2(m1(sc.nextByte()));
		}

	public static void main(String[] args) {
		
		 System.out.println("enter value");
		
		TestDemoMethods17 obj=new TestDemoMethods17();
		System.out.println(obj.m3(sc.nextFloat()));	

	}

}
