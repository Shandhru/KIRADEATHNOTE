package Test_Program;

public class Child_InterFace implements InterFace_test1, InterFace_Test2{
	@Override
	public void gopaul() {
			System.out.println("gopaul is husband of pushpa ");
	}
	@Override
	public void mottamama() {
			System.out.println("MattaMama is Ghost Gopaul varuma");
	}
	@Override
	public void car() {
			System.out.println("it is a car");
	}
	@Override
	public void spider() {
			System.out.println("Spider- it is a spider, it produce web from butt");
	}
public static void main(String[] args) {
	Child_InterFace ci =new Child_InterFace();
	ci.gopaul();
	ci.mottamama();
	ci.car();
	ci.spider();
}
}
