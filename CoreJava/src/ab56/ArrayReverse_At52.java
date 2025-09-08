package ab56;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayReverse_At52 
{

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of Array");	
		int [] num = new int[sc.nextInt()];
		
		for (int i = 0; i<num.length; i++)
		{
			System.out.println("Enter the values of Array");	
			num[i] = sc.nextInt();
		}
		
		int [] reverse = new int[num.length];
		
		for (int i = 0,j = num.length -1; i<num.length; i++,j--)
		{
			reverse[j]= num[i];
			
		}
		System.out.println("Input Array is " +Arrays.toString(num));
		System.out.println("Reverse Array is " +Arrays.toString(reverse));
		
		sc.close();
	}

}
