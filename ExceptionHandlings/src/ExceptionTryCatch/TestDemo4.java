package ExceptionTryCatch;

public class TestDemo4 {

	public static void main(String[] args) {
		
		try {
			
			System.out.println(5);
			
			System.out.println(10/0);
			
			String str = null;
			
			System.out.println(str.length());
			
			System.out.println(8);
			
		}
		
		
		catch(Throwable e) {
			
			System.out.println("Arthmetic");
		}
		
		
		// Methods to printexception information
		
		
		
		
	

	}

}
