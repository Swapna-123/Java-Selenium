package ab56;

import java.util.Arrays;

public class StringSplit_At55 
{

	public static void main(String[] args) 
	{
		String s = "My Name is Swapna";
		String[] s1 = s.split(" ");
		System.out.println(Arrays.toString(s1));

		String[] s2 = s.split(" ", 2);
		System.out.println(Arrays.toString(s2));
		
		String[] s3 = s.split(" ", 4);
		System.out.println(Arrays.toString(s3));
	}

}
