package ab56;

import java.util.Scanner;

public class AreaOfACircle_At15 
{
	public static void main(String[] args) 
	{
		System.out.println("Enter r value");
		Scanner sc = new Scanner(System.in);
		int r = sc.nextInt();
		
		sc.close();
		
		System.out.println("Area of a Circle is " + (Math.PI *r*r));
		
	}
}
