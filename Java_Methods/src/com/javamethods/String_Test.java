package com.javamethods;

import java.util.Scanner;

public class String_Test {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
				System.out.print("Welcome to Story Of Varanam Ayiram:  ");
				String a = sc.nextLine();

				if(a.equalsIgnoreCase("meghana")) {
					System.out.println("surya meets meghana");
					System.out.println("meghana went to usa");
					System.out.println("meghana died in bomb blast");
					System.out.println("surya in Anjala mode");
					
				}else if(a.equalsIgnoreCase("Priya")) {
					System.out.println("surya meets priya");
					System.out.println("surya gets married with priya ");
					System.out.println("surya in analmae panni thuli mode");
				
				}else {
					System.out.println("surya is single and happy without love");
				}
				
	}
}
