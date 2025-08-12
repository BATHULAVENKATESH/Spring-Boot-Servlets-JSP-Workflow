package com.FileHandlingPack;

import java.io.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class TestDemo3 {

	public static void main(String[] args) throws IOException {
		
		File f = new File("C:\\Users\\bathu\\workspaces\\corejavaworkspace\\FileHandling\\src\\com\\FileHandlingPack\\file2.txt");
		
		FileWriter fr = new FileWriter(f);
		
		PrintWriter pw = new PrintWriter(fr);
		
		// which  also one type of way to write values inside the file 
		pw.println(100);
		
		pw.println("hi");
		
		pw.println(false);
		
		pw.println(5.6);
		
		pw.flush();
		
		
		//instead of every time writing new line(ln) in Filewriter they introduced bufferedwriter which contains newLine method
		
		//they will take int values as ascii code values and convert into char values
		
		BufferedWriter bw = new BufferedWriter(fr);
		
		bw.newLine();
		
		bw.write(66);
		
		bw.newLine();
		
		bw.write(67);
		
		bw.newLine();
		
		bw.write(68);
		
		bw.newLine();
		
		bw.flush();
		

		bw.close();
		pw.close();
		fr.close();
		
		
		}
		
	}


