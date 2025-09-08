package ab56;

abstract class ParentAbstractClass
{
	abstract void add();   // Abstract method
	abstract void sub();	// Abstract method
	void mul()
	{
		System.out.println("Multiplication"); //concrete method
	}
	void div()
	{
		System.out.println("Division"); //concrete method
	}
}
class ChildClass extends ParentAbstractClass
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
public class ACandCC_At38 extends ParentAbstractClass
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
		ACandCC_At38 at = new ACandCC_At38();
		at.add();
		at.sub();
		at.div();
		at.mul();
		
		ChildClass s1 = new ChildClass();
		s1.add();
		s1.sub();
		s1.div();
		s1.mul();
	}
		
}
