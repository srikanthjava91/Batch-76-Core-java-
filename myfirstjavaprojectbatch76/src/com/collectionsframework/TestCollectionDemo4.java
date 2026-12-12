package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class TestCollectionDemo4 {

	public static void main(String[] args) {

		Collection<String> boys = new ArrayList<>();

		boys.add("Ganesh");
		boys.add("Hanish");
		boys.add("Mohan");
		boys.add("Jagan");
		boys.add("Murali");
		boys.add("Sai");
		boys.add("Krishna");
		boys.add("Krishna");
		boys.add("Krishna");

		Iterator<String> itr = boys.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
		}

		System.out.println("-------------------------");
		///		for each loop 
		for (String b : boys) {
			System.out.println(b);
		}
		System.out.println("-------------------------");

//		System.out.println(boys);a

	}

}
