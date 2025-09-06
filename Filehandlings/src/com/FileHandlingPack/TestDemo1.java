package com.FileHandlingPack;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;

public class TestDemo1 {

	public static void main(String[] args) throws IOException {
		
		File f = new File("C:\\Users\\bathu\\workspaces\\corejavaworkspace\\FileHandling\\src\\com\\FileHandlingPack\\file1.txt");
		
		System.out.println(f.exists());
		
	    f.createNewFile(); // throws an IOException
	    
	    System.out.println(f.exists()); //  returns true and Created one file with name - file1
	    
	    
	    
	    // Writing each character inside filewriter
	    FileWriter fr = new FileWriter(f);
	    
	    // they will update in file as ascii code values for int values too
	    
	      fr.write('C');
	      fr.write(2);
	      fr.write(9);
	      fr.write("venky"); 
	      fr.write(4);
	      fr.write(0);
	      
	      // eventho we take write method as int type it will still writs values inside file as character only 
	      // every time it will take values as side by side  in file for that we need to make it in next line use '\n' it may take extra time  
	      fr.write(8);
	      fr.write('\n');
	      fr.write('n');
	      fr.write('\n');
	      fr.write('l');
	      fr.flush();
	     
	      System.out.println("hi");
	     
	      //Reading each character through FileReader
	      
	      // each character should read in the form of ascii code values only
	      FileReader fs = new FileReader(f);
	      
	      try {

	    	  // read method reads single character and returns int 
	  
	        int i =  fs.read();
	      
	      while(i!=-1) {
	    	  
	    	    System.out.println((char)i);
	    	    
	    	    i =  fs.read();
	      }
	    }
	      finally {
	    	  
	    	  fs.close();
	      }
	      
	      System.out.println("afer reading");

	}
}


