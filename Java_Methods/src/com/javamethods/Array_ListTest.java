package com.javamethods;

import java.util.ArrayList;

public class Array_ListTest {
	public static void main(String[] args) {
	
		ArrayList<Integer> a = new ArrayList<Integer>();
		
		for(int i=1; i<=10;i++)
		a.add(i);
		System.out.println("value for A: "+""+a);
		a.add(100);
		System.out.println(a);
			
	}

}
