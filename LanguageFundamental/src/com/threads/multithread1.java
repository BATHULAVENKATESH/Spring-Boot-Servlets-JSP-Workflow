package com.threads;

public class multithread1 extends Thread {
	
	 public void run(){
		 
		 System.out.println("run method");
		 
		}
	 
	 //if you override run method it is possible but start method only accept the no-args run method default
	 public void run(int i) {
		 System.out.println("run 2 method");
	 }

	public static void main(String[] args) {
		
		multithread1 v = new multithread1();
		
		v.start();
		

	}

}
