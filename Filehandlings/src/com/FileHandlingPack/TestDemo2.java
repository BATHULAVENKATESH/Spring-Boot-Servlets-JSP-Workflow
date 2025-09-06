package com.FileHandlingPack;

import java.io.BufferedReader;

import java.io.File;

import java.io.FileReader;

import java.io.FileWriter;

import java.io.IOException;

public class TestDemo2 {

	public static void main(String[] args) throws IOException {
		
		File f = new File("C:\\Users\\bathu\\workspaces\\corejavaworkspace\\FileHandling\\src\\com\\FileHandlingPack\\file2.txt");
		
		FileWriter fw = new FileWriter(f);
		
		
		fw.write('v');
		fw.write("venky");
		fw.write('k');
		fw.write('j');
		fw.flush();
		System.out.println("hi I am pk");
		
	
		//reading each character with read method which is present inside FileReader
		
		FileReader fr = new FileReader(f);
	
		BufferedReader br = new BufferedReader(fr);
		
		// readline is the method which is there inside BufferedReader
		
		String eachline = br.readLine();
	       
		while(eachline!=null) {
			
			System.out.println(eachline);
			
			eachline = br.readLine();
		}
		
		br.close();	
	}

}
