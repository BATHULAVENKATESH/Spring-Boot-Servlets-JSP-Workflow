package ExceptionTryCatch;

public class TestDemo6 {
	
	    static public int method1() {
			
	    	
	    	int num = 4;
	    	
			try {
				
				String str =null;
				
				str.length();
				
				return 1;
				
			}
			
			finally {
			
				num = 10;
				
			}
	      }

	public static void main(String[] args) {
		
		System.out.println(method1());

	}

}
