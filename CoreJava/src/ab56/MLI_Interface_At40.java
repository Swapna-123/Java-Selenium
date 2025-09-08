package ab56;

interface GPClass
{
	void add();
}

interface PClass extends GPClass
{
	void sub();
}
public class MLI_Interface_At40 implements PClass
{

	public static void main(String[] args) 
	{
		MLI_Interface_At40 m1 = new MLI_Interface_At40();
		m1.sub();
		m1.add();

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
