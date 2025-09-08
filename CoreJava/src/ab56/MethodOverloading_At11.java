package ab56;

public class MethodOverloading_At11 
{

	static void login(String email_id)
	{
		System.out.println("Login with email id");
	}
	static void login(long Mobile_no)
	{
		System.out.println("Login with Mobile number");
	}

	public static void main(String[] args) 
	{
		login("abcd");
		login(331768718);
	}
}
