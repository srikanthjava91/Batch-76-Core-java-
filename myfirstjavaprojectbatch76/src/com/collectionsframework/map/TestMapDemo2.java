package com.collectionsframework.map;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.Set;

//WAP to print Character count form a Given String ..?
//Java 
//J=1, a=2, v=1 
public class TestMapDemo2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String ");
		String str = sc.nextLine();

		Map<Character, Integer> map = new HashMap<>();// {}

		char[] ch = str.toCharArray();

		for (char c : ch) {
//			if (map.containsKey(c)) {
//				map.put(c, map.get(c) + 1);
//			} else {
//				map.put(c, 1);
//			}

			map.put(c, map.getOrDefault(c, 0) + 1);
		}

		Set<Entry<Character, Integer>> entries = map.entrySet();

		for (Entry<Character, Integer> entry : entries) {
			System.out.println(entry.getKey() + "- " + entry.getValue());
		}
	}

}
