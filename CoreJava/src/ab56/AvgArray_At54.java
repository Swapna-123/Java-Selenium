package ab56;

import java.util.Arrays;

public class AvgArray_At54 
{

	public static void main(String[] args) 
	{
		int sum = 0;
		int [] num = new int[3];
		num[0] = 20;
		num[1] = 40;
		num[2] = 60;
		System.out.println(Arrays.toString(num));
		
		
		for (int i = 0; i < num.length; i++)
		{
			sum = sum + num[i];
			System.out.println(sum);
		}
		
		System.out.println("Average is " +(sum/num.length));
		
		

	}

}
