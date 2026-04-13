package Test_Program;
import java.util.List;
import java.util.ArrayList;
public class Collection_ListTest {
		public static void main(String[] args) {
			
			System.out.println("***Array List***");
			
			List<Integer> z= new ArrayList<Integer>();
			z.add(777);
			z.add(888);
			z.add(999);
			z.add(666);
			z.add(777);
			
			List<Integer> x= new ArrayList<Integer>();
			x.add(444);
			x.add(222);
			x.add(111);
			
			List<Integer> y= new ArrayList<Integer>();
			y.add(101);
			y.add(2364);
			y.add(1324);
			y.add(888);
			
			System.out.println("Input of Z:"+""+z);
			System.out.println("Input of x:"+""+x);
			System.out.println("Input of y"+""+y);
			
			//Using size() method
			
			int size = z.size();
			System.out.println("Size of Z: "+""+size);
		
			//Using get() method
			Integer integer =z.get(3);
			System.out.println("Value of Z: "+""+integer);
			
			//Using indexOf() method
			int index0f = z.indexOf(777);
			System.out.println("indexOf of Z: "+""+index0f);
			
			//Using contains() method
			boolean contains = x.contains(111);
			System.out.println("Result of Contains: "+""+contains);
			
			//Using addAll() method
			z.addAll(x);
			z.addAll(y);
			System.out.println("result of !Z: "+""+z);
			
			//Using remove() method
			z.remove(Integer.valueOf(777));
			System.out.println("Result of remove: "+""+z);
			
			//Using removeAll() method
			z.removeAll(x);
			System.out.println("result of z: "+""+z);
			
			//Using retainAll() method
			z.retainAll(y);
			System.out.println("RetainAll Result: "+""+z);
			
			//Using clear() method
			y.clear();
			System.out.println("Final Data of Y: "+""+y);
			
			// int --->Integer
			// byte--> Byte
			//short --> Short
			// float--> Float
			// double --> Double
					
			
		}
		
}

