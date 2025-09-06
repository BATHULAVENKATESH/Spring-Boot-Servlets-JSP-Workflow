package ExceptionTryCatch;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class ThrowsKeyword {

	public static void main(String[] args) {
		
		
		// throws keyword is used to throws a  checked exception 
		
		// Unhandled exception type FileNotFoundException
		
		PrintWriter pt;
		
		try {
		  	pt = new PrintWriter("examplefile.txt");
			
		} catch (FileNotFoundException e) {
			
			e.printStackTrace();
		}
		
		
		try {
			
			Thread.sleep(1000);
			
		}
		
		catch(InterruptedException e) {
			
			e.printStackTrace();
			
			System.out.println("example");
		}

	}

}
