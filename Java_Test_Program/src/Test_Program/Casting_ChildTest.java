package Test_Program;

public class Casting_ChildTest extends TypesCasting_Test {
		public static void main(String[] args) {
			
TypesCasting_Test t = new Casting_ChildTest();
System.out.println("*****UP casting*******");
  t.show();
			
		System.out.println("*******Type Casting******");
		
	System.out.println("*****1**Windening Typecasting********");
	
	byte b=10;
	float f=b;
	
	System.out.println(b);
	System.out.println(f);
	
	System.out.println("***2**Narrowing Typecasting****");
	double d=123.324;
	short s=(short)d;
	System.out.println(d);
	System.out.println(s);
		}
}
