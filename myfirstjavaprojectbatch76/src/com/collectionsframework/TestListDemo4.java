package com.collectionsframework;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class TestListDemo4 {

	public static void main(String[] args) {
//		List<Integer> li = new ArrayList<>();//Fail-fast 
		List<Integer> li = new CopyOnWriteArrayList<>();// Fail-Safe
		System.out.println("main method started ");
		li.add(10);
		li.add(20);
		li.add(30);
		li.add(40);
		li.add(50);

		Iterator<Integer> itr = li.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
			li.add(60);// ConcurrentModificationException --> Fail-fast
		}
		System.out.println(li);
	}
}
