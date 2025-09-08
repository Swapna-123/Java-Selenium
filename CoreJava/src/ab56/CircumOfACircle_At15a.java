package ab56;

import java.util.Scanner;

public class CircumOfACircle_At15a 
{
	public static void main(String[] args) 
	{

		System.out.println("Enter r value");
		Scanner sc = new Scanner(System.in);
		int r = sc.nextInt();
		
		sc.close();
		
		System.out.println("Circumference of a Circle is " + (2*Math.PI*r));
		
	
	}
}
