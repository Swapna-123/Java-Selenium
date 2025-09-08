package ab56;

public class StringMatchesFunctions_At56 
{
	static String a = "Elephant";
	static String b = "pant";
	public static void main(String[] args) 
	{
				
		boolean b1 = a.matches("E(.*)");
		System.out.println(b1);
		
		boolean b2 = b.matches("E(.*)");
		System.out.println(b2);
		
		boolean b3 = a.matches("(.*)t");
		System.out.println(b3);
		
		boolean b4 = b.matches("(.*)t");
		System.out.println(b4);
		
		boolean b5 = a.matches("(.*)ant(.*)");
		System.out.println(b5);
		
		boolean b6 = b.matches("(.*)pen(.*)");
		System.out.println(b6);
		
	
	}

}
