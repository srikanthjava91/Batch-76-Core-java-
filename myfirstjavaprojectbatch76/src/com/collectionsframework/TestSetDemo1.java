package com.collectionsframework;

import java.util.LinkedHashSet;
import java.util.Set;

public class TestSetDemo1 {

	public static void main(String[] args) {

///		Constructs a new, empty set; 
///		the backing HashMap instance has default initial capacity (16) and load factor (0.75).
///    
		Set<Integer> s = new LinkedHashSet<>(20,0.5F);

		s.add(10);// 10 ---> 10= PRESENT
		s.add(16);// 0 --> 16 % 16 = 0 --> 16 = PRESENT
		s.add(33);// 1 --> 33%16 = 1 --> 33 = PRESENT
		s.add(8);// 8 --> 8/16 = 8 --> 8 = PRESENT
		s.add(1);// 1 --> 1/16 = 1 --> 1 = PRESENT
		s.add(5);// 5 --> 5/16 = 5 --> 5 = PRESENT
		s.add(20);// 4 --> 20/16 = 4 --> 20 = PRESENT
		s.add(15);
		s.add(25);
		s.add(35);
		s.add(45);
		s.add(55);
		s.add(65);
		s.add(75);

		System.out.println(s);// 16 33 1 20 5 8 10

	}

}
