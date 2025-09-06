package com.Collections;


// comparator example without distrubing the class -> we can d in two ways 
// 01) annonymous inner class
// 02) lambda expression

// comparator implements two methods compare(obj 1, obj 2) 

public class ComparatorInterface {
	
	private int id;
	private String name;
	private String address;
	
	public ComparatorInterface(int id, String name, String address) {
		this.id=id;
		this.name=name;
		this.address=address;
	
	}
	
	public String toString() {
		
		return "Values [id=" + id + ", name=" + name + ", address=" + address + "]";
	}

	public static void main(String[] args) {

	}
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	
	public void setName(String name) {
		this.name = name;
	}

	
	public String getAddress() {
		return address;
	}

	
	public void setAddress(String address) {
		
		this.address = address;
	}
}
