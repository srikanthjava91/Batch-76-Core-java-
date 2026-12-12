package com.collectionsframework;

import java.util.HashMap;
import java.util.Map;

//To represent key value pairs will go for Map
public class TestMapDemo1 {

	public static void main(String[] args) {

		Map<Integer, String> map = new HashMap<>();

		map.put(7, "MSD");
		map.put(18, "Virat");
		map.put(45, "Rohit");
		map.put(1, "K L rahul");
		map.put(8, "Jadeja");
		map.put(77, "Gill");

		System.out.println(map);

	}

}
