package ExceptionTryCatch;

public class FinallyWithReturn {
	
	
	static public int maths() {
		
		
		try {
			
			System.out.println("try");
			return  777;
		}
		
		catch(Exception e) {
			
			
			return 888;
		}
		finally {
			
			return 999;
		}
	}

	public static void main(String[] args) {
		
		System.out.println(maths());

	}

}
