package com.collectionsframework;

import java.util.Enumeration;
import java.util.Vector;

public class TestVectorDemo1 {

	public static void main(String[] args) {

		Vector<Integer> l = new Vector<>();

		l.addElement(10);
		l.addElement(20);
		l.addElement(40);
		l.addElement(30);
		l.addElement(50);
		l.addElement(70);
		l.addElement(60);
		
		Enumeration<Integer> en =l.elements();
		while(en.hasMoreElements()) {
			System.out.println(en.nextElement());
			l.addElement(100);
		}

//		for (Integer i : l) {
//			System.out.println(i);
//		}

		System.out.println(l);

	}

}
