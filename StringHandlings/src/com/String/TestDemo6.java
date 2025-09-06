package com.String;

public class TestDemo6 {

	public static void main(String[] args) {
		
		  String s = "Virat is GOAT of Cricket";
		  
		  System.out.println(s.indexOf('G')); // 9
		  
		  System.out.println(s.indexOf("Cricket")); // 17
		  
		  System.out.println(s.indexOf("c")); // 20 means indexof is case sensitive
		  
		  System.out.println(s.lastIndexOf('t')); // 14
		  
		  System.out.println(s.indexOf(0)); // if we enter the other value which is  not there in our string then we will get -1 as return 
		
		  System.out.println(s.indexOf('a', 6)); //index of a is not 6 hence it will return -1.
		  
		  System.out.println();
		  
		  char[] ch = {'A', 'B', 'C', 'D', 'E'};
		  
		  System.out.println(ch.length);
		  
		  int c = ch.length;
		  
		 String str = new String(ch);
		 
		 System.out.println(str);
		 
		 String s1 = String.copyValueOf(ch);
		 
		 System.out.println(s1);
		 
		 System.out.println(s1.length());
		 
		 System.out.println(s1.hashCode()); // s[0]*31^(5-1) + s[1]*31^(n-2) + ... + s[n-1] return - int type  value

		 System.out.println(ch[0]*31^(5-1));
		 
		 String[]  s2 = {"venky", "PinkY", "vonkeY", "virat", "baT", "rat"};
		 
		 for(String st : s2) {
			 
		 if(st.toLowerCase().endsWith("y")) {
				 
				 System.out.println(st); // it will prints  from taking input as lower case and give outputs contains with lowercase and uppercase
			 }
			 
			 if(st.toUpperCase().endsWith("T")) {
				 
				 System.out.println(st); //  it will prints  from taking input as upper case and give outputs contains with lowercase and uppercase
			 }
			 
			 if(st.toLowerCase().endsWith("y") && st.toUpperCase().startsWith("v")) {
				 
				 System.out.println(st);
			 }
			 
		 }
		 
		String[] newString = {"A","B","C"};
		 
		for(String word : newString) {
			
			byte[] b = word.getBytes();
			
			for(byte bt : b) {
				
				System.out.println(bt); // o/p is -   65, 66, 67
			}
			 
			 
		 }

	}

}
