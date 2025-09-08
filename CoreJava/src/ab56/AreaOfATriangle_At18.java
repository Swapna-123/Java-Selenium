package ab56;

import java.util.Scanner;

public class AreaOfATriangle_At18 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter b value");
		int b = sc.nextInt();
		
		System.out.println("Enter h value");
		int h = sc.nextInt();
		
		sc.close();
		
		System.out.println("Area of a Triangle is " + (0.5*b*h));
		
	}


}
