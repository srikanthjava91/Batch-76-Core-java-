package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo6 {

	public static void main(String[] args) {

		Collection<String> fruits = new ArrayList<>();
		fruits.add("Mango");
		fruits.add("Orange");
		fruits.add("Banana");
		fruits.add("Apple");
		fruits.add("Pineapple");
		fruits.add("popaya");
		System.out.println(fruits);
		System.out.println(fruits.size());// length vs length() vs size()

		// Converting Collections to Arrays
		Object[] fruitsArray = fruits.toArray();
		for (Object obj : fruitsArray) {
			System.out.println(obj);
		}

		System.out.println("-----------------");
		Collection<String> vegetables = new ArrayList<>();

		vegetables.add("Tomato");
		vegetables.add("Potato");
		vegetables.add("Carrot");
		vegetables.add("Onion");
		vegetables.add("Brinjal");
		vegetables.add("Banana");

		System.out.println(vegetables);
		
		 // Convert Collection into String Array
        String[] arr = vegetables.toArray(new String[0]);

        // Display Array Elements
        for(String s : arr) {
            System.out.println(s);
        }
        System.out.println("-----------------");
//		Retains only the elements in this collection
//		that are contained in the specified collection
		fruits.retainAll(vegetables);

		System.out.println(fruits);
	}
}
