package Test_Program;

public class String_Test1 {
	public static void main(String[] args) {
		String gmail = "ghostgopaul@gmail.com";
		boolean results = gmail.startsWith("ghost") ==
				gmail.endsWith(".com") ==
				gmail.contains("@gmail") ==
				gmail.length() > 10;
				
				System.out.println("results :" +results);
	}

}
