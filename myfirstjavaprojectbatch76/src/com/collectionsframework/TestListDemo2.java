package com.collectionsframework;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class TestListDemo2 {

	public static void main(String[] args) {

		List<String> names = new LinkedList<>();

		names.add("K L Rahul");
		names.add("Rohit");
		names.add("Virat");
		names.add("Msd");
		names.add("Abhisheik");
		names.add("Rishabh");
		names.add("Jadeja");
		names.add("Hardhik");
		names.add("Bhumrah");

		for (int i = 0; i < names.size(); i++) {
			names.add("Srikanth");
			System.out.println(names.get(i));
		}

//		names.add(1, "Srikanth");
//		System.out.println(names);
//		names.remove("Hardhik");
		System.out.println(names);
		System.out.println("-----------------");

//		Iterator<String> itr = names.iterator();
//		while (itr.hasNext()) {
//			System.out.println(itr.next());
//		}
		System.out.println("***********************");

//		ListIterator<String> litr = names.listIterator();
//		while (litr.hasNext()) {
//			System.out.println(litr.next());
//		}
		System.out.println("-----------------");
//		while (litr.hasPrevious()) {
//			System.out.println(litr.previous());
//		}

	}

}
