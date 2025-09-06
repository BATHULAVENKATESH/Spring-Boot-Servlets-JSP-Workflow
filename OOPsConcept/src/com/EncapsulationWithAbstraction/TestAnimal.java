package com.EncapsulationWithAbstraction;

public class TestAnimal {

	public static void main(String[] args) {
		
		Animal m = new Cat();
		
		m.eat();
		
		m.walk();
		
		m.sound();
		m.run();
		
		// By using interface name only, we can call static methods
		Animal.breath();
		
		Animal mm = new Monkey();
		
		
		

	}

}
