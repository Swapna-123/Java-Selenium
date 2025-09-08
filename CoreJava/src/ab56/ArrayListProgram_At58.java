package ab56;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListProgram_At58 
{

	public static void main(String[] args) 
	{
		ArrayList al = new ArrayList ();
		al.add(10);
		al.add("swapna");
		al.add("a");
		al.add(67.46);
		
		Iterator i = al.iterator();
		while (i.hasNext())
		{
			System.out.println(i.next());
		}
	}

}
