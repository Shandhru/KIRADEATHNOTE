package Test_Program;

import java.util.Scanner;

public class If_Else_Test1 {
public static void main(String[] args) {
	
	Scanner sc = new Scanner(System.in);
	System.out.println("\n-----Welcome to Ghost Gopaul House----- :");
	System.out.println("GhostRider");
	System.out.println("hulk");
	System.out.println("hella");
	System.out.println("Loki");
	System.out.println("thor");
	System.out.println("Enter above Character name:  ");
	
	String a = sc.nextLine();
	
	
	if (a.equalsIgnoreCase("GhostRider"))	{
		System.out.println("Ghost Gopaul House become Poop house");
		System.out.println("GhostRider ate something and poop in gopaul House");
		System.out.println("Gopaul kicked out GhostRider");
	}
	else if (a.equalsIgnoreCase("hulk")) {
		System.out.println("Hulk begone to smash the GhostRider's Bike");
			}
	else if (a.equals("hella")) {
		System.out.println("hella fallin love with ghostrider");
		System.out.println("hella begone to claculate numbers to 10k");
	}
	else if (a.equals("Loki")) {
		System.out.println("hulk laughs at hella");
	}
	else if (a.equals("thor")) {
		System.out.println("Thor got invitation from Ghost Gopaul House");
	}
	else {
		System.out.println("House Parth Cancled");
	}
}

}
