package com.java8features01;

@FunctionalInterface
interface In1 {
	public abstract void hello();
}

public class TestJ8Demo1 {

	public static void main(String[] args) {

		In1 i = () -> System.out.println("Hello guys !! Mock up interviews are the Game changers ");
		i.hello();
	}
}
