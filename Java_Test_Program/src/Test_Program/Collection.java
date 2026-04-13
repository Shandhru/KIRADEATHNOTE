package Test_Program;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

public class Collection {
public static void main(String[] args) {
	System.out.println("!!!!!!!!!Types of List!!!!!!!!!!!");
	List<Integer> a=new ArrayList<Integer>();
	System.out.println("*******Array List*********");
	a.add(238); //0
	a.add(123); //01
	a.add(234);//02
	a.add(67); //03
	a.add(87); //04
	a.add(78671); //05
	System.out.println("Values of A: "+""+a);
	System.out.println("Size of A :"+""+a.size());
	System.out.println("get value of A element: "+""+a.get(4));
	
	List<Integer> l=new LinkedList<Integer>();
	System.out.println("****LinkedList****");
	l.add(9);
	l.add(80);
	
	System.out.println("Values of L: "+""+l);
	System.out.println("size of L: " +""+l.size());
	System.out.println("AddAll method: "+""+l.addAll(a));
	System.out.println("New values of L: "+""+l);
	System.out.println("Size of L: "+l.size());
	
	List<Integer> v=new Vector<Integer>();
	System.out.println("*******Vector_List**********");
	v.add(89);
	v.add(56);
	System.out.println("Values of V: "+v);
	System.out.println("AddAllMethod: "+v.addAll(l));
	System.out.println("size and values of V: "+v);
	System.out.println(v.size());
	System.out.println("Indexof V: "+v.indexOf(9));
	System.out.println("Remove method: "+v.remove(5));
	System.out.println(v);
	System.out.println("Remove All Method: "+v.removeAll(l));
	System.out.println(v);
	System.out.println("RetainAll Method: " +""+v.retainAll(a));
	System.out.println(v);
	System.out.println(v.addAll(a));
	System.out.println(v);
	v.clear();
	System.out.println("Clear() Method: "+""+v); //Clear method is used to Clear all values

	
}
}