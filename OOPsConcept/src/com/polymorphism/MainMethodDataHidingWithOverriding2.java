package com.polymorphism;

public class MainMethodDataHidingWithOverriding2 extends MainMethodDataHidingWithOverriding {

	
	// @Override  this is not possible
	public static void main(String[] args) {

		// It can only prints child class value but not parent class
		// main method is also static and we are going to ovverriding static method
		// hence static methods can hide data of parent class once they override them without using @ovverride annotation which is main point
		// if we use @override  annotation  we will get error
		// static methods cannot possible to override with @override annotation.

		System.out.println("hi this is main method2");

	}

}
