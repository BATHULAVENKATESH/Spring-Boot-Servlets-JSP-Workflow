package com.String;

public class TestDemo1 {
	
	static String s2 = "Venky";

	public static void main(String[] args) {

		String s = "venky";

		String s1 = "VenkyVirat";

		s.concat(s1);

		System.out.println(s); // o/p venky only . becoz we cannot storing our concate values into 's' string . means it cannot reference to 's' string 
		
		s = s.concat(s1);
		
		System.out.println(s);// now o/p is - venkyvenkyvirat why? it is  reference to s with new value after concatenation.
		
		
		s2= s2.concat(s);
		
		System.out.println(TestDemo1.s2); // o/p is - VenkyvenkyVenkyVirat
		
		
		s2=TestDemo1.s2.concat("Vcube");
		
		 System.out.println(s2); // o/p is- VenkyvenkyVenkyViratVcube
		
		 System.out.println(TestDemo1.s2); // o/p is - VenkyvenkyVenkyViratVcube
		
	}

}
