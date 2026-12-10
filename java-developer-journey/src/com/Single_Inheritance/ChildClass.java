package com.Single_Inheritance;

public class ChildClass extends ParentClass
{
	String name = "Krushna Karwal";
	int age = 21;
	long mobNo = 8459652054l;
	
	public void childMethod()
	{
		System.out.println("Child name = "+ name);
		System.out.println("Child age = "+ age);
		System.out.println("Child Mobile No = "+ mobNo);
		System.out.println("                       ");
	}
	
	public static void main(String [] args)
	{
		ChildClass c1 = new ChildClass();
		
		c1.parentMethod();	
		c1.childMethod();
	}
}
