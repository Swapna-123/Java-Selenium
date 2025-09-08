package ab56;
class ParentFinalKeyword
{
	 final void Login()
	{
		System.out.println("This is Parent Class");
	}
}

public class FinalKeyword_AT36 extends ParentFinalKeyword
{
	/*void Login()
	{
		System.out.println("This is Child Class");
		//super.Login();
	} */
	public static void main(String[] args)
	{
		FinalKeyword_AT36 f1 = new FinalKeyword_AT36();
		f1.Login();
		
	}
}
