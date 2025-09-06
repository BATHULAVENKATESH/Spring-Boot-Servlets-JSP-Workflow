package ExceptionTryCatch;

public class TestDemo5 {

	public static void main(String[] args) {
		
		try {
			
			System.out.println(10/0);
			
			String str = null;
			
			System.out.println(str.charAt(0));
		}
		
		catch(ArithmeticException e) {
			
			
			// Printable Formate: Name of Exception : Describtion : StackTrace
			//e.printStackTrace();
			
			//PrintableFormate: Name of exception : Description
			System.out.println(e.toString());
			
			//PrintableFormate: Discribtion
			System.out.println(e.getMessage());
			
		}
		
		
	/*	java.lang.Object   // doubt why object not accepting as exception 
		java.lang.Throwable
		java.lang.Exception */
		
		
		// Try with multi catch is possible if and only if we have to handle child first then parent otherwise we will get compile time error
		
		// we cannot declare two catch blocks for the exception , otherwise we will get a compile time error
		catch(Exception e) {
			
			System.out.println(e);
			
			System.out.println(e.toString());
		} 
		
		System.out.println("after main");

	}
	
	
	
	

}
