package com.PrivateAccessModifiersDemo2;

import com.AccessModifierDemo.ProtectedAccessClass;

public class OutsidePackageAccessingProtectedValues extends ProtectedAccessClass {

	public static void main(String[] args) {

		// accessing protected data values using main class object reference is not possible

		ProtectedAccessClass objectvalue = new ProtectedAccessClass();
		
		// objectvalue.method5; error
		

		// accessing protected data values outside of the package using subclass object
		// reference is possible

		OutsidePackageAccessingProtectedValues object = new OutsidePackageAccessingProtectedValues();

		object.value = 12;

		object.method5();

	}

}
