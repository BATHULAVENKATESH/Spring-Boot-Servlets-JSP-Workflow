package com.polymorphism;

public class OverridingClass2 extends OverridingClass1 {

	// overriding can be done through inheritance only

	public void method1() {

		System.out.println("hi i am method1 overriding");
	}

	// if you overriding primitive data type methods then its overriding method also has to be same primitive data type

	public int method2() {

		return 0;

	}
	
	// non primitive data types method can do overrind with the same non primitive data type or its co-variant data type
	
	// Object-->Number
	 public Number method3() {
		
		return 0;
	 }
	
	// Number --> AtomicInteger, AtomicLong, BigDecimal, BigInteger, Byte, Double, DoubleAccumulator, DoubleAdder, Float, Integer, Long, LongAccumulator, LongAdder, Short

	public Number method4() {
		
		return 0;
	}
	
	public Float method5() {
		
		return 45.6f;
	}
	
	// <default>  --> public , protected, <default>
	
	// protected --> protected, public 
	
	// public --> public 
	
	// private --> private , public without using @override annotation other will private methods we cannot override , static methods also
	
	
	// access modifiers show 
	
	// public access modfiers method can only accept public access modfiers method to override them at parent class and child class
	
	// same access modifiers at child and parent classes is accepted
	
	@Override
	public int method6() {
		
		System.out.println("overridng method6 public access modifiers");
		return 0;
	}
	
	
	// private access modifiers method can accept private and public access modifiers to override them. without using overriding annotation to method
	
	// @Override -with overriding annotation private access modifiers is not possible to override
	 public int method7() {
		 
		 System.out.println("ovverind method7");
		 
		 return 0;
	 }
	 
	 // protected acccess modifiers method can accept to override public and protected access modifiers to override them
	 
	 public int method8() {
		 
		 return 0;
	 }
	 
	 
	 // <default> access modifiers method can accept to override- default , public , protected access modifier methods
	 
	 protected int method9() {
		  
		  return 0;
	  }
	 
	// with  @Override anntation we cannot overriding static methods
	 static int method10() {
		 
		 System.out.println("static methods cannot override but once you did it with static its value only applicable to this class ");
		   
		  return 0; 
	   }
	 
	public static void main(String[] args) {

		OverridingClass2 obj2 = new OverridingClass2();

		obj2.method1();
		
		method10();
		

	}

}
