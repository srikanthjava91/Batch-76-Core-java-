package com.collectionsframework.map;

import java.util.LinkedList;
import java.util.Queue;

public class TestQueueDemo2 {

	public static void main(String[] args) {

		Queue<Integer> q1 = new LinkedList<>();

		// Inserts the specified element into this queue
//		if it is possible to do so immediately without violating capacity restriction
		q1.offer(6);
		q1.offer(9);
		q1.offer(5);
		q1.offer(4);
		q1.offer(1);
		q1.offer(2);

		// Retrieves and removes the head of this queue,
//		or returns null if this queue is empty.
		System.out.println(q1.poll());// 6
		System.out.println(q1);// removed 6

		// Retrieves, but does not remove,
//		the head of this queue, or returns null if this queue is empty.
		System.out.println(q1.peek());

	}

}
