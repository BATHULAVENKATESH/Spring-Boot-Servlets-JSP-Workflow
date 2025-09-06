package com.threads;

public class multithreads7 extends Thread {

	public static void main(String[] args) {
		
		System.out.println(Thread.currentThread().getName());//main
		
		multithreads7 v = new multithreads7();
		
		System.out.println(v.getName());//JVM will provide default name, like Thread-0 his wish
		
		Thread.currentThread().setName("Pawan Kalyan");
		
		System.out.println(Thread.currentThread().getName());//Pawan Kalyan
		

	}

}
