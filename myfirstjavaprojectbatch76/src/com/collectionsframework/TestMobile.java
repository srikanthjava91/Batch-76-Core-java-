package com.collectionsframework;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class TestMobile {

	public static void main(String[] args) {

		List<Integer> ll = Arrays.asList(7, 18, 4, 3, 33, 45, 10, 9);
		Collections.sort(ll);
		System.out.println(ll);
		System.out.println("**********************************");

		Mobile m1 = new Mobile("OnePlus", "9R", 40000.00);
		Mobile m2 = new Mobile("Samsung", "Galaxy S24", 75000.00);
		Mobile m3 = new Mobile("Apple", "iPhone 15", 80000.00);
		Mobile m4 = new Mobile("Vivo", "V30", 35000.00);
		Mobile m5 = new Mobile("Oppo", "Reno 11", 30000.00);
		Mobile m6 = new Mobile("Xiaomi", "Redmi Note 13", 20000.00);

		List<Mobile> mobileList = Arrays.asList(m1, m2, m3, m4, m5, m6);
		Collections.sort(mobileList);
		for (Mobile m : mobileList) {
			System.out.println(m);
		}

	}
}
