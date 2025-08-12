package com.EncapsulationWithAbstraction;

public interface InterfaceForAbstractClassUsage {

	public static final int aa = 12; // interface variables can accept static final public

	static int method1() {

		return 0;// abstract, default, or static permitted with implementation
	}

	public int method2();

	public abstract float method3(); // abstract and public methods dont have implementation

	public void method4();
	
	
	public byte method5();

}
