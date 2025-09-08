package ab56;

public class ArrayProblem1 
{
	public static void main(String[] args) 
	{
		int [] rollno = new int[3];
		rollno[0] = 40;
		rollno[1] = 45;
		rollno[2] = 60;
		//System.out.println(Arrays.toString(rollno));
		
		String [] name = new String[3];
		name[0] = "ram";
		name[1] = "sham";
		name[2] = "shiv";
		//System.out.println(Arrays.toString(name));
		
		for (int i = 0, j=0; i < name.length; i++, j++)
		{
					
			System.out.println("Name is " + name[i] + " and Rollno is " + rollno[j]);
			
		}
		
	}
		
}
