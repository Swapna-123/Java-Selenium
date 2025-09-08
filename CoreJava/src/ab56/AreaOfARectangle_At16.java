package ab56;

import java.util.Scanner;

public class AreaOfARectangle_At16 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter l value");
		int l = sc.nextInt();
		
		System.out.println("Enter b value");
		int b = sc.nextInt();
		
		sc.close();
		
		System.out.println("Area of a Rectangle is " + (l*b));
		
	}

}
