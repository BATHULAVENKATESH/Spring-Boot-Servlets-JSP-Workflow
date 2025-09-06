package com.threads;

public class multithread4 extends Thread{
	
	public void run() {
		
		System.out.println("run method");
		
	}

	public void start() {
	
		super.start();
		System.out.println("start method1");
	}

	
	public static void main(String[] args) {
		
		multithread4 b = new multithread4();
		
		b.start();
		System.out.println("main method");
	

	}


}
