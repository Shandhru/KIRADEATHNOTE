package com.javamethods;

import java.util.Scanner;

public class Scanner_Java {
	public static void main(String[]args) {
		Scanner sc= new Scanner(System.in);
		
		System.out.print("Enter Name of Employee: ");
		String name = sc.nextLine();
//		System.out.println(nextLine);
		
		System.out.print("Enter Age: ");
		int age = sc.nextInt();
		
		System.out.print("Enter Salary of Employee: ");
		double salary = sc.nextDouble();
		
	System.out.println("\n----- Employee Details ----");
	System.out.println("Name      :" +name);
	System.out.println("Age       :" +age);
	System.out.println("Salary    :" +salary);
	}

}
