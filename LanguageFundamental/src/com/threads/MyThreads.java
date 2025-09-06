package com.threads;

public class MyThreads extends Thread {
	

	public void run() {
		
	for(int j=1;j<5;j++) {
		
		System.out.println("run method");
	}
	
 }
	public static void main(String[] args) {
		
		MyThreads vs = new MyThreads();
		
		vs.start();
		
		for(int i=1;i<5;i++) {
			System.out.println("main thread");
		}
		
		vs.start();// we cannot start thread which is already started hence will get, java.lang.IllegalThreadStateException
	}
	
	
}


