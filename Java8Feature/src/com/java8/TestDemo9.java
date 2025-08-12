package com.java8;

import java.util.function.Function;

public class TestDemo9 {

	public static void main(String[] args) {
		
	    //Function
		Function<Integer,Integer> f = (i)->(2*i);
		
		Function<Integer,Integer> f1 = (i)->(i*i*i);
		
		Function<Integer,Integer> f2 = f.andThen(f1);
		
	     // Function<Integer,Integer> f2 = f.compose(f1);
		
		System.out.println(f2.apply(8));
		
		

	}

}
