package com.collectionsframework;

import java.util.HashSet;
import java.util.Set;

public class TestSetDemo3 {

	public static void main(String[] args) {

		Employee emp1 = new Employee(101, "Rahul", 50000);
		Employee emp2 = new Employee(102, "Virat", 60000);
		Employee emp3 = new Employee(103, "Dhoni", 70000);
		Employee emp4 = new Employee(101, "Rahul", 50000);
		Employee emp5 = new Employee(102, "Virat", 60000);

		Set<Employee> s = new HashSet<>();
		s.add(emp1);
		s.add(emp2);
		s.add(emp3);
		s.add(emp4);
		s.add(emp5);

		System.out.println(s);

	}

}
