package com.Constructors;

public class Constructorwithnoargs {
	
	
	int a;
	
	int b;
	int c;
	
	int numid;
	
	int numnum;
	
	
	// we will get the values of default data type
	
	 Constructorwithnoargs(){
		
		this.numid = numid;
		
		this.numnum= numnum;
		
		System.out.println(numid+" "+numnum);
		
		
	}
	
	
	
	
	
	
/*	Constructorwithnoargs(){ // for executing no args constructor
		
		a=1;
		
		b=2;
		
		c=3;
		
	   System.out.println(a+ b +c);
	}*/
	
	int g;
	int h;
	
	Constructorwithnoargs(int c , int g, int h){
		
		this.c=c;
		this.g=g;
		this.h=h;
		
		
		
		System.out.println(c+g+h);
	}
	
	
	

	Constructorwithnoargs(int a, int b) {
		
		System.out.println("hii");
		
	}
	
	
	public static void main(String[] args) {
		
	//	Constructorwithnoargs vs = new Constructorwithnoargs(); // our JVM won't create default constructor once we
																// create parameterized constructor
		
		// to execute no args constructor we need to create one constructor with no args in class level

		Constructorwithnoargs vm= new Constructorwithnoargs();
		
		// constructor with arguments
		Constructorwithnoargs vb = new Constructorwithnoargs(23,67);
		
		Constructorwithnoargs vmm= new Constructorwithnoargs(45,67,89);
		


	}

}
