package com.Constructors;

public class TypesOfConstructorCar {
	
	String make;
	String model;
	String color;
	int speed;
	
	
	TypesOfConstructorCar(String make, String model, String color, int speed) {
//		this.make = make;
//		this.model = model;
//		this.color = color;
//		this.speed = speed;
//		
//		this.make="BMW";
//		this.model="2-series";
//		this.color="Blue";
//		this.speed=200;
		
//		System.out.println("Car make :" + make);
//		System.out.println("Car model :" + model);
//		System.out.println("Car color :" + color);
//		System.out.println("Car speed :" + speed);
	}

	TypesOfConstructorCar() {
		System.out.println("No Arg Constructor Car");
		
		this.make="BMW";
		this.model="2-series";
		this.color="Blue";
		this.speed=200;
	}


		public static void main(String[] args) {
			
				TypesOfConstructorCar t1 = new TypesOfConstructorCar("Honda", "Civic", "Blue", 60);
				
				System.out.println("Car make :" + t1.make);
				System.out.println("Car model :" + t1.model);
				System.out.println("Car color :" + t1.color);
				System.out.println("Car speed :" + t1.speed);
				
				
				TypesOfConstructorCar t2 = new TypesOfConstructorCar("Ford", "Mustang", "Red", 100);
				
				System.out.println("Car make :" + t2.make);
				System.out.println("Car model :" + t2.model);
				System.out.println("Car color :" + t2.color);
				System.out.println("Car speed :" + t2.speed);
				
				
				TypesOfConstructorCar t3 = new TypesOfConstructorCar("Tesla", "Model S", "Black", 80);
				
				System.out.println("Car make :" + t3.make);
				System.out.println("Car model :" + t3.model);
				System.out.println("Car color :" + t3.color);
				System.out.println("Car speed :" + t3.speed);
				
				
				TypesOfConstructorCar t = new TypesOfConstructorCar();
				
		      	t.make="BMW";
				t.model="2-series";
				t.color="Blue";
				t.speed=200;
				
				
				System.out.println("Car make :" + t.make);
				System.out.println("Car model :" + t.model);
				System.out.println("Car color :" + t.color);
				System.out.println("Car speed :" + t.speed);

			}

		

	}

