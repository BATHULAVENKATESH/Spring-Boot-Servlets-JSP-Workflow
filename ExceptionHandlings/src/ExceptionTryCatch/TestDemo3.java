package ExceptionTryCatch;

public class TestDemo3 {

	public static void main(String[] args) {
		
	
     try {
			
    	    System.out.println(5);
			System.out.println(2/0);
			
			// this won't print 
			System.out.println(9);
			
		}
       
       catch(Exception e) {
    	   
    	   System.out.println("2");
    	   
       } 
       
       System.out.println("Hello main method started ");
       
		String s = "Srikanth";
		
		System.out.println(s.length());// 8
		
		
		try {
			
			System.out.println("try started");
			
			String s1 = null;
			
			System.out.println(s1.length());//
			
			
			//this exception wont check even after you catch this with catch block
			
			// Note : within the try block , if anywhere an exception is raised , then the rest of the try block will not be executed , even through we handled that exception
			
			System.out.println(10 / 0);
			
			// this won't print
			
			System.out.println("try ended ");
			
			
		} catch (NullPointerException ne) {
			
			System.out.println("NE");
			
//			ne.printStackTrace();
			
		}	
		
	       catch (ArithmeticException ne) {
		
		     System.out.println("AE");
		
//		     ne.printStackTrace();

	        }
		
		
		System.out.println("main method ended !!");
		
	}



       
		
	}



