package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo1 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		///		Collection is a raw type. 
		///      References to generic type Collection<E> should be parameterized
		Collection<Integer> c = new ArrayList<>();

		c.add(10);
		c.add(20);
		c.add(30);
		c.add(40);
		c.add(50);
		c.add(60);

		System.out.println(c);

	}
}
