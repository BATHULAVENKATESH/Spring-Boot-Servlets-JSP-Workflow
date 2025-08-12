package com.java8;

import java.util.function.Supplier;

import javax.xml.crypto.Data;

import java.util.Date;

public class TestDemo8 {

	public static void main(String[] args) {
		
		//Supplier
		Supplier<String> s11 = ()-> new String("Srikanth Java");
		System.out.println(s11.get());
		
	    Supplier<Date> s = () -> new Date();
	    System.out.println(s.get());
		
		Supplier<String> s1 = () -> new String("Srikanth Java");
		System.out.println(s1.get());
		
		Supplier<String> s2 = () -> {
			String otp = "";
			
			for (int i = 0; i < 6; i++) {
				otp = otp + (int) (Math.random() * 10);// 0>=num<1
			}
			return otp;
		};
		
		System.out.println(s2.get());
	}
}
