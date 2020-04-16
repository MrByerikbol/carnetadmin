package com.banqtech;

interface I {
	void show();
	void run();
	default void give() {
		System.out.println("string from interface");
	}
}
interface B extends I {
	void  show(String name);
	default void give(String name) {
		System.out.println("string from second interfce "+name);
		
	}
	static void iStatic() {
		System.out.println("interface statiac method");
	}
	
	
}

abstract class abClass implements I{
	//protected abstract void abstractMethod();
	protected final void test() {
		System.out.println("this is so important");
	}
	@Override
	public void show() {System.out.println("show");}
	
	public void run() {System.out.println("run");}
	public boolean show(String name) {return false;}
	
}

class Test extends abClass {
	public void abstractMethod(String something) {
		System.out.println("implementation of the abstract class "+something);
	}
	//overloading extendas bdalaar hiij bna
	//@Override
//	public void testmeCurrentClass(String name) {
//		//super.test();
//		System.out.println("what will exactly happens");
//	}
	
}
class Imp implements I,B{
	public void show() {}
	public void show(String k) {}
	
	public void run() {}
	
}
public  class AbstractTest  {
	public static void main(String[] args) {
		Imp impl = new Imp();
		impl.give("beky");
		
		B.iStatic();
		
	}
}




