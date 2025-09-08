package ab56;
class GrandParentClass
{
	void Info()
	{
		System.out.println("This is GrandParentClass");
	}
}
class ParentClass extends GrandParentClass
{
	void Info()
	{
		super.Info();
		System.out.println("This is Parent Class");
	}
}
public class MethodOverriding_At26 extends ParentClass
{
	void Info() 
	{
		super.Info();
		System.out.println("This is Child Class");
		
	}
 public static void main(String[] args) 
 {
	 MethodOverriding_At26 m1 =  new MethodOverriding_At26();
			 m1.Info();
}
}
