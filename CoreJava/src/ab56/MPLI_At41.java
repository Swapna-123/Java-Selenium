package ab56;
interface GPClass1
{
	void add();
}

interface PClass1 
{
	void sub();
}

public class MPLI_At41 implements GPClass1, PClass1
{
	void mul()
	{
		System.out.println("multiplication");
	}
	static void div()
	{
		System.out.println("division");
	}

	public static void main(String[] args)
	{
		MPLI_At41 m1 = new MPLI_At41();
		m1.sub();
		m1.add();
		m1.mul();
		div();
	}

	public void add()
	{
		System.out.println("Inherited from Grand Parent interface");
	}
	
	public void sub()
	{
		System.out.println("Inherited from Parent interface");
	}

}


