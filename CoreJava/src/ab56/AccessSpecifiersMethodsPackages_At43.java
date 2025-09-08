package ab56;

 class PublicAccessSpecifiersMethod
 {
	public static void add()
	{
		System.out.println("addition");
	}
 }
 class PrivateAccessSpecifiersMethod
 {
	private static void sub()
	{
		System.out.println("Subtraction");
	}
 }
 class AccessSpecifiersMethod
 {
	static void mul()
	{
		System.out.println("multiplication");
	}
 }
 class ProtectedAccessSpecifiersMethod
 {
	protected static void div()
	{
		System.out.println("division");
	}
 }
	

public class AccessSpecifiersMethodsPackages_At43
{

	public static void main(String[] args) 
	{
		PublicAccessSpecifiersMethod.add();
		//PrivateAccessSpecifiersMethod.sub();
		AccessSpecifiersMethod.mul();
		ProtectedAccessSpecifiersMethod.div();

	}

}
