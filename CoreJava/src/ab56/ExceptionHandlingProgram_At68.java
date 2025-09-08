package ab56;

public class ExceptionHandlingProgram_At68 
{

	public static void main(String[] args) 
	{
		try 
		{
			int[] numbers = {10,20,30};
			
			int value = numbers[5];
			int result = value/0;
			 
			System.out.println("Result : "+ result);
			
			System.out.println(numbers[5]);
		}
		
		catch (ArithmeticException e)
		{
			System.out.println("Exception Message : "+ e.getMessage());
		}
		
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("Exception Message : "+ e.getMessage());
		}
		
		
	

	}

}
