package ab56;

import java.util.Scanner;

public class CircumOfATriangle_At18a 
{
	public static void main(String[] args) 
	{

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a value");
		int a = sc.nextInt();
		
		System.out.println("Enter b value");
		int b = sc.nextInt();
		
		System.out.println("Enter c value");
		int c = sc.nextInt();
		
		sc.close();
		
		System.out.println("Circumference of a Triangle is " + (a+b+c));
		
	
	}
}
