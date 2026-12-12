package com.collectionsframework;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TestCollectionDemo7 {

	public static void main(String[] args) {

		List<Integer> numbers = new ArrayList<>();
		System.out.println(numbers.size());// 0
		numbers.add(1);// 1
		numbers.add(2);// 1 2
		numbers.add(3);// 1 2 3
		numbers.add(1, 10);// 1 10 2 3
		numbers.add(4, 100);// 1 10 2 3 100
//		numbers.add(6, 200);//// IndexOutOfBoundsException
		numbers.add(3, 300);
		System.out.println(numbers);// 1 10 2 300 3 100
		System.out.println(numbers.get(5));

		// for loop
		for (int i = 0; i < numbers.size(); i++) {
			System.out.println(numbers.get(i));
		}

		// for each
		for (int n : numbers) {
			System.out.println(n);
		}

		//Iterator 
		Iterator<Integer> itr = numbers.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
		}
	}
}
