package com.java8;

public class TestDemo5 {

	public static void main(String[] args) {
		
		Runnable r1 = () -> {
			
			for(int i=0;i<10;i++) {
				
				System.out.println("run1  "+i);
				
			}
			
		};
		
		Runnable r2 = ()->{
			
			for(int i=0;i<5;i++) {
				
				System.out.println("run2 "+i);
			}
			
		};
		
		Thread t1 = new Thread(r1);
		
		t1.start();
		
		Thread t2 = new Thread(r2);
		
		t2.start();
		
		for(int i=0;i<10;i++) {
			
			System.out.println("main "+i);
		}
		
	}

}
