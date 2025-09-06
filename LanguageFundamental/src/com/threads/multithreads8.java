package com.threads;

public class multithreads8 extends Thread {
	
	public void run() {
		
		System.out.println("child run method executed by"+Thread.currentThread().getName()+"thread");
		
	}

	public static void main(String[] args) {
	
		multithreads8 v = new multithreads8();
		
		v.start();
		
		System.out.println("main method executed "+Thread.currentThread().getName()+"thread");

	}

}
