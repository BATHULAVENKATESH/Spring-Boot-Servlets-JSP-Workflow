 package com.commandline;

public class CommandLineArgumts {

	public static void main(String[] args) {
		
		
		
// Example: 0		
		
	//	System.out.println("square of 4 is 16"); // which ever the value we passed we only get 'square of 4 is 16' its hard coded so it is wrong for 5,6 ..etc values 
		
	  //   int n = Integer.parseInt(args[0]);
		
		   System.out.println(args[0]); // input is 10 : output is 10.
		   
		   System.out.println(args[0]+args[1]); // input is 10 20 : output is 1020.
		
	
// Example: 1
		
// JVM will take our input values as String arguments and JVM IS responsible to converting our values  into array 
		
		// Array of values we will get what  we passsed at commandprompt
		
		
		System.out.println(args[0]); // we will get args[0] value when we passed through commandprompt		
		
		System.out.println(args[1]); // we willl get second element wt we passed through commandprompt
		
		// o/p: for above:  A B then args[0] is A , args[1] is B	
		
		
		
// Example: 2
		
		// we will get vlues of array which ever we passed at commandprompt
        for(int i = 0;i<=args.length;i++) {
			
			System.out.println(args[i]);
			
		}			
		
     
// Example: 3
     
// String argument taking values from argh  String and passing these values through commandprompt then now args are assigning to argh means Reference values of argh are referenced to args hence wt ever input that you may give we only get X Y Z values becoz these are points to the address of string args 

		String[] argh = { "X", "Y", "Z" };

		args = argh;

		for (String str : args) {

			System.out.println(str);
		}

	}
} 
