package Test_Program;

public abstract class AbstractClass_Test1 {

	public abstract void luffy();

	public abstract void zoro();

	public void nami() {
		System.out.println("Bounty for Nami");
	}
}

class Gramps extends AbstractClass_Test1 {

	@Override
	public void luffy() {
		System.out.println("Monkey D Luffy");
	}

	@Override
	public void zoro() {
		System.out.println("Roronoa Zoro");
	}
}

class Test extends Gramps {

	public static void main(String[] args) {

		Test a = new Test();

		a.luffy();
		a.zoro();
		a.nami();
	}
}