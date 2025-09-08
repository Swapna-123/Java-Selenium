package ab56;

public class ConStudent_At13 
{
	String name;
	int age;
	ConStudent_At13(String student_name)
	{
		name = student_name;
		age = 0;
	}
	ConStudent_At13(int student_age)
	{
		age = student_age;
		name = "";
	}
	ConStudent_At13(String student_name,int student_age)
	{
		age = student_age;
		name = student_name;
	}
	void display()
	{
		System.out.println("Student name is " + name + " and age is " + age);
	}
	public static void main(String[] args) 
	{
		ConStudent_At13 c1 = new ConStudent_At13("Swapna");
		ConStudent_At13 c2 = new ConStudent_At13(20);
		ConStudent_At13 c3 = new ConStudent_At13("Swapna",20);
		c1.display();
		c2.display();
		c3.display();
	}
}

