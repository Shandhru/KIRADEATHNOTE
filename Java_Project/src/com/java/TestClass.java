package com.java;

public class TestClass {

 static String name = "Ram";
 
 public static void employeeName() {
	 String name = "Kira";
	 System.out.println(name);
		
	}
 public static void employeeAge() {
	 int age = 25;
	 System.out.println(age);
 }
 public static void employeeDepartment() {
	 String department = "HumanResource";
	 System.out.println(department);
	 
 }
 public static void main(String[] args) {
	 employeeAge();
	 employeeDepartment();
	 employeeName();
 }
}
