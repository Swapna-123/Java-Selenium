package ab56;

public class LogicalOperatorsAND_NOT_At9c
{
	static int marks = 15;
	public static void main(String[] args)
	{
		if (!(marks >= 65 && marks <= 100))
		{
			System.out.println("Not a Distinction");
		}
		else
		{
			System.out.println("Distinction");
		}
	}

}
