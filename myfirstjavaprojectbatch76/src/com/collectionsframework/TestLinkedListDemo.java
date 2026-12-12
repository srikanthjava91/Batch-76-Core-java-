package com.collectionsframework;

import java.util.LinkedList;
import java.util.List;

public class TestLinkedListDemo {

	public static void main(String[] args) {
		// Constructs an empty list.
		List<Integer> li = new LinkedList<>();

		li.add(10);
		li.add(20);

		System.out.println(li);
		System.out.println(li.size());

	}

}
