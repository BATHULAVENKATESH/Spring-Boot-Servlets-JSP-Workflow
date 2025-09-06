package ExceptionTryCatch;

public class TestDemo1 {
	
	public static void main(String[] args) {
		
		System.out.println("Hi this is first ststement");
		
		// System.out.println(10/0);
		
		   // O/P: Hi this is first ststement
		  // name of the exception: Exception in thread "main" java.lang.ArithmeticException: 
		 // discription: / by zero
		// location: at TestDemo1.main(TestDemo1.java:10)	
		
		try {
			
			System.out.println(10/0);
		}
		catch (Exception e) {
			
			System.out.println("catch1");
		}
		
		System.out.println("after catch");
		
		System.out.println("after catch2");
		
		try {
			
		    System.out.println(10/2);
		    
		    
		    // same 2 exceptions raised
		    System.out.println(10/0);
		    
		    System.out.println(10/0);
		}
		
		// catched by one exception
		catch(Exception e){
			
			System.out.println("catch2");
		}
		
		
		// if out try block doesnot contains error in try block ..once you write try only its compulsory to write with finally or catch blocks otherwise will get error
		try {
			
			System.out.println("try one");
			
			
		}
		
		// Syntax error, insert "Finally" to complete TryStatement
		
		// just finally  block is needed no need code also inside 
		
       finally {
			
			
		  }
		
		// or catch block is also enough
		
        /* catch(Exception e) {
			
		 	System.out.println("hi");
		 	
		 } */
		
	

	}

}

  
