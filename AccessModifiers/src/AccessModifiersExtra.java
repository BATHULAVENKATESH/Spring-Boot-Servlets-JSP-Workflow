

//Class Accepts => public, abstract, final, strictfp, default
  final class AccessModifiersExtra {
	
	
	//variable => public, private, protected, default, final,volatile, transient, static
	  
	  
	  // Volatile =>  When a variable is declared volatile, any changes made to it by one thread are immediately visible to other threads. 
	  // This is crucial for avoiding data races and ensuring that all threads operate on the most up-to-date value. However, 
	  // volatile does not provide atomicity for compound operations (e.g., incrementing a variable); for such cases, synchronization mechanisms like locks are necessary.
	
	  // transient => Declares that an instance field is not part of the default serialized form of an object
	  
	  
	  public byte var;
	  
	  
	  // for Final variable declaration initialization at once only
	  final int variabble=10;
	  
	  
	
	//Method => public, private, default, protected, abstract, static, final, native, synchronized, strictfp
	
	  
	//when we declare method as native it shuld not contain method body
	//These methods we can provide implementation in other languages like C/C++  with the help of Java Native 
	  
	//You implement the native method in C or C++.
    //The Java Native Interface (JNI) is used as the bridge to connect Java with the native code.  
	// before implementing You must load the native library with System.loadLibrary() before calling native methods.
	 native void m1();
	 
	 
	 strictfp void m2() {
		 
	 }
	 
	 
	
	//Inner class => public , private, protected, final, static , abstract, strictfp , default
	final class AcessModfi{
		
		
		
	}
	
	
	//Blocks => default, static, 
	 
	{
		
		
	}
	
	
	// we can write interface inside a class
	interface inter1{
		
		
	}
	
	

}
