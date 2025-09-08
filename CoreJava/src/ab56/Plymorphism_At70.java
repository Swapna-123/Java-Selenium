package ab56;
class Teacher1
{
	void English()
	{
		System.out.println("Teacher teaches English subject");
	}
}
class Student1 extends Teacher1
{
	void English()
	{
		System.out.println("Student listens to English subject");
	}
}

class Student2 extends Teacher1
{
	void English()
	{
		System.out.println("Student1 listens to English subject");
	}
}
public class Plymorphism_At70 
{

	public static void main(String[] args) 
	{
		Teacher1 t = new Student1();
		Teacher1 t1 = new Student2();
		t.English();
		t1.English();
	}

}
