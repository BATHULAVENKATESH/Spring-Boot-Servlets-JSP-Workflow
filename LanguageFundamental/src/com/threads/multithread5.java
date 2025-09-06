package com.threads;

public class multithread5 implements Runnable  {
	
	public static void main(String[] args) {
	
		multithread5 v = new multithread5();
		
		// v.start(); start method cannot be there in Runnable interface
		
		Thread t = new Thread(v); // so here without V object passing to the thread constructor we should not start the method which is there inside the thread class for that we have to go to thread constrctor and pass it in  
		
		t.start();
		
		for(int i=0;i<10;i++) {
			System.out.println(i);
		}
	}
	
	@Override
	public void run() {
		System.out.println("run method");
	}
}
