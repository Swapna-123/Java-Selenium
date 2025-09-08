package ab56;

import java.util.Scanner;

public class CircumOfARectangle_At16a 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter l value");
		double l = sc.nextDouble();
		
		System.out.println("Enter b value");
		double b = sc.nextDouble();
		
		sc.close();
		
		System.out.println("Circumference of a Rectangle is " + (2*(l+b)));
		
	}

	
}
