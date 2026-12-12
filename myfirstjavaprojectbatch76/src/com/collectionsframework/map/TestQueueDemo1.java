package com.collectionsframework.map;

import java.util.LinkedList;
import java.util.Queue;

//FIFO : First In First Out 
public class TestQueueDemo1 {

	public static void main(String[] args) {

		Queue<Integer> q1 = new LinkedList<>();

		// IllegalStateException -
//		if the element cannot be added at this time due to capacity restrictions
		q1.add(4);
		q1.add(5);
		q1.add(1);
		q1.add(2);
		q1.add(3);

		System.out.println(q1);
		System.out.println(q1.remove());// NoSuchElementException
		System.out.println(q1.remove(3));
		System.out.println(q1.element());
		System.out.println(q1);

	}

}
