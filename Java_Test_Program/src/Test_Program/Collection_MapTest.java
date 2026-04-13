package Test_Program;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class Collection_MapTest {
	public static void main(String[] args) {

        Map<Integer,String> m = new HashMap<Integer,String>();
        System.out.println("*******HashMap********");
        m.put(101,"Luffy");
        m.put(102,"Zoro");
        m.put(103,"Nami");
        m.put(101,"Sanji"); // override
        m.put(null, null);
        System.out.println(m);
        System.out.println("Size of HashMap: "+""+m.size());
        System.out.println("Get Value: "+""+m.get(101));
       
        Map<Integer,String> lhm = new LinkedHashMap<Integer,String>();
        System.out.println("!!!!!!Values for LinkedHashMap!!!!!!!");
        lhm.put(107, "Ben");
        lhm.put(108, "Ram");
        lhm.put(109, "sham");
        
        System.out.println(lhm);
        System.out.println("KeySet Value: "+""+lhm.keySet());
        System.out.println("Values Method"+""+lhm.values());
        
        Map<Integer, String> tm = new TreeMap<Integer,String>();
        System.out.println("******Values for TreeMap*******");
        tm.put(01, "Charan");
        tm.put(05, "Sharan");
        tm.put(02, "Viki");
        System.out.println(tm);
        System.out.println("ContainsKey Method: "+""+tm.containsKey(05));
        System.out.println("ContainsValue Method: "+""+tm.containsValue("Ram"));
        
        Map<Integer, String> ht = new Hashtable<Integer,String>();
        System.out.println("*****Hashtable*****");
        ht.put(43, "sam");
        ht.put(9, "Rome");
        ht.put(107, "Dhru");
        System.out.println(ht);
        System.out.println("EntrySet Method: "+""+ht.entrySet());

	}
}