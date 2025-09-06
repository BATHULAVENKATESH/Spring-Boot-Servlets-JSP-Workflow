package com.Collections;

public class Laptop implements Comparable  {
	
	private String name;
	private double price;
	private int ram;
	
	public Laptop(String name, double price, int ram) {
		this.name = name;
		this.price = price;
		this.ram = ram;
	}
	
	public String toString() {
		return "Laptop [String=" + name + ", price=" + price + ", ram=" + ram + "]";
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getRam() {
		return ram;
	}

	public void setRam(int ram) {
		this.ram = ram;
	}


	public static void main(String[] args) {
		
	}

     @Override
	public int compareTo(Object o) {
       if(this.price < ((Laptop) o).getPrice()) {
			
			return -1;
		}
		else if(this.price > ((Laptop) o).getPrice()) {
			return 1;
		}
		else
		 {
			return 0;
		 }
	}

}
