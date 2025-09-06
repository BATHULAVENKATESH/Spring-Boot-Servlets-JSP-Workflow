package com.Constructors;

public class ConstructorChainingexp {

			int id;
			String name;

			// parameterized constructors
			ConstructorChainingexp(int id, String name, int age) {
				this.id = id;
				this.name = name;
				System.out.println(name + " Age : " + age);
			}
			
			// no argument constructors
			public ConstructorChainingexp() {
				this(18, "Kohli", 34); // Constructor Chaining in Java
				System.out.println("No arg constructors !!");
			}
			
			
			public static void main(String[] args) {
				System.out.println("Hello main method !!");
				// Creating an Object
				// TestConstructorsDemo() --> default constructors in Java
				ConstructorChainingexp t = new ConstructorChainingexp();
				
				
				ConstructorChainingexp t1 = new ConstructorChainingexp(7, "Dhoni", 40);
				
				System.out.println(t1.id);
				System.out.println(t1.name);
			}

	}


