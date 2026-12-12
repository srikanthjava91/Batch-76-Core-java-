package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo3 {

	public static void main(String[] args) {

		Collection<String> names = new ArrayList<>();

//		names.add("Spring Boot");

		if (names.isEmpty()) {
			names.add("java");
			names.add("react");
		}

		System.out.println(names);

		System.out.println("------------------------------");
		Collection<String> c6 = new ArrayList<>();
		c6.add("Cat");
		System.out.println(c6.hashCode());

		System.out.println("------------------------------");
		Collection<Character> c3 = new ArrayList<>();
		c3.add('A');
		c3.add('B');

		Collection<Character> c4 = new ArrayList<>();
		c4.add('a');
		c4.add('b');

		System.out.println(c3.hashCode());
		System.out.println(c4.hashCode());
		System.out.println(c3.equals(c4));

		System.out.println("---------------------------");
		Collection<Integer> c1 = new ArrayList<>();
		c1.add(20);// 31*1+ 20 = 51
		c1.add(10);// 31 * 51+ 10 = 1591
		System.out.println(c1.hashCode());

		System.out.println(c1);

		Collection<Integer> c2 = new ArrayList<>();
		c2.add(10);// 31*1 + 10 = 41
		c2.add(20);// 31*41 + 20 = 1291
		System.out.println(c2.hashCode());

		System.out.println(c2);

		System.out.println(c1.equals(c2));//
	}

}
