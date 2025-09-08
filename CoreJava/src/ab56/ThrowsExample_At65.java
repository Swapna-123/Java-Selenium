package ab56;

public class ThrowsExample_At65 
{
	static void divide() throws ArithmeticException
	{
		int a = 10;
		int b = 0;
		int result = a/b;
		System.out.println("Result :" + result);
	}

	public static void main(String[] args) 
	{
		try 
		{
			divide();
		}
		catch(ArithmeticException e)
		{
			System.out.println("Exception Message : "+ e.getMessage());
		}

	}

}
