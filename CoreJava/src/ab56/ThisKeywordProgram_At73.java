package ab56;

class Student3
{
	String name;
	int age;

	Student3(String name, int age)
	{
		this.name = name;
		this.age = age;
	}
	void display() 
	{
		System.out.println("Student name : " + name);
		System.out.println("Student age : " + age);
	}
}

public class ThisKeywordProgram_At73 
{

	public static void main(String[] args) 
	{
		Student3 s = new Student3("Swapna", 20);
		s.display();


	}

}
