package ab56;
class ParentSuperKeyword
{
	void Login (int a)
	{
		System.out.println("This is Parent Class");
	}
}
public class SuperKeyword_At35 extends ParentSuperKeyword
{ 
	void Login (int a)
	{
		System.out.println("This is Child Class");
		super.Login(10);
	}


	public static void main(String[] args) 
	{
		SuperKeyword_At35 s1 = new SuperKeyword_At35();
		s1.Login(20);
	}

}
