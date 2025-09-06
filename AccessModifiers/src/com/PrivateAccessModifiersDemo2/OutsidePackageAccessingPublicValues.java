package com.PrivateAccessModifiersDemo2;

import com.AccessModifierDemo.PublicAccessClass;

public class OutsidePackageAccessingPublicValues  {

	public static void main(String[] args) {

		PublicAccessClass object8 = new PublicAccessClass();

		// we can acccessing public data values outside of package . this can only
		// possible when we need to import that class and create object for that class
		// only
		
		// Hence We canaccesing the data values with the project any where any package

		object8.method4();

		object8.name = "virat";


		// OutsidePackageAccessingPublicValues objectval = new OutsidePackageAccessingPublicValues();
		 
		// objectva1.method4(); error
		
		// creating object for this package and this class won't possible to access the another package data values

		// Hence We canaccesing the data values with the project any where any package
		
	}

}
