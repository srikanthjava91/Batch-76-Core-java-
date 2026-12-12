package com.collectionsframework.map;

import java.util.IdentityHashMap;
import java.util.Map;

///HashMap internally working based on equals method to check the values.
///IdentityHashMap internally working based on == operator to check the values.
public class TestIdentityHashMapDemo {

	public static void main(String[] args) {

		String s1 = "Java";// 101
		String s2 = "Java";// 101

//		String s1 = new String("Java");//101
//		String s2 = new String("Java");//102

		Map<String, String> map1 = new IdentityHashMap<>();

		map1.put(s1, "is Simple");
		map1.put(s2, "is Very Simple");

		System.out.println(map1);//
	}
}
