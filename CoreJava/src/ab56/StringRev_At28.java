package ab56;

public class StringRev_At28 
{
	public static void main(String[] args) 
	{
		String name = "Swapna";
		String reverse = "";
		
		for (int i=name.length()-1;i >= 0;i--)
		{
			char c1 = name.charAt(i);
			reverse = reverse + c1;
			
		}
		
		System.out.println(reverse);
	}
}
