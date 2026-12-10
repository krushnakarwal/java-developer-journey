package com.exception_handling;

public class TryCatchExample 
{
	public static void main(String [] args)
	{
		int a = 10;
		int b = 0;
		
		System.out.println("Start program ....");
		System.out.println("Addition of two number = "+ (a+b));
		try
		{
			int result = a/b;
			System.out.println("Result = "+ result);
		}catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
		
		System.out.println("End program ....");
}

}
