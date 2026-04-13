package com.javamethods;

public class String_FunctionsTest {

	public static void main(String[] args) {
		
		String a = "Welcome to Your Hell";
		String b = "welcome to Your hell";
		String c = "Welcome to Dream World";
		String d = "Redbull gives you wings";
		
		int l = a.length();
		System.out.println("Enter value of Lenght: "+ " " +l);
		
		boolean e = b.equals(c);
		System.out.println("Statements for given values :"+ " " +e);
		
		boolean IgnoreCase = a.equalsIgnoreCase(b);
		System.out.println("Statements for A:"+ " " +IgnoreCase);
		
		String U = c.toUpperCase();
		System.out.println("Changed lower case updated uppercase of C :"+ " "+U);
		
		String lc = b.toLowerCase();
		System.out.println("updated values for B :"+ " "+lc);
		
		boolean sw = c.startsWith("H");
		System.out.println("Word Starts With H in C :"+ " " +sw);
		
		boolean ew = d.endsWith("wings");
		System.out.println("D result for given Statement true/false :"+ " " +ew);
		
		boolean ct = d.contains("gives");
		System.out.println("D resuls for given Contain with gives (true/false) :" + " " +ct);
		
		
	}
}
