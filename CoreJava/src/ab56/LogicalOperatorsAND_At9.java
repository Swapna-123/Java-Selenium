package ab56;

public class LogicalOperatorsAND_At9 
{
	static int marks = 85;
	public static void main(String[] args)
	{
		if (marks < 35)
		{
			System.out.println("Fail");
		}
		else if (marks > 35 && marks <= 65)
		{
			System.out.println("Pass");
		}
		else if (marks > 65 && marks <= 75)
		{
			System.out.println("Invalid Marks");
		}
		else if (marks > 75)
		{
			System.out.println("Distinction");

		}
		else
		{
			System.out.println("Invalid Marks");

		}
	}

}
