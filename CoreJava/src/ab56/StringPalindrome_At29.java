package ab56;

public class StringPalindrome_At29 
{
	public static void main(String[] args) 
	{
		String name = "madam";
		String reverse = "";
		
		for (int i=name.length()-1;i >= 0;i--)
		{
			char c1 = name.charAt(i);
			reverse = reverse + c1;
			
		}
		
		System.out.println(reverse);
		
		if (name.equals(reverse))
		{
			System.out.println("The given string is Palindrome");
		}
		else
		{
			System.out.println("The given string is not a Palindrome");
		}
	}
}
