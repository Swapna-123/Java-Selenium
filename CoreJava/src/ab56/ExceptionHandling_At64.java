package ab56;

public class ExceptionHandling_At64 
{

	public static void main(String[] args) 
	{
		try 
		{
			int [] numbers = {10,20,30};
			System.out.println("Outer try block");
		
		try 
		{
			int num1 = 10;
			int num2 = 0;
			int result = num1/num2;
			 
			System.out.println("Result : "+ result);
		}
		
		catch (ArithmeticException e)
		{
			System.out.println("Exception Message : "+ e.getMessage());
		}
		
		try 
		{
			System.out.println(numbers[5]);
			
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("Exception Message : "+ e.getMessage());
		}
		
		System.out.println("Outer try block ended");
		}
		
		catch(Exception e)
		{
			System.out.println("Outer catch block");
		}
	}

}
