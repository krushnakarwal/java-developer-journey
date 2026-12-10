package com.abstraction;

public class ChildAbstractClass extends AbstractClass
{

	public void start()
	{
		System.out.println("I am Start my laptop");
	}
	
	public void show()
	{
		System.out.println("Hello World");
	}
	
	static void display()
	{
		System.out.println("Overriden in child class");
	}
	public static void main(String [] args)
	{
		AbstractClass.display();
		ChildAbstractClass.display();
		AbstractClass obj = new ChildAbstractClass();
		obj.start();
		obj.show();
		ChildAbstractClass obj1 = new ChildAbstractClass();
		obj1.start();
		obj1.show();
		
	}

}
