package com.collectionsframework;

import java.util.NavigableSet;
import java.util.TreeSet;

///A SortedSet extended with navigation methods reporting closest matches 
///for given search targets. 
public class TestNavigableSetDemo1 {

	public static void main(String[] args) {

		NavigableSet<Integer> ns = new TreeSet<>();

		ns.add(1500);
		ns.add(1600);
		ns.add(2000);
		ns.add(2500);
		ns.add(300);
		ns.add(600);
		ns.add(800);
		ns.add(1200);

		///Returns the least element in this set greater than or equal to the given element, 
		///or null if there is no such element.
		System.out.println(ns.ceiling(400));
		System.out.println(ns.ceiling(2600));

		///Returns the greatest element in this set less than or equal to the given element, or null if there is no such element.
		System.out.println(ns.floor(500));// 300
		System.out.println(ns.floor(100));// null

		///Returns the least element in this set strictly greater than the given element, 
		///or null if there is no such element.
		System.out.println(ns.higher(2000));// 2500

		///Returns the greatest element in this set strictly less than the given element, 
		///or null if there is no such element.
		System.out.println(ns.lower(800));// 600

		System.out.println(ns);
		
		System.out.println(ns.descendingSet());
		System.out.println(ns.pollFirst());
		System.out.println(ns.pollLast());
		System.out.println(ns);

	}

}
