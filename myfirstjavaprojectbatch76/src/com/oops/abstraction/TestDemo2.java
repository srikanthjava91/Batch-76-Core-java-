package com.oops.abstraction;

interface In1 {
	void method1();

	void method2();
	
	default void method4() {
		System.out.println("default method called from In1");
	}
}

interface In2 {

	void method2();

	void method3();
	
	default void method4() {
		System.out.println("default method called from In2");
	}
}

interface In3 extends In2, In1 {

	@Override
	default void method4() {
		In2.super.method4();
	}

}

class TestIn3Impl implements In3 {

	@Override
	public void method1() {
		System.out.println("method1 called ");
	}

	@Override
	public void method2() {
		System.out.println("method2 called ");
	}

	@Override
	public void method3() {
		System.out.println("method3 called ");
	}

}

public class TestDemo2 {

	public static void main(String[] args) {
		
		In3 t = new TestIn3Impl();
		t.method1();
		t.method2();
		t.method3();
		t.method4();

	}

}
