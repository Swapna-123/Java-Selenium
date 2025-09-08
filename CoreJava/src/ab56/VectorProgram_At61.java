package ab56;

import java.util.Vector;

public class VectorProgram_At61
{

	public static void main(String[] args) 
	{
		Vector v1 = new Vector();
		v1.add("Mango");
		v1.add("Apple");
		v1.add("Cherry");
		v1.add("Pineapple");
		v1.add("Guava");
		v1.add(1,"Banana"); //Add at specific index
		v1.set(0, "Grapes"); //Replace the element
		System.out.println(v1);
		System.out.println("Element at index 2 :" + v1.get(2));
		v1.remove("Guava");
		v1.remove(1);
		System.out.println(v1);
		System.out.println("Vector contains Cherry :" + v1.contains("Cherry"));
		System.out.println("Size is " + v1.size());
		System.out.println("Is Empty ? : " + v1.isEmpty());
		
		v1.clear();
		System.out.println("List is : " + v1);

	}

}
