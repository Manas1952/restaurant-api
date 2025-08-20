package com.manas.restaurant_api.controller;

import java.util.ArrayList;
import java.util.List;
public class Demo01 {
public static void main(String[] args) {
		List<Student> studentList = new ArrayList<Student>();
		List<Department> departmentList = new ArrayList<Department>();

		// Find All the departments having at-least two students
		List<Student> studList = studentList.stream().filter(student -> {
			return student.deptIds.size() >= 2;
		}).toList();

		// Find All the departments having at-least two students
	
	}
}
class Student {
	Integer student_id;
	String name;
	List<Integer> deptIds;
}
class Department {
	Integer departmentId;
	String deptName;
}