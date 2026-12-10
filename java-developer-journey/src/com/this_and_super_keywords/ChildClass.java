package com.this_and_super_keywords;

public class ChildClass extends ParentClass
{

	String name = "Krish Karwal" ;
	String course = "BCA";
	int age = 20;
	long mobileNo = 9278389332l;
	
	public ChildClass()
	{
		this("Krushna Karwal","Master of Computer Application",21,8756786587l);
		System.out.println("Default Constructor From Child Class");
	}
	
	public ChildClass(String name, String course,int age,long mobNo)
	{
		super("Sanjay Karwal",9843432943l);
		this.name = name;
		this.course = course;
		this.age = age;
		this.mobNO = mobNo;
	
		System.out.println("Parametrized Constructor From Child Class");
	}
	
	public void childMethod()
	{
		System.out.println("Child Name = "+ name);
		System.out.println("Child Course = "+ course);
		System.out.println("Child Age = "+ age);
		System.out.println("Child Old Mobile NO = "+mobileNo);
		System.out.println("Child Mobile NO = "+mobNO);
		System.out.println();
	}
	
	public static void main(String [] args)
	{
		ChildClass c = new ChildClass();
		c.childMethod();
	}


}
