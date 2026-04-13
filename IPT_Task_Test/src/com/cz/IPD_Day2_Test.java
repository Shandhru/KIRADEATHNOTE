package com.cz;

public class IPD_Day2_Test {
		//using throws key word for InterruptedException
		static void method1() throws InterruptedException {
			System.out.println("Method1   :");
			System.out.println(7+9);
			System.out.println(9-8);
			Thread.sleep(2000);
			System.out.println("9+0");
			System.out.println('b');
		}
		//Using exception handling methods
			static void method2() {
				try {
					System.out.println("Method 2:  ");
					System.out.println(7+9);
					System.out.println(9-8);
					Thread.sleep(2000);
					System.out.println("9+0");
					System.out.println('b');
					System.out.println(9/0);
				}catch (Exception e) {
					System.out.println("Exception");
				}
			}

				 	static void method3() {
					System.out.println("Method3:   ");

				
					try {
					System.out.println(7+9);
					System.out.println(9-8);
					Thread.sleep(2000);
					System.out.println("9+0");
					System.out.println('b');
					}
					catch(ArithmeticException e) { //specific exception
						System.out.println("Exception Occured");
						}
					catch(Exception e) {
						System.out.println("Parent Exception");
					}
				}

				
			
	
	
	
	public static void main(String[] args) throws InterruptedException {
		
		method1();
		method2();
		method3();
	}

}
