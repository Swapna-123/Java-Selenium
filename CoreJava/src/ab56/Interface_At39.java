package ab56;

interface Program
{
	void add();
	void sub();
}

public class Interface_At39 implements Program
{
	
	public static void main(String[] args) 
	{
		Interface_At39 c1 = new Interface_At39();
		c1.add();
		c1.sub();
		
		
		System.out.println("Main");
	}
	
		public void add()
		{
		System.out.println("Addition");
		}

	
		public void sub()
		{
		System.out.println("Subtraction");
		}

}
