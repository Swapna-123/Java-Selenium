package ab56;

public class LogicalOperatorsAND_OR_At9d 
{
	static int age = 21;
	static char gender = 'M';
	
	public static void main(String[] args)
	{
		if (!(age > 35 || gender == 'F'))
		{
			System.out.println("Person is Male and age is less than 35");
		}
			else
		{
			System.out.println("Person is Female and age is greater than 35");

		}
	}
}
