package ab56;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SetProgram_At60 
{

	public static void main(String[] args) 
	{
		Set s = new HashSet();
		s.add(10);
		s.add("swapna");
		s.add("a");
		s.add("");
		s.add(67.46);
		s.add("swapna");
		s.add("");
		
		Iterator i = s.iterator();
		while (i.hasNext())
		{
			System.out.println(i.next());
		}
	}

}
