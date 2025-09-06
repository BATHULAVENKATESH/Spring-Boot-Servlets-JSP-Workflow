package com.FileHandlingPack;

import java.beans.Transient;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class TestDemo implements Serializable {
	
	String username = "venky ";
	
	transient String password = "venky@123";
	
}

   public class TestSerialization {
	
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		
		  System.out.println("main method");
		
		  TestDemo object = new TestDemo();
		
		
		//Implementing Serialization through employee object
		
		FileOutputStream of = new FileOutputStream("file3.ser");
		
		System.out.println("main method after");
		
		ObjectOutputStream oo = new ObjectOutputStream(of);
		
	   	oo.writeObject(object);
	 	
	   	
	   	//Implementing De-Serialization through employee object
	   	
	 	FileInputStream fi = new FileInputStream("file3.ser");
	 	
	 	ObjectInputStream oi = new ObjectInputStream(fi);
	 	
	 	TestDemo e2    =  (TestDemo) oi.readObject();
	 	
	 	System.out.println(e2.username + " --> " + e2.password);

	}

}
