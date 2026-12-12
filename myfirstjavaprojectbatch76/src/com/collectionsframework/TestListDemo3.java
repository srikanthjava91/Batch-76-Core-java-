package com.collectionsframework;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TestListDemo3 {

	public static void main(String[] args) {

		List<String> names = new ArrayList<>();

		names.add("K L Rahul");
		names.add("Rohit");
		names.add("Virat");
		names.add("Msd");
		names.add("Abhisheik");
		names.add("Rishabh");
		names.add("Jadeja");

		System.out.println(names);

//		Returns a view of the portion of this list between the specified fromIndex, inclusive, and toIndex, exclusive.
		List<String> subNames = names.subList(3, 6);
		// fromIndex, inclusive, and toIndex, exclusive
		System.out.println(subNames);// MSD ABhisheik Rishabh
		subNames.add("SooryaVansi");

		System.out.println(subNames);
		names.sort(Comparator.naturalOrder());
		System.out.println(names);

		names.sort(Comparator.reverseOrder());
		System.out.println(names);

	}

}
