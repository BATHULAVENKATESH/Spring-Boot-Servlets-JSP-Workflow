package com.Constructors;

public class SuperKeywordUsage extends ThiskeywordUsage {
	
	
	SuperKeywordUsage(){
		
		super.a=a;
		super.name=name;
		
		System.out.println(a+" "+name);
		
   	System.out.println("this super keyword usage ");
		
		
	}
	
	SuperKeywordUsage(int a , String name){
		
		System.out.println("the parameterised super class constructor");
		
	}

	public static void main(String[] args) {
		
		SuperKeywordUsage v = new SuperKeywordUsage();
		
	//	SuperKeywordUsage vs = new SuperKeywordUsage(56,"vb");
		
		
	}

}
/*


package com.languagefundamentals;

public class TypesOfConstructorsCar  {
	String make;
	String model;
	String color;
	int speed;

	TypesOfConstructorsCar(String make, String model, String color, int speed) {
		this.make = make;
		this.model = model;
		this.color = color;
		this.speed = speed;
	}

	TypesOfConstructorsCar() {
		System.out.println("No Arg Constructor Car");
	}

	public static void main(String[] args) {
		TypesOfConstructorsCar t1 = new TypesOfConstructorsCar("Honda", "Civic", "Blue", 60);
		System.out.println("Car make :" + t1.make);
		System.out.println("Car model :" + t1.model);
		System.out.println("Car color :" + t1.color);
		System.out.println("Car speed :" + t1.speed);
		TypesOfConstructorsCar t2 = new TypesOfConstructorsCar("Ford", "Mustang", "Red", 100);
		System.out.println("Car make :" + t2.make);
		System.out.println("Car model :" + t2.model);
		System.out.println("Car color :" + t2.color);
		System.out.println("Car speed :" + t2.speed);
		TypesOfConstructorsCar t3 = new TypesOfConstructorsCar("Tesla", "Model S", "Black", 80);
		System.out.println("Car make :" + t3.make);
		System.out.println("Car model :" + t3.model);
		System.out.println("Car color :" + t3.color);
		System.out.println("Car speed :" + t3.speed);
		TypesOfConstructorsCar t = new TypesOfConstructorsCar();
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
package com.languagefundamentals;

public class TypesOfConstructorsVehicle extends TypesOfConstructorsCar {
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
*/


































