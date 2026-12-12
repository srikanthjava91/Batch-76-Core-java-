package com.collectionsframework;

import java.util.ArrayList;
import java.util.List;

public class TestListDemo1 {

	public static void main(String[] args) {

		List<Integer> numbers = new ArrayList<>();

		numbers.add(1);
		numbers.add(3);
		numbers.add(4);
		numbers.add(5);
		numbers.add(6);

		numbers.add(1, 2);
		///Replaces the element at the specified position 
		///in this list with the specified element
		numbers.set(3, 30);

		///there are two remove method one is expecting index another is expecting Object
		///if you send a number, its considering as a index.
		numbers.remove(numbers.indexOf(6));
		System.out.println(numbers.remove(1));

		System.out.println(numbers);// 1 2 3 30 5 6-->

	}

}
