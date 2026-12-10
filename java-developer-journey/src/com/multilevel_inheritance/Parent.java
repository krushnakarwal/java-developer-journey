package com.multilevel_inheritance;

public class Parent extends GrandParent
{
	String name = "Sanjay karwal";
	int Age = 51;
	String Address = "Samratnagar Shrirampur";
	
	public void parentMethod()
	{
		System.out.println("Parent Name = "+name);
		System.out.println("Parent Age = "+Age);
		System.out.println("Parent Address "+Address);
		System.out.println("            ");
	}
	
	public static void main(String [] args)
	{
		Parent p1 = new Parent();
		
		p1.parentMethod();
		p1.grandParent();
	}
}
