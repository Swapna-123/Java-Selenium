package ab56;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class ListProgram_At59 
{
	public static void main(String[] args) 
	{
		ArrayList al = new ArrayList ();
		al.add(10);
		al.add("swapna");
		al.add("");
		al.add("a");
		al.add(67.46);
		al.add("");
		al.add("swapna");
		
		
		ListIterator li = al.listIterator();
		while (li.hasNext())
		{
			System.out.println(li.next());
		}
		
		System.out.println();
		
		while (li.hasPrevious())
		{
			System.out.println(li.previous());
		}

	}

}
