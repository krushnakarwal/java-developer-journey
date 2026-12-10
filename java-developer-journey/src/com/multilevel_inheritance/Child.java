package com.multilevel_inheritance;

public class Child extends Parent
{
	String name = "Krushna Karwal";
	String Qualification = "Master of Computer Application";
	int Age = 21;
	String Address = "Samratnagar Shrirampur";
	String Job = "Intern at Technosignia Pvt Ltd.";
	
	public void childMethod()
	{
		System.out.println("Child Name = "+name);
		System.out.println("Child Qualification = "+Qualification);
		System.out.println("Child Age = "+Age);
		System.out.println("Child Address = "+Address);
		System.out.println("Child Job = "+Job);
		System.out.println("            ");
	}
	
	public static void main(String [] krish)
	{
		Child c1 = new Child();
		
		c1.childMethod();
		c1.parentMethod();
		c1.grandParent();
	}
}
