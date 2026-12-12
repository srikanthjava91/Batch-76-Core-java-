package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class TestCollectionDemo5 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		Collection<Integer> c1 = new ArrayList<Integer>();
		c1.add(10);
		c1.add(20);
		c1.add(30);
		System.out.println(c1);

		Collection<Integer> c2 = new ArrayList<Integer>();

		c2.add(40);
		c2.add(50);
		c2.add(60);
		System.out.println(c2);

		Collection<Integer> c3 = new ArrayList<Integer>();
		c3.addAll(c1);
		c3.addAll(c2);
//		System.out.println(c3.removeAll(c1));
		c3.clear();
		System.out.println(c3);
		System.out.println("--------------------------------");

		Collection<Integer> c = new ArrayList<Integer>();

		c.add(10);
		c.add(20);
		c.add(30);
		c.add(40);
		c.add(50);

		Iterator<Integer> itr = c.iterator();
		while (itr.hasNext()) {
			Integer i = itr.next();
			if (i == 30) {
				itr.remove();
			}
		}

		System.out.println(c.remove(10));
		System.out.println(c.removeAll(c));// clear vs removeAll
		System.out.println(c);

	}

}
