package com.threads;

public class multithread9 implements Runnable {

	public static void main(String[] args) {
		
		// Thread priority starts  from 1 to 10. 
		//default priority for main thread is -5
		//default priority of child thread is same as parent priority if you have not explicitly defines 
		Thread.currentThread().setPriority(1); //  java.lang.IllegalArgumentException exception will rise
		
		System.out.println();
		
		multithread9 v = new multithread9();
		
		// Thread.currentThread().setPriority(10);
		System.out.println(Thread.currentThread().getPriority());
		
	
	}

	@Override
	public void run() {
		
		
	}

}

