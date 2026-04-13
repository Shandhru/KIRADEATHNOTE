package Test_Program;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.InputMismatchException;
import java.util.Scanner;
public class Exception_Test {

	private void fileNotFoundException() throws FileNotFoundException{
	File f= new File("path to file");
	FileInputStream fs= new FileInputStream(f);
	}
	private void arithmeticException() {
		System.out.println(10+10);
		System.out.println(20-5);
		System.out.println(10*5);
		System.out.println(5/0);
	}
	private void nullPointerException() {
		String s=null;
		char charAt = s.charAt(10);
		System.out.println("Print value for CharAt: "+charAt);
	}
	private void InputMismatchException() {
		
		Scanner s=new Scanner(System.in);
		System.out.println("Enter THE Value: ");
		int nextInt = s.nextInt();
		System.out.println(nextInt);
	}
	private void ArrayIndexOutOfBoundsException() {
		int[] a= new int[5];
		a[0]=12;
		a[1]=23;
		System.out.println(a[7]);

	}
	private void stringIndexOutOfBoundException() {
		String a="dhri@3233";
		char charAt1 = a.charAt(34);
		System.out.println(charAt1);
	}
	private void numberFormatException() {
		
		String s="3245678";
		int int1 = Integer.parseInt(s);
		System.out.println(int1);
		
		String s2="ashgdq32$";
		int i = Integer.parseInt(s2);
		System.out.println(i);
	}
	public static void main(String[] args) {
		Exception_Test a =new Exception_Test();
//		a.arithmeticException();
//		a.nullPointerException();
//		a.InputMismatchException();
//		a.ArrayIndexOutOfBoundsException();
//		a.stringIndexOutOfBoundException();
		a.numberFormatException();
	}
	}

