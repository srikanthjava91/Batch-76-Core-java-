package com.collectionsframework;

import java.util.ArrayList;
import java.util.List;

public class TestArrayListDemo1 {

	public static void main(String[] args) {
		System.out.println("main method strated ");

		// Constructs an empty list with an initial capacity of ten.
		List<Integer> al = new ArrayList<>(20);

		al.add(6);
		al.add(60);
		al.add(16);
		al.add(26);
		al.add(36);

		al.add(61);
		al.add(62);
		al.add(46);
		al.add(56);
		al.add(60);
		
		al.iterator();
		
		//Whenever it's crossing the current capacity then the capacity will be 
		//current capacity * 3/2 = 10*3/2 = 15 
		//current capacity *3/2 = 45/2 = 22 
		al.add(70);

		System.out.println(al);
		System.out.println(al.size());//
	}
}
