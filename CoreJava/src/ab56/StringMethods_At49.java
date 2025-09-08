package ab56;

public class StringMethods_At49 
{

	public static void main(String[] args) 
	{
		String str = "Hello Swapna Gowda";
		System.out.println(str.length());
		
		System.out.println(str.toUpperCase());
		
		System.out.println(str.toLowerCase());
		System.out.println(str.substring(0,2));
		
		System.out.println(str.substring(6,12));
		
		System.out.println(str.equals("Hello Swapna Gowda"));
		
		System.out.println(str.equals("Hello "));
		
		System.out.println(str.replace("Hello" ,"Hi"));
		
		String str1 = "  Hello Swapna Gowda  ";
		System.out.println(str1.length());
		System.out.println(str1.trim());
		
	}

}
