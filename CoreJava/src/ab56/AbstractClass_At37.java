package ab56;
abstract class AbstractClass
{
	abstract void add();   // Abstract method
	abstract void sub();	// Abstract method
	
}
class subclass extends AbstractClass
{
	void add()   //implementing Abstract method
	{
		System.out.println("This is Addition");
	}
	void sub() //implementing Abstract method
	{
		System.out.println("This is Subtraction");
	}
}
public class AbstractClass_At37 extends AbstractClass
{
	void add() //implementing Abstract method
	{
		System.out.println("Addition");
	}
	void sub() //implementing Abstract method
	{
		System.out.println("Subtraction");
	}
	public static void main(String[] args)
	{
		System.out.println("Main Method");
		AbstractClass_At37 at = new AbstractClass_At37();
		at.add();
		at.sub();
		
		subclass s1 = new subclass();
		s1.add();
		s1.sub();
	}
		
}