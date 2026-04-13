package com.cz;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class IPT_Day1_Test {

	public void method() {
		String[] heroArray = {"Ram","Sam","Som","Tom","Zam"};
		List<String> heroList = new ArrayList<String>();
			for (int i=0; i < heroArray.length; i++) {
				heroList.add(heroArray[i]);
			}
			
			List<String> heroList1 =new ArrayList<String>(Arrays.asList(heroArray));
			System.out.println(heroList1+"   -List");
			
			System.out.println("Set and Linked HashSet: ");
			
			Set<String> heroSet =new LinkedHashSet<String>(heroList1);
			System.out.println(heroSet+"  -Set");
//			Object[] heroArray1=heroList.toArray(); 
				
	}
	public void method1() {
		List<Integer> numberList= Arrays.asList(1,2,3,4,5,6,7,8,9);
					System.out.println("Method1");
					System.out.println(numberList+"   -ArrayList");
		for (Integer num : numberList) {
			System.out.println("Downword: ");
			System.out.println(num);
		}

	}
	
	public static void main(String[] args) {
		
		
 IPT_Day1_Test m = new IPT_Day1_Test();
 
 m.method();
 m.method1();

	}

}
