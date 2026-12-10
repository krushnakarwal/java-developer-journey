package com.multilevel_inheritance;

public class GrandParent 
{
	String name = "Madhukar karwal";
	int Age = 75;
	String Address = "Shrirampur";
	
	public void grandParent()
	{
		System.out.println("Grand Parent Name = "+name);
		System.out.println("Grand Parent Age = "+Age);
		System.out.println("Grand Parent Address ="+Address);
	}
	
	public static void main(String [] args)
	{
		GrandParent gp1 = new GrandParent();
		gp1.grandParent();
	}
}
