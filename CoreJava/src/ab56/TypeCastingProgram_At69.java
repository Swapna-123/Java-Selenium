package ab56;
class Teacher
{
	void English()
	{
		System.out.println("Teacher teaches English subject");
	}
}
class Student extends Teacher
{
	void Listens()
	{
		System.out.println("Students listens to English subject");
	}
}
public class TypeCastingProgram_At69 
{

	public static void main(String[] args) 
	{
		Teacher t = new Student();  //implicit upcasting
		t.English();
		
		Teacher t1 = (Teacher) new Student(); //explicit upcasting
		t1.English();
		
		Teacher t2 = new Student(); // first upcasting
		Student s = (Student) t2;   // downcasting
		s.Listens();
		
		
	}

}
