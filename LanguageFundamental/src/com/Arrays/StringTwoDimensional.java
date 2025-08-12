package com.Arrays;

public class StringTwoDimensional {

	public static void main(String[] args) {
		
//		String[] array = new String[]{"venky","virat","dhoni"}; // inline declaration initialization
//		
//		String[] array1 = {"venky","virat"}; // another declaration initialization
//		
//		String[] str = new String[3];
//		
//		// initialization after declaration with specific size 
//		
//		str[0] = "venky";
//		
//		str[1] = "virat";
//		
//		str[2] = "vishnu";
//		
		
//		for(int i = 0 ; i<str.length;i++) { // for  loop iteration
//			
//			System.out.println(str[i]+" ");
//		}
		
//		for(String string:str) {
//			
//			System.out.println(string+" ");
//			
//		}
//		
		
//		String[][] str1 =   
//			
//			    {{"venky","virat"},
//				{"mahesh","suresh"},
//				{"computers","science","hjghjhghj"}};
//		
//		
//		for(int i=0; i<str1.length; i++) {
//			
//			for(int j=0;j<str1[i].length;i++) {
//				
//				System.out.print(str1[i][j]+"");
//				
//			}
//			
//			System.out.println("");
//				
//		}
		
		        String[][] str1 = {
		        		
		            {"venky", "virat"},
		            {"mahesh", "suresh"},
		            {"computers", "science", "hhhhh"}
		            
		        };
		        
		   //     using for each loop
		        
		        for(String[] str:str1) {
		        	
		        	for(int i=0;i<str.length;i++) {
		        		
		        		
		        		System.out.print(str[i]+" ");
		        	}
		        	
		        	System.out.print(" ");
		        	
		        	
		        	
		        }
		        
	}
	
	             //for loop
	
//		        for (int i = 0; i < str1.length; i++) {
//		        	
//		            for (int j = 0; j < str1[i].length; j++) {
//		            	
//		                System.out.print(str1[i][j]+ " ");
//		            }
//		            System.out.println();
//		        }
	       }
		
		

