package ab56;

public class LogicalOperatorsOR_At9a 
{
	static int age = 21;
	static char gender = 'M';
	
	public static void main(String[] args)
	{
		if (age > 35 || gender == 'F')
		{
			System.out.println("Person is Male");
		}
		else if (age < 35 || gender == 'F')
		{
			System.out.println("Person age is less than 35 age");
		}
		
		else
		{
			System.out.println("Person is Female");

		}
	}
}
