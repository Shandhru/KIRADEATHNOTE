package Test_Program;

public class MethodOd_Test {
	public void shandhru(int rollno) {
		System.out.println("Rollno:"+""+rollno);
	}
	public void shandhru(String name) {
		System.out.println("Name:"+""+name);
	}
	public void shandhru (int rollno, String name) {
		System.out.println("Rollno and Name:"+""+rollno+""+name);
	}

			public static void main(String[] args) {
				MethodOd_Test xyz = new MethodOd_Test(); 
				xyz.shandhru(23);
				//reference name.method name
				xyz.shandhru("VP");
				xyz.shandhru(21, " Dhru ");
				
			}
	}


