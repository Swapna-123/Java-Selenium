package ab56;
class display
{
	void show(String message)
	{
		System.out.println("Hello, Hi ");
	}
	
	void sound(String message, int n)
	{
		System.out.println("Hello, Hi, How are you");
	}
}


public class CompileTimePolymorphism_At71 {

	public static void main(String[] args) {
		display a = new display();
		a.show("Hello");
		a.sound("Hello", 8);
	}

}
