package ExceptionTryCatch;

public class TestDemo2 {

	public static void main(String[] args) {
		
		int a = 10;
		
		int b = 0;
		
		// compulsory try-catch block should be write in try or catch or finally blocks
		
		try {
			
			//inside try of try block  catch  or finally block is important
			
		/*	try {
				
				System.out.println(a/b);
				
			}
			
			// O/P: finally1 - it won't go for catch block 
			
			 finally {
				
				System.out.println("finally1");
				
			 } */
			
			
			
			try {
				
				System.out.println(a/b);
				
			}
			
			
			catch(Exception e2) {
		        	  
		         System.out.println("catch1");
		        	  
			}
			
			
			// finally block always executes 
			
			finally {
				
				System.out.println("finally2");
				
				try {
					
					
			       	}
				
              finally {
					
					System.out.println("finally3");
					
			     	}
				
				
				try {
					
					
				}
				
				  catch(Exception e4) {
					
					System.out.println("catch2");
					
				}
				
				
			}
			
		
		}
		
	catch(Exception e){
			
			try {
				
				
			}
			catch(Exception e1) {
				
				
			}
			
			try {
				
				
			}
			
			//we can write inside catch block object reference variable same also 
			
			catch(Exception e1) {
				
				
			}
			
			
			// we cannot write catch without try -error
			
			/*catch(Exception e) {
				
				
			}*/
			
			try {
				
				
			}
			
			catch(Exception e2) {
				
				
			}
			
			try {
				
				
			}
			
			catch(Exception e2) {
				
				
			}
			
			try {
				
				
			}
			
			catch(Exception e3) {
				
				
			}
			finally {
				
				
			}
			
			// .. try and finally only
			
			try {
				
				
			}
			finally {
				
				
			}
			
			
			
		}
		
		finally {
			
			try {
				
				
			}
			catch(Exception e) {
				
				
			}
			
			finally {
				
				
			} 
			
			// inside finally we can write same object reference name to more than two catch blocks also
			
			try {
				
				
			}
			catch(Exception e) {
				
				
			}
			
			
			//we can write pair of try-catch or try-catch-finally or try-finally blocks inside any kind try, catch and finally blocks

			
			try {
				
				
			}
			
			catch(Exception e1) {
				
				
			}
			
			try {
				
				
			}
			
			finally {
				
			}
			
			
		}

	}

}
