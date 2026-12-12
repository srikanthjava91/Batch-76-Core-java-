package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collection;

public class TestCllectionDemo2 {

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
		boys.add(null);
		boys.add(null);
		boys.add(null);

		Collection<String> girls = new ArrayList<>();
		girls.add("Pooja");
		girls.add("Reshma");
		girls.add("Sandhya");
		girls.add("Vineetha");
		girls.add("Lalitha");
		girls.add("Chandra Varna");
		girls.add("Sindhu");
		girls.add("Nadini");
		girls.add("Bhavya");
		girls.add(null);
		girls.add(null);

		System.out.println(boys);
		System.out.println(girls);
		System.out.println("----------------------------");

		Collection<String> students = new ArrayList<>();
		students.addAll(boys);
		students.addAll(girls);

		///		Removes all of the elements from this collection (optional operation).
		boys.clear();
		System.out.println(students);
		System.out.println(boys);
		
		Collection<String> kids = new ArrayList<>();
		kids.add("Navdeep");

		System.out.println(students.contains("Ganesh"));
		System.out.println(students.containsAll(boys));
//		Returns true if this collection contains all of the elements in the specified collection.
		System.out.println(students.containsAll(kids));//

	}
}
