package com.Constructors;

public class ConstructorChaining {
	
	
	
	ConstructorChaining(){
		
		System.out.println("vc");
		
		
	}
	
	    String nameCric;
	    
	    int rRollNo;
	    
       ConstructorChaining(String nameCric, int rRollNo){
		 this.nameCric=nameCric;
		 
		 this.rRollNo = rRollNo;
    	   
		System.out.println("vc");
		
		
	}
	

	public static void main(String[] args) { 
		
	//	ConstructorChaining v= new ConstructorChaining();
		
		
	}

}

class ConstructorChain extends ConstructorChaining {
	
	
	int rRollNo;
	String nameCric;
	
	ConstructorChain(){
		
		super("venky",18);
		this.nameCric= nameCric;
		
		this.rRollNo = rRollNo;
		
		System.out.println(rRollNo+" "+nameCric);		
		
	}
	
	ConstructorChain(String nameCric , int rRollNo ){
		
		super();		
		
		System.out.println("vb");
		
		
	}
	
	public static void main(String[] args) {
		
		ConstructorChain vc = new ConstructorChain();
		
		ConstructorChain vv = new ConstructorChain("ViratKohli", 18);
		
		ConstructorChain ve = new ConstructorChain("ViratKohli", 18);
		
		
		
	}
	
	
	
	
	
}