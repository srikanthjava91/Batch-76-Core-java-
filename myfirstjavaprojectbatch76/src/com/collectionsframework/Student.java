package com.collectionsframework;

public class Student {
	int sid;
	String sname;
	int age;
	
	@Override
	public String toString() {
		return "Student Info :  [ SID  " + sid + 
				", S Name : " + sname +
				", Age  " + age 
				+"]";
	}

	public Student(int sid, String sname, int age) {
		super();
		this.sid = sid;
		this.sname = sname;
		this.age = age;
	}

}
