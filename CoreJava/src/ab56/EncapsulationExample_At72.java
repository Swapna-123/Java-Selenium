package ab56;
class Employee
{
	private String name;
	private int age;
	
	public String getName()
	{
		return name;
	
	}
	public void setName(String name)
	{
		this.name = name;
	
	}
	public int getAge()
	{
		return age;
	
	}
	public void setAge(int age)
	{
		this.age = age;
	
	}
}
public class EncapsulationExample_At72 
{

	public static void main(String[] args) 
	{
		Employee emp = new Employee();
		
		emp.setName("Swapna");
		emp.setAge(20);
		
		System.out.println("Employee Name : " + emp.getName());
		
		System.out.println("Employee Age : " + emp.getAge());
		
		emp.setAge(25);
	}

}
