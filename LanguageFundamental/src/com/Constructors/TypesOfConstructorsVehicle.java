package com.Constructors;
	
	public class TypesOfConstructorsVehicle extends TypesOfConstructorCar {
		
			String name;
			String color;
			int speed;

			TypesOfConstructorsVehicle(String name, String color, int speed) {
				
				this.name = name;
				this.color = color;
				this.speed = speed;
				
				System.out.println("Parameterized Constructor Vehicle ");
			}
			
			
			TypesOfConstructorsVehicle(){
				//Constructor Chaining : Calling another constructor in a constructor.
				
				super("Toyota","1-A","Black",150);
				
				System.out.println("Car make :" + make);
				System.out.println("Car model :" + model);
				System.out.println("Car color :" + color);
				System.out.println("Car speed :" + speed);
				
				System.out.println("No Arg Constructor Vehicle ");
			}
			
			
			public static void main(String[] args) {
				
				TypesOfConstructorsVehicle v1 = new TypesOfConstructorsVehicle("Bus", "White", 70);
				System.out.println("Vehicle Name :" + v1.name);
				System.out.println("Vehicle Color :" + v1.color);
				System.out.println("Vehicle Speed :" + v1.speed);
				
				v1.display();
				
				
				
				TypesOfConstructorsVehicle v2 = new TypesOfConstructorsVehicle("Truck", "Blue", 90);
				System.out.println("Vehicle Name :" + v2.name);
				System.out.println("Vehicle Color :" + v2.color);
				System.out.println("Vehicle Speed :" + v2.speed);
				
				
				TypesOfConstructorsVehicle v = new TypesOfConstructorsVehicle();
				
				System.out.println("Vehicle Name :" + v.name);
				System.out.println("Vehicle Color :" + v.color);
				System.out.println("Vehicle Speed :" + v.speed);
				
				
				 v.display();
				
			}
			
			void display() {
				System.out.println("Car make :" + super.make);
				System.out.println("Car model :" + super.model);
				
				System.out.println("Car color :" + super.color);
				System.out.println("Car speed :" + super.speed);
			}

		}
