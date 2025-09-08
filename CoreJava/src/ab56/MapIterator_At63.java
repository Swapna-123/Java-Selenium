package ab56;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class MapIterator_At63 
{

	public static void main(String[] args) 
	{
	
				Map<Integer, String> m1 = new HashMap<> ();
				m1.put (1, "Mango");
				m1.put(2, "Apple");
				m1.put(3, "Cherry");
				m1.put(4, "Pineapple");
				m1.put(5, "Guava");
				
				System.out.println(m1);
				
				Map<Integer, String> m2  = new HashMap<> ();
				m2.putAll(m1);
				System.out.println(m2);
				
				System.out.println("Contains key 3 : " + m1.containsKey(3));
				System.out.println("Contains value Pineapple : " + m1.containsValue("Pineapple"));
				System.out.println(m1.keySet());
				System.out.println(m1.values());
				
				System.out.println(m1.size());
				
				m1.clear();
				System.out.println("Size is " + m1.size());
				
				Set<Entry<Integer, String>> s2 = m2.entrySet();
				Iterator <Entry<Integer, String>> i1 = s2.iterator();
				while(i1.hasNext())
				{
					System.out.println(i1.next());
				}

	}

}
