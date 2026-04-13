package Test_Program;

public class String_test2 {
public static void main(String[] args) {
	
	String password = "Password@000";
	
	if (password.length() >8 ==
			password.startsWith("password") ==
			password.endsWith("0")==
			!password.equalsIgnoreCase("password@000")) {
		System.out.println("Password Acepted");
		System.out.println("----you have logined into Gmail-----");
	}
	else {
		System.out.println("Password Denied!!!!!");
	}
}
}
