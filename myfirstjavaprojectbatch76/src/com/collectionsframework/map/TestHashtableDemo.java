package com.collectionsframework.map;

import java.util.Hashtable;
import java.util.Map;

public class TestHashtableDemo {

	public static void main(String[] args) {

		Map<String, String> map = new Hashtable<>();

		map.put("B", "Ball");
		map.put("C", "Cat");
		map.put("D", "Dog");
		map.put("A", "Apple");
//		map.put(null, "");
		map.put("E", null);

		System.out.println(map);

	}

}
