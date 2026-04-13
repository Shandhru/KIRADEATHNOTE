package Test_Program;

public class MethodOr_Test extends MethodOd_Test {
	@Override
	public void shandhru(int rollno) {
		super.shandhru(rollno);
	}
	@Override
	public void shandhru(int rollno, String name) {
		super.shandhru(rollno, name);
	}
	@Override
	public void shandhru(String name) {
		super.shandhru(name);
	}
public static void main(String[] args) {
	MethodOr_Test s = new MethodOr_Test();
	s.shandhru(21);
	s.shandhru("Ram");
	s.shandhru(25, "shan");
}
}
